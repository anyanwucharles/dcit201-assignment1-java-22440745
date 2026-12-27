# DCIT 201 Assignment 1 - Java

## AI Tool Usage Statement
I used an AI coding assistant to help draft, review, and troubleshoot parts of the code and explanations. I manually reviewed, compiled, and tested the code in VS Code before committing.

## Repository Structure
- q1-encapsulation/ — MoMoWallet.java and WalletTest.java
- q2-inheritance/ — Pending
- q3-polymorphism/ — Pending
- q4-abstraction/ — Pending

## Question 1: Encapsulation (MoMoWallet)

- Why there is no setBalance(): External callers should not overwrite the balance directly because that bypasses validation rules such as positive amounts, PIN checks, DAILY_LIMIT (5000.0), and transactionCount updates. Balances must only change through deposit(), withdraw(), and transfer().
- Why there is no getPin(): Exposing a PIN getter leaks sensitive authentication data outside the class. PIN verification belongs inside MoMoWallet during operations like withdraw(), transfer(), and changePin().
- What could go wrong if balance were public: Outside code could set balance to a negative value, drain funds without incrementing transactionCount, bypass DAILY_LIMIT, or leave the wallet state inconsistent with its transaction history.

## Question 2: Inheritance (Transport Fares)

### Class Hierarchy
```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```
    Taxi.java: error:``` getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final

## Question 3: Polymorphism (Staff Payroll)

- *Compile-time polymorphism (overloading):* Payroll.calculateBonus(Employee e) (10% default) and Payroll.calculateBonus(Employee e, double percent) are overloaded methods resolved at compile time based on the parameter list.
- *Run-time polymorphism (overriding):* calculatePay(), getRole(), and toString() are overridden in the hierarchy (Employee, HourlyEmployee, CommissionEmployee, and Intern), so dynamic method dispatch selects the subclass implementation at runtime.
- *Why Employee[] still prints the right role:* Even though the array reference type is Employee, each element points to its actual runtime object, so Employee.toString() calls that object's overridden getRole() and calculatePay() methods.