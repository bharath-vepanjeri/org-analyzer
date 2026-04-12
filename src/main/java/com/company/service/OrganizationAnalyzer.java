
package com.company.service;

import com.company.model.Employee;

import java.util.*;

public class OrganizationAnalyzer {

    private Map<Integer, Employee> employees = new HashMap<>();
    private Map<Integer, List<Employee>> hierarchy = new HashMap<>();
    private Employee ceo;

    public void build(List<Employee> list) {
        for (Employee e : list) {
            employees.put(e.getId(), e);

            if (e.getManagerId() == null) {
                ceo = e;
            } else {
                hierarchy.computeIfAbsent(e.getManagerId(), k -> new ArrayList<>()).add(e);
            }
        }
    }

    public void analyzeSalaries() {
        for (Employee manager : employees.values()) {

            List<Employee> subs = hierarchy.get(manager.getId());
            if (subs == null || subs.isEmpty()) continue;

            double avg = subs.stream().mapToDouble(Employee::getSalary).average().orElse(0);

            double min = avg * 1.2;
            double max = avg * 1.5;

            if (manager.getSalary() < min) {
                System.out.println("UNDERPAID: " + manager.getFirstName() +
                        " by " + (min - manager.getSalary()));
            } else if (manager.getSalary() > max) {
                System.out.println("OVERPAID: " + manager.getFirstName() +
                        " by " + (manager.getSalary() - max));
            }
        }
    }

    public void analyzeDepth() {
        dfs(ceo, 0);
    }

    private void dfs(Employee e, int depth) {
        if (depth > 4) {
            System.out.println("TOO DEEP: " + e.getFirstName() +
                    " exceeds by " + (depth - 4));
        }

        List<Employee> subs = hierarchy.get(e.getId());
        if (subs == null) return;

        for (Employee child : subs) {
            dfs(child, depth + 1);
        }
    }
}
