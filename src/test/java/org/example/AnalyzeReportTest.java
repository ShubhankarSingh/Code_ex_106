package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class AnalyzeReportTest {

    private Employee ceo;
    private Employee manager1;
    private Employee emp1;
    private Employee emp2;
    private Employee emp3;

    @BeforeEach
    void setup() {
        ceo = new Employee(1, "Alice", "CEO", 200000, null);
        manager1 = new Employee(2, "Bob", "Manager", 70000, 1);
        emp1 = new Employee(3, "Ram", "Developer", 50000, 2);
        emp2 = new Employee(4, "Shyam", "Developer", 60000, 2);
        emp3 = new Employee(5, "Rita", "SRE",30000, 4);

    }

    @Test
    void testManagerSalaryTooLow() {
        // Manager is underpaid
        manager1.setSalary(50000); // should be at least 20 % higher tha avg sub. salary
        List<Employee> employees = List.of(ceo, manager1, emp1, emp2);
        AnalyzeReport report = new AnalyzeReport(employees);
        String output = TestUtils.captureSystemOut(report::analyzeManagerSalaries);

        System.out.println(output);
        assertTrue(output.toLowerCase().contains("less"),
                "Expected Bob to earn LESS than required");
    }

    @Test
    void testReportingLineTooLong() {
        List<Employee> employees = List.of(ceo, manager1, emp1, emp2, emp3);
        AnalyzeReport report = new AnalyzeReport(employees);

        String output = TestUtils.captureSystemOut(report::analyzeReportingLines);
        assertTrue(output.contains("Rita"), "Expected Rita to have a lon reporting line");
    }
}
