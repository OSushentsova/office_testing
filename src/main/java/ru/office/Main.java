package ru.office;

import java.sql.*;

public class Main {

    public static void main(String[] args) {
        String jdbcUrl = "jdbc:h2:C:./Office";

        try (Connection conn = DriverManager.getConnection(jdbcUrl)) {
            conn.setAutoCommit(false);

            System.out.println("Подключение к БД успешно\n");

//            OfficeTasks.task1_findAndMoveAnn(conn);
//
//            OfficeTasks.task2_fixNameCase(conn);
//
//            OfficeTasks.task3_countITEmployees(conn);

            boolean result = DeleteDepartment.testCascadeDelete(conn, 2);

            // Откатываем изменения - база возвращается в исходное состояние
            conn.rollback();
            System.out.println("\n✓ Изменения отменены (rollback) - база восстановлена");

            System.out.println("\n" + "=".repeat(50));
            System.out.println("ИТОГ ПРОВЕРКИ:");
            System.out.println(result ?
                    "СИСТЕМА СООТВЕТСТВУЕТ ТРЕБОВАНИЮ" :
                    "СИСТЕМА НЕ СООТВЕТСТВУЕТ ТРЕБОВАНИЮ");

        } catch (SQLException e) {
            System.err.println("Ошибка при работе с БД: " + e.getMessage());
            e.printStackTrace();
        }
    }
}