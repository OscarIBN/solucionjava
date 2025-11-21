package com.miniblog;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class PostgreSQLConnectionTest {

    private static final String URL = "jdbc:postgresql://localhost:5432/blog";
    private static final String USER = "postgres";
    private static final String PASSWORD = "123456789";

    @Test
    public void testConnection() {
        try {
            // Cargar el driver de PostgreSQL
            Class.forName("org.postgresql.Driver");
            
            // Intentar conectar
            System.out.println("Intentando conectar a PostgreSQL...");
            System.out.println("URL: " + URL);
            System.out.println("Usuario: " + USER);
            
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            
            assertNotNull(connection, "La conexión no debería ser null");
            assertFalse(connection.isClosed(), "La conexión debería estar abierta");
            
            // Probar una consulta simple
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT version();");
            
            if (resultSet.next()) {
                String version = resultSet.getString(1);
                System.out.println("✓ Conexión exitosa!");
                System.out.println("Versión de PostgreSQL: " + version);
            }
            
            // Verificar que la base de datos existe
            resultSet = statement.executeQuery("SELECT current_database();");
            if (resultSet.next()) {
                String database = resultSet.getString(1);
                System.out.println("Base de datos actual: " + database);
                assertEquals("blog", database, "La base de datos debería ser 'blog'");
            }
            
            // Verificar que las tablas existen
            resultSet = statement.executeQuery(
                "SELECT table_name FROM information_schema.tables " +
                "WHERE table_schema = 'public' ORDER BY table_name;"
            );
            
            System.out.println("\nTablas encontradas:");
            int tableCount = 0;
            while (resultSet.next()) {
                tableCount++;
                System.out.println("  - " + resultSet.getString(1));
            }
            
            if (tableCount == 0) {
                System.out.println("⚠ ADVERTENCIA: No se encontraron tablas. Ejecuta el script DDL.");
            } else {
                System.out.println("✓ Total de tablas: " + tableCount);
            }
            
            resultSet.close();
            statement.close();
            connection.close();
            
            System.out.println("\n✓ Test de conexión completado exitosamente!");
            
        } catch (ClassNotFoundException e) {
            fail("Driver de PostgreSQL no encontrado: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("✗ Error al conectar: " + e.getMessage());
            e.printStackTrace();
            fail("Error al conectar a PostgreSQL: " + e.getMessage());
        }
    }
    
    @Test
    public void testDatabaseExists() {
        try {
            // Conectar a la base de datos postgres por defecto para verificar si blog existe
            String defaultUrl = "jdbc:postgresql://localhost:5432/postgres";
            Connection connection = DriverManager.getConnection(defaultUrl, USER, PASSWORD);
            
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(
                "SELECT 1 FROM pg_database WHERE datname = 'blog';"
            );
            
            if (resultSet.next()) {
                System.out.println("✓ La base de datos 'blog' existe");
            } else {
                System.out.println("⚠ La base de datos 'blog' NO existe. Créala con: CREATE DATABASE blog;");
            }
            
            resultSet.close();
            statement.close();
            connection.close();
            
        } catch (Exception e) {
            System.err.println("Error al verificar la base de datos: " + e.getMessage());
        }
    }
}

