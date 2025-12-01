package com.bajajfinserv.health.service;

import org.springframework.stereotype.Service;

@Service
public class SqlQueryService {

    private static final String REGISTRATION_NUMBER = "22BCE20515";

    public String constructSqlQuery() {
        int lastTwoDigits = extractLastTwoDigits(REGISTRATION_NUMBER);
        
        System.out.println("Registration number: " + REGISTRATION_NUMBER);
        System.out.println("Last two digits: " + lastTwoDigits);
        
        String sqlQuery;
        
        if (lastTwoDigits % 2 == 1) {
            System.out.println("Odd registration number - solving Question 1");
            sqlQuery = solveQuestionOne();
        } else {
            System.out.println("Even registration number - solving Question 2");
            sqlQuery = solveQuestionTwo();
        }
        
        System.out.println("Generated SQL Query: " + sqlQuery);
        
        return sqlQuery;
    }

    private int extractLastTwoDigits(String registrationNumber) {
        String numericPart = registrationNumber.replaceAll("[^0-9]", "");
        
        if (numericPart.length() >= 2) {
            String lastTwo = numericPart.substring(numericPart.length() - 2);
            return Integer.parseInt(lastTwo);
        } else if (numericPart.length() == 1) {
            return Integer.parseInt(numericPart);
        }
        
        return 0;
    }

    private String solveQuestionOne() {
        StringBuilder queryBuilder = new StringBuilder();
        
        queryBuilder.append("WITH FilteredPayments AS (");
        queryBuilder.append("SELECT EMP_ID, SUM(AMOUNT) AS TOTAL_SALARY ");
        queryBuilder.append("FROM PAYMENTS ");
        queryBuilder.append("WHERE DAY(PAYMENT_TIME) != 1 ");
        queryBuilder.append("GROUP BY EMP_ID");
        queryBuilder.append("), ");
        queryBuilder.append("RankedEmployees AS (");
        queryBuilder.append("SELECT d.DEPARTMENT_NAME, fp.TOTAL_SALARY AS SALARY, ");
        queryBuilder.append("CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) AS EMPLOYEE_NAME, ");
        queryBuilder.append("TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) AS AGE, ");
        queryBuilder.append("ROW_NUMBER() OVER (PARTITION BY d.DEPARTMENT_ID ORDER BY fp.TOTAL_SALARY DESC) AS ranking ");
        queryBuilder.append("FROM EMPLOYEE e ");
        queryBuilder.append("JOIN FilteredPayments fp ON e.EMP_ID = fp.EMP_ID ");
        queryBuilder.append("JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID");
        queryBuilder.append(") ");
        queryBuilder.append("SELECT DEPARTMENT_NAME, SALARY, EMPLOYEE_NAME, AGE ");
        queryBuilder.append("FROM RankedEmployees ");
        queryBuilder.append("WHERE ranking = 1");
        
        return queryBuilder.toString();
    }

    private String solveQuestionTwo() {
        StringBuilder queryBuilder = new StringBuilder();
        
        queryBuilder.append("WITH HighEarners AS (");
        queryBuilder.append("SELECT e.EMP_ID, e.FIRST_NAME, e.LAST_NAME, e.DOB, e.DEPARTMENT, p.AMOUNT ");
        queryBuilder.append("FROM EMPLOYEE e ");
        queryBuilder.append("JOIN PAYMENTS p ON e.EMP_ID = p.EMP_ID ");
        queryBuilder.append("WHERE p.AMOUNT > 70000");
        queryBuilder.append("), ");
        queryBuilder.append("DepartmentStats AS (");
        queryBuilder.append("SELECT d.DEPARTMENT_ID, d.DEPARTMENT_NAME, ");
        queryBuilder.append("AVG(TIMESTAMPDIFF(YEAR, he.DOB, CURDATE())) AS AVERAGE_AGE, ");
        queryBuilder.append("GROUP_CONCAT(CONCAT(he.FIRST_NAME, ' ', he.LAST_NAME) ORDER BY he.EMP_ID SEPARATOR ', ') AS EMPLOYEE_LIST ");
        queryBuilder.append("FROM DEPARTMENT d ");
        queryBuilder.append("JOIN HighEarners he ON d.DEPARTMENT_ID = he.DEPARTMENT ");
        queryBuilder.append("GROUP BY d.DEPARTMENT_ID, d.DEPARTMENT_NAME");
        queryBuilder.append(") ");
        queryBuilder.append("SELECT DEPARTMENT_NAME, ROUND(AVERAGE_AGE, 2) AS AVERAGE_AGE, ");
        queryBuilder.append("SUBSTRING_INDEX(EMPLOYEE_LIST, ', ', 10) AS EMPLOYEE_LIST ");
        queryBuilder.append("FROM DepartmentStats ");
        queryBuilder.append("ORDER BY DEPARTMENT_ID DESC");
        
        return queryBuilder.toString();
    }
}