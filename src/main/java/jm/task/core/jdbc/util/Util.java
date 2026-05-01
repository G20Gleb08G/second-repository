package jm.task.core.jdbc.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Util {

    // Настройки подключения к твоей базе
    private static final String DB_URL = "jdbc:mysql://localhost:3306/FirstDB?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "Gl_2008_eb";   // ←←← ОБЯЗАТЕЛЬНО ИЗМЕНИ НА СВОЙ ПАРОЛЬ

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }
}
