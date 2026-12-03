
package com.jcaa.usersmanagement.infrastructure.config;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mockStatic;

import com.jcaa.usersmanagement.infrastructure.adapter.persistence.exception.PersistenceException;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.controller.UserController;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

@DisplayName("DependencyContainer")
@ExtendWith(MockitoExtension.class)
class DependencyContainerTest {

  @Mock
  private Connection mockConnection;

  @Test
  @DisplayName("Constructor wires dependencies successfully")
  void shouldWireAllDependenciesAndExposeNonNullUserController() {

    try (MockedStatic<DriverManager> mockedDriverManager =
                 mockStatic(DriverManager.class)) {

      mockedDriverManager
              .when(() -> DriverManager.getConnection(
                      any(String.class),
                      any(Properties.class)))
              .thenReturn(mockConnection);

      DependencyContainer container = new DependencyContainer();

      assertNotNull(container.userController());
    }
  }

  @Test
  @DisplayName("userController returns the same instance")
  void shouldReturnTheSameUserControllerInstanceOnEveryCall() {

    try (MockedStatic<DriverManager> mockedDriverManager =
                 mockStatic(DriverManager.class)) {

      mockedDriverManager
              .when(() -> DriverManager.getConnection(
                      any(String.class),
                      any(Properties.class)))
              .thenReturn(mockConnection);

      DependencyContainer container = new DependencyContainer();

      UserController first = container.userController();
      UserController second = container.userController();

      assertSame(first, second);
    }
  }

  @Test
  @DisplayName("Constructor propagates PersistenceException when database connection fails")
  void shouldPropagatePersistenceExceptionWhenDatabaseConnectionFails() {

    SQLException cause = new SQLException("Connection refused");

    try (MockedStatic<DriverManager> mockedDriverManager =
                 mockStatic(DriverManager.class)) {

      mockedDriverManager
              .when(() -> DriverManager.getConnection(
                      any(String.class),
                      any(Properties.class)))
              .thenThrow(cause);

      assertThrows(
              PersistenceException.class,
              DependencyContainer::new);
    }
  }
}
