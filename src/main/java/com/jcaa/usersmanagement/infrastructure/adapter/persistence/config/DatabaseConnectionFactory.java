package com.jcaa.usersmanagement.infrastructure.adapter.persistence.config;

import com.jcaa.usersmanagement.infrastructure.adapter.persistence.exception.PersistenceException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.nio.file.Path;
import lombok.experimental.UtilityClass;

@UtilityClass
public class DatabaseConnectionFactory {

  public Connection createConnection(final DatabaseConfig config) {
    try {
      Properties properties = new Properties();
      properties.setProperty("user", config.username());
      properties.setProperty("password", config.password());

      Path truststorePath = Path.of(
              "certificados",
              "cea-truststore.p12"
      ).toAbsolutePath().normalize();

      properties.setProperty(
              "trustCertificateKeyStoreUrl",
              truststorePath.toUri().toString()
      );

      properties.setProperty(
              "trustCertificateKeyStoreType",
              "PKCS12"
      );
      String truststorePassword = System.getenv("CEA_TRUSTSTORE_PASSWORD");

      if (truststorePassword != null && !truststorePassword.isBlank()) {
        properties.setProperty(
                "trustCertificateKeyStorePassword",
                truststorePassword);
      }

      return DriverManager.getConnection(config.buildJdbcUrl(), properties);

    } catch (final SQLException exception) {
      throw PersistenceException.becauseConnectionFailed(exception);
    }
  }
}
