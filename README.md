# Organization Analyzer

## Overview

This project analyzes an organization's structure using employee data from a CSV file.

It checks:

- Managers salary based on their subordinates
- Employees with long reporting hierarchy

---

## Features

- Identifies managers who are underpaid
- Identifies managers who are overpaid
- Detects employees with reporting depth more than 4 levels
- Reads input from CSV file
- Console-based output

---

## Input Format

CSV file format:

id,firstName,lastName,salary,managerId

Example:

1,John,CEO,100000,
2,Alice,Manager,60000,1
3,Bob,Manager,60000,1

---

## Rules

### Salary Rule

- Manager should earn at least 20% more than average of direct subordinates
- Manager should earn at most 50% more than average of direct subordinates

### Reporting Rule

- Employees should not have more than 4 managers between them and CEO

---

## How to Run

### Build project

mvn clean install

### Run application

mvn exec:java -Dexec.mainClass="com.company.Main"

---

## Output

The program prints:

- UNDERPAID managers
- OVERPAID managers
- Employees with too deep hierarchy

---

## Tech Stack

- Java
- Maven
- JUnit

---

## Notes

- Handles empty managerId for CEO
- Basic validation for CSV input
