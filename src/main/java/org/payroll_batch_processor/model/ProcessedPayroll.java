package org.payroll_batch_processor.model;

import jakarta.persistence.*;

@Entity
@Table(name = "processed_payroll")
public class ProcessedPayroll {

    @Id
    private Long id;
    private String name;
    private double salary;
    private double tax;
    private double bonus;
    private double netSalary;

    public ProcessedPayroll() {
    }

    public ProcessedPayroll(Long id, String name, double salary, double tax, double bonus, double netSalary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.tax = tax;
        this.bonus = bonus;
        this.netSalary = netSalary;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getTax() {
        return tax;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public double getNetSalary() {
        return netSalary;
    }

    public void setNetSalary(double netSalary) {
        this.netSalary = netSalary;
    }

    @Override
    public String toString() {
        return "ProcessedPayroll{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                ", tax=" + tax +
                ", bonus=" + bonus +
                ", netSalary=" + netSalary +
                '}';
    }
}
