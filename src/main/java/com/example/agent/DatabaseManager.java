package com.example.agent;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {

    private static final String DB_URL = "jdbc:duckdb:bot_memory.duckdb";

    public static void setupDatabase() {
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {

            // ตารางโปรไฟล์ผู้ใช้
            String createTableSQL = "CREATE TABLE IF NOT EXISTS user_profiles (" +
                    "discord_id VARCHAR PRIMARY KEY, " +
                    "stock_name VARCHAR, " +
                    "invest_style VARCHAR" +
                    ")";
            stmt.execute(createTableSQL);

            // ตารางใหม่: สำหรับเก็บราคาล่าสุดที่เคยเตือนไป ป้องกันการเตือนซ้ำ
            String createPriceTableSQL = "CREATE TABLE IF NOT EXISTS last_tracked_prices (" +
                    "stock_symbol VARCHAR PRIMARY KEY, " +
                    "last_price DOUBLE" +
                    ")";
            stmt.execute(createPriceTableSQL);

            System.out.println("🦆 โหลดฐานข้อมูลเป็ดน้อยเวอร์ชันแจ้งเตือนสำเร็จ!");

        } catch (Exception e) {
            System.err.println("❌ เกิดข้อผิดพลาดในการสร้างฐานข้อมูล: " + e.getMessage());
        }
    }

    public static void saveProfile(String discordId, String stockName, String investStyle) {
        String sql = "INSERT INTO user_profiles (discord_id, stock_name, invest_style) VALUES (?, ?, ?) " +
                "ON CONFLICT (discord_id) DO UPDATE SET stock_name = excluded.stock_name, invest_style = excluded.invest_style";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, discordId);
            pstmt.setString(2, stockName);
            pstmt.setString(3, investStyle);
            pstmt.executeUpdate();
            System.out.println("💾 บันทึกความจำลง DuckDB สำเร็จ!");
        } catch (Exception e) {
            System.err.println("❌ บันทึกข้อมูลพลาด: " + e.getMessage());
        }
    }

    public static String getProfile(String discordId) {
        String sql = "SELECT stock_name, invest_style FROM user_profiles WHERE discord_id = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, discordId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return "ข้อมูลเจ้านาย: สนใจหุ้น [" + rs.getString("stock_name") + "] และมีสไตล์การลงทุนแบบ [" + rs.getString("invest_style") + "]";
            }
        } catch (Exception e) {
            System.err.println("❌ ดึงข้อมูลพลาด: " + e.getMessage());
        }
        return null;
    }

    public static String getSavedStock(String discordId) {
        String sql = "SELECT stock_name FROM user_profiles WHERE discord_id = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, discordId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) return rs.getString("stock_name");
        } catch (Exception e) { System.err.println("❌ ดึงชื่อหุ้นพลาด: " + e.getMessage()); }
        return null;
    }

    // ดึงรายชื่อคนทั้งหมดในระบบเพื่อส่งการแจ้งเตือน
    public static List<String[]> getAllProfiles() {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT discord_id, stock_name, invest_style FROM user_profiles";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new String[]{rs.getString("discord_id"), rs.getString("stock_name"), rs.getString("invest_style")});
            }
        } catch (Exception e) { System.err.println("❌ getAllProfiles พลาด: " + e.getMessage()); }
        return list;
    }

    // ฟังก์ชันจัดการตารางราคาล่าสุด
    public static double getLastTrackedPrice(String symbol) {
        String sql = "SELECT last_price FROM last_tracked_prices WHERE stock_symbol = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, symbol);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) return rs.getDouble("last_price");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return -1;
    }

    public static void saveTrackedPrice(String symbol, double price) {
        String sql = "INSERT INTO last_tracked_prices (stock_symbol, last_price) VALUES (?, ?) " +
                "ON CONFLICT (stock_symbol) DO UPDATE SET last_price = excluded.last_price";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, symbol);
            pstmt.setDouble(2, price);
            pstmt.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}