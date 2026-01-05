// File: src/com/controller/LogUtil.java
package com.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class LogUtil {

    public static void saveLog(String username, String action, String originalText, String resultText) {
        System.out.println("Saving log: " + username + " - " + action);
        String sql = "INSERT INTO logs (username, action, original_text, result_text, timestamp) VALUES (?, ?, ?, ?, NOW())";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, action);
            ps.setString(3, originalText);
            ps.setString(4, resultText);

            int rows = ps.executeUpdate();
            System.out.println("Rows inserted: " + rows);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
