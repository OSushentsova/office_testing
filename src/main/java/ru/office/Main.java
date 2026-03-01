package ru.office;

import java.sql.*;

public class Main {

    public static void main(String[] args) {
        String jdbcUrl = "jdbc:h2:C:./Office";

        try (Connection conn = DriverManager.getConnection(jdbcUrl)) {
            System.out.println("Подключение к БД успешно\n");

            OfficeTasks.task1_findAndMoveAnn(conn);

            OfficeTasks.task2_fixNameCase(conn);

            OfficeTasks.task3_countITEmployees(conn);

        } catch (SQLException e) {
            System.err.println("Ошибка при работе с БД: " + e.getMessage());
            e.printStackTrace();
        }
    }
}