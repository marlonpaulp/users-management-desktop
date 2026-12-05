package com.jcaa.usersmanagement.domain.model;

import java.nio.file.Path;
import java.util.Objects;
import lombok.Value;

@Value
public class EmailDestinationModel {

  String destinationEmail;
  String destinationName;
  String subject;
  String body;
  Path attachment;

  public EmailDestinationModel(
          final String destinationEmail,
          final String destinationName,
          final String subject,
          final String body) {
    this(destinationEmail, destinationName, subject, body, null);
  }

  public EmailDestinationModel(
          final String destinationEmail,
          final String destinationName,
          final String subject,
          final String body,
          final Path attachment) {

    this.destinationEmail =
            validateNotBlank(destinationEmail, "El email del destinatario es requerido.");

    this.destinationName =
            validateNotBlank(destinationName, "El nombre del destinatario es requerido.");

    this.subject = validateNotBlank(subject, "El asunto es requerido.");
    this.body = validateNotBlank(body, "El cuerpo del mensaje es requerido.");
    this.attachment = attachment;
  }

  private static String validateNotBlank(
          final String value,
          final String errorMessage) {

    Objects.requireNonNull(value, errorMessage);

    if (value.trim().isEmpty()) {
      throw new IllegalArgumentException(errorMessage);
    }

    return value;
  }
}