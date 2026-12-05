package com.jcaa.usersmanagement.infrastructure.adapter.email;

import com.jcaa.usersmanagement.application.port.out.EmailSenderPort;
import com.jcaa.usersmanagement.domain.exception.EmailSenderException;
import com.jcaa.usersmanagement.domain.model.EmailDestinationModel;
import lombok.extern.java.Log;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.io.UnsupportedEncodingException;
import java.util.Properties;
import java.util.logging.Level;

import javax.activation.DataHandler;
import javax.activation.FileDataSource;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMultipart;
import java.nio.file.Files;
import java.nio.file.Path;

@Log
public final class JavaMailEmailSenderAdapter implements EmailSenderPort {

  private static final String MAIL_SMTP_HOST = "mail.smtp.host";
  private static final String MAIL_SMTP_PORT = "mail.smtp.port";
  private static final String MAIL_SMTP_AUTH = "mail.smtp.auth";
  private static final String MAIL_SMTP_STARTTLS = "mail.smtp.starttls.enable";
  private static final String CONTENT_TYPE_HTML = "text/html; charset=UTF-8";
  private static final String CHARSET_UTF8 = "UTF-8";
  private static final String SENDER_EMAIL_LOG = "Correo enviado exitosamente a: {0}";

  private final Session mailSession;
  private final String fromAddress;
  private final String fromName;

  public JavaMailEmailSenderAdapter(final SmtpConfig config) {
    this.fromAddress = config.fromAddress();
    this.fromName = config.fromName();
    this.mailSession = buildSession(config);
  }

  @Override
  public void send(final EmailDestinationModel destination) {
    try {
      final MimeMessage message = buildMessage(destination);
      Transport.send(message);
      log.log(Level.INFO, SENDER_EMAIL_LOG, destination.getDestinationEmail());
    } catch (final MessagingException | UnsupportedEncodingException exception) {

      log.log(Level.SEVERE, "Error detallado al enviar correo", exception);

      Throwable cause = exception.getCause();

      while (cause != null) {
        log.log(Level.SEVERE, "Causa del error SMTP", cause);
        cause = cause.getCause();
      }

      throw EmailSenderException.becauseSmtpFailed(
              destination.getDestinationEmail(),
              exception.getMessage());
    }
  }

  private MimeMessage buildMessage(final EmailDestinationModel destination)
          throws MessagingException, UnsupportedEncodingException {

    final MimeMessage message = new MimeMessage(mailSession);

    message.setFrom(
            new InternetAddress(fromAddress, fromName, CHARSET_UTF8)
    );

    message.addRecipient(
            Message.RecipientType.TO,
            new InternetAddress(
                    destination.getDestinationEmail(),
                    destination.getDestinationName(),
                    CHARSET_UTF8
            )
    );

    message.setSubject(destination.getSubject(), CHARSET_UTF8);

    if (destination.getAttachment() == null) {
      message.setContent(destination.getBody(), CONTENT_TYPE_HTML);
      return message;
    }

    final Path attachment = destination.getAttachment();

    if (!Files.isRegularFile(attachment) || !Files.isReadable(attachment)) {
      throw new MessagingException(
              "El archivo adjunto no existe o no se puede leer: " + attachment
      );
    }

    final MimeBodyPart messageBody = new MimeBodyPart();
    messageBody.setContent(destination.getBody(), CONTENT_TYPE_HTML);

    final MimeBodyPart attachmentPart = new MimeBodyPart();

    attachmentPart.setDataHandler(
            new DataHandler(new FileDataSource(attachment.toFile()))
    );

    attachmentPart.setFileName(attachment.getFileName().toString());

    final MimeMultipart multipart = new MimeMultipart();
    multipart.addBodyPart(messageBody);
    multipart.addBodyPart(attachmentPart);

    message.setContent(multipart);

    return message;
  }

  private static Session buildSession(final SmtpConfig config) {
    final Properties properties = buildSmtpProperties(config);
    return Session.getInstance(
        properties,
        new Authenticator() {
          @Override
          protected PasswordAuthentication getPasswordAuthentication() {
            return new PasswordAuthentication(config.username(), config.password());
          }
        });
  }

  private static Properties buildSmtpProperties(final SmtpConfig config) {
    final Properties properties = new Properties();

    properties.put(MAIL_SMTP_HOST, config.host());
    properties.put(MAIL_SMTP_PORT, String.valueOf(config.port()));

    properties.put(MAIL_SMTP_AUTH, "true");

    // Seguridad STARTTLS para Gmail (puerto 587)
    properties.put("mail.smtp.starttls.enable", "true");
    properties.put("mail.smtp.starttls.required", "true");
    properties.put("mail.smtp.ssl.enable", "false");

    // Limites de espera para evitar bloqueos
    properties.put("mail.smtp.connectiontimeout", "15000");
    properties.put("mail.smtp.timeout", "15000");
    properties.put("mail.smtp.writetimeout", "15000");

    return properties;
  }
}
