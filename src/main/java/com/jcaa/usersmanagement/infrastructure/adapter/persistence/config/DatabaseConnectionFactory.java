package com.jcaa.usersmanagement.infrastructure.adapter.persistence.config;

import com.jcaa.usersmanagement.infrastructure.adapter.persistence.exception.PersistenceException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import lombok.experimental.UtilityClass;

@UtilityClass
public class DatabaseConnectionFactory {

    public Connection createConnection(final DatabaseConfig config) {
        try {
            final String truststorePassword =
                    System.getenv("CEA_TRUSTSTORE_PASSWORD");

            if (truststorePassword == null || truststorePassword.isBlank()) {
                throw new IllegalStateException(
                        "The environment variable CEA_TRUSTSTORE_PASSWORD is not configured.");
            }

            final Path truststorePath = Path.of(
                    "certificados",
                    "cea-truststore.p12"
            ).toAbsolutePath().normalize();

            if (!Files.isRegularFile(truststorePath)) {
                throw new IllegalStateException(
                        "The TiDB SSL truststore file was not found.");
            }

            final Properties properties = new Properties();
            properties.setProperty("user", config.username());
            properties.setProperty("password", config.password());
            properties.setProperty(
                    "trustCertificateKeyStoreUrl",
                    truststorePath.toUri().toString());
            properties.setProperty(
                    "trustCertificateKeyStoreType",
                    "PKCS12");
            properties.setProperty(
                    "trustCertificateKeyStorePassword",
                    truststorePassword);

            return DriverManager.getConnection(
                    config.buildJdbcUrl(), properties);

        } catch (final SQLException exception) {
            throw PersistenceException.becauseConnectionFailed(exception);
        }
    }
}
