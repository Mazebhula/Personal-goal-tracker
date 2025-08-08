package org.denzhe;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateDB {

    public static final String DISK_DB_URL = "jdbc:sqlite:goals.db";
    public CreateDB() {
        try (final Connection connection = DriverManager.getConnection(DISK_DB_URL)) {
            Statement statement = connection.createStatement();
            statement.executeUpdate( "CREATE TABLE IF NOT EXISTS goals( ID INTEGER PRIMARY KEY AUTOINCREMENT, goalTitle, user )" );
            System.out.println("Connected to database ");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
