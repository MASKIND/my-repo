package com.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * 数据库连接工具类（适配MySQL 5.7 + 空密码）
 */
public class DatabaseConnection {
    // 修正URL参数（移除时区、改用utf8，适配5.x驱动）
    private static final String URL = "jdbc:mysql://localhost:3306/student_management?useUnicode=true&characterEncoding=utf8&useSSL=false";
    private static final String USER = "root"; // 用户名保持root
    private static final String PASSWORD = ""; // 密码为空，直接留空字符串
    private static final String DRIVER = "com.mysql.jdbc.Driver";

    static {
        try {
            Class.forName(DRIVER);
            System.out.println("数据库驱动加载成功！");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new RuntimeException("驱动加载失败：" + e.getMessage());
        }
    }

    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("数据库连接成功！");
            return conn;
        } catch (SQLException e) {
            e.printStackTrace();
            // 针对空密码的精准提示
            throw new RuntimeException("连接失败：请检查MySQL root密码是否为空，或数据库是否存在！错误：" + e.getMessage());
        }
    }

    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
                System.out.println("连接已关闭！");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // 测试空密码连接
    public static void main(String[] args) {
        Connection conn = null;
        try {
            conn = getConnection();
        } finally {
            closeConnection(conn);
        }
    }
}