package ru.office;

import java.sql.*;

public class OfficeTasks {
    public static void task1_findAndMoveAnn(Connection conn) {
        System.out.println("=== ЗАДАНИЕ 1: Поиск сотрудника Ann и перевод в HR ===");

        String findAnnSql = "SELECT e.ID, d.Name as DeptName " +
                "FROM EMPLOYEE e " +
                "LEFT JOIN DEPARTMENT d ON e.DepartmentID = d.ID " +
                "WHERE e.Name = 'Ann'";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(findAnnSql)) {

            int annCount = 0;
            int annId = -1;
            String currentDept = "не назначен";

            while (rs.next()) {
                annCount++;
                annId = rs.getInt("ID");
                currentDept = rs.getString("DeptName");
                if (currentDept == null) currentDept = "не назначен";
            }

            System.out.println("Количество сотрудников с именем Ann: " + annCount);

            if (annCount == 1) {
                System.out.println("Отдел: " + currentDept);

                String findHRSql = "SELECT ID FROM DEPARTMENT WHERE Name = 'HR'";
                try (Statement hrStmt = conn.createStatement();
                     ResultSet hrRs = hrStmt.executeQuery(findHRSql)) {

                    if (hrRs.next()) {
                        int hrId = hrRs.getInt("ID");

                        String updateSql = "UPDATE EMPLOYEE SET DepartmentID = " + hrId + " WHERE ID = " + annId;
                        try (Statement updateStmt = conn.createStatement()) {
                            int updated = updateStmt.executeUpdate(updateSql);
                            if (updated > 0) {
                                System.out.println("Результат перевода Ann в отдел HR: УСПЕШНО");
                            } else {
                                System.out.println("Результат перевода Ann в отдел HR: ОШИБКА");
                            }
                        }
                    } else {
                        System.out.println("Результат перевода Ann в отдел HR: ОТДЕЛ HR НЕ НАЙДЕН");
                    }
                }
            } else if (annCount == 0) {
                System.out.println("Результат перевода Ann в отдел HR: СОТРУДНИК НЕ НАЙДЕН");
            } else {
                System.out.println("Результат перевода Ann в отдел HR: НАЙДЕНО НЕСКОЛЬКО (" + annCount + ")");
            }

        } catch (SQLException e) {
            System.err.println("Ошибка в задании 1: " + e.getMessage());
        }
    }

    public static int task2_fixNameCase(Connection conn) throws SQLException {
        System.out.println("\n=== ЗАДАНИЕ 2: Исправление регистра имен ===");

        String selectSql = "SELECT ID, Name FROM EMPLOYEE";
        int fixedCount = 0;

        try (Statement selectStmt = conn.createStatement();
             ResultSet rs = selectStmt.executeQuery(selectSql)) {

            while (rs.next()) {
                int id = rs.getInt("ID");
                String name = rs.getString("Name");

                if (name != null && !name.isEmpty() && Character.isLowerCase(name.charAt(0))) {
                    String correctedName = name.substring(0, 1).toUpperCase() + name.substring(1);

                    String updateSql = "UPDATE EMPLOYEE SET Name = ? WHERE ID = ?";
                    try (PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {
                        updateStmt.setString(1, correctedName);
                        updateStmt.setInt(2, id);
                        updateStmt.executeUpdate();
                        fixedCount++;
                        System.out.println("  Исправлено: '" + name + "' -> '" + correctedName + "'");
                    }
                }
            }
        }

        System.out.println("Количество исправленных имен: " + fixedCount);
        return fixedCount;
    }

    public static int task3_countITEmployees(Connection conn) throws SQLException {
        System.out.println("\n=== ЗАДАНИЕ 3: Подсчет сотрудников в IT-отделе ===");

        String findITSql = "SELECT ID FROM DEPARTMENT WHERE Name = 'IT'";
        int itCount = 0;

        try (Statement findStmt = conn.createStatement();
             ResultSet rs = findStmt.executeQuery(findITSql)) {

            if (rs.next()) {
                int itId = rs.getInt("ID");

                String countSql = "SELECT COUNT(*) as cnt FROM EMPLOYEE WHERE DepartmentID = ?";
                try (PreparedStatement countStmt = conn.prepareStatement(countSql)) {
                    countStmt.setInt(1, itId);
                    try (ResultSet countRs = countStmt.executeQuery()) {
                        if (countRs.next()) {
                            itCount = countRs.getInt("cnt");
                        }
                    }
                }
            }
        }

        System.out.println("Количество сотрудников в IT-отделе: " + itCount);
        return itCount;
    }
}