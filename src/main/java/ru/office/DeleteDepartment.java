package ru.office;

import java.sql.*;
import java.util.*;

public class DeleteDepartment {
    public static boolean testCascadeDelete(Connection conn, int departmentId) throws SQLException {
        System.out.println("=== ТЕСТ: Проверка каскадного удаления ===");
        System.out.println("Удаляемый отдел ID: " + departmentId);

        String deptName = null;
        int employeesBefore = 0;

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "SELECT Name FROM DEPARTMENT WHERE ID = " + departmentId)) {
            if (rs.next()) deptName = rs.getString("Name");
        }

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "SELECT COUNT(*) as cnt FROM EMPLOYEE WHERE DepartmentID = " + departmentId)) {
            if (rs.next()) employeesBefore = rs.getInt("cnt");
        }

        System.out.println("Отдел: " + deptName);
        System.out.println("Сотрудников до удаления: " + employeesBefore);

        try (Statement stmt = conn.createStatement()) {
            int deleted = stmt.executeUpdate("DELETE FROM DEPARTMENT WHERE ID = " + departmentId);
            System.out.println("Удалено отделов: " + deleted);
        }

        int employeesAfter = 0;
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "SELECT COUNT(*) as cnt FROM EMPLOYEE WHERE DepartmentID = " + departmentId)) {
            if (rs.next()) employeesAfter = rs.getInt("cnt");
        }

        System.out.println("Сотрудников после удаления: " + employeesAfter);

        boolean requirementMet = (employeesAfter == 0);

        System.out.println("\n=== РЕЗУЛЬТАТ ===");
        System.out.println(requirementMet ?
                "Требование ВЫПОЛНЯЕТСЯ" :
                "Требование НЕ ВЫПОЛНЯЕТСЯ");

        return requirementMet;
    }
}
