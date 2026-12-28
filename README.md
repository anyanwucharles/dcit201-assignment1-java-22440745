# DCIT 201 Assignment 1 - Java

## Student Details
- *Full Name:* Anyanwu Charles Chisom
- *Index Number / Student ID:* 22440745
- *Repository Link:* https://github.com/<anyanwucharles>/dcit201-assignment1-java-22440745

## Repository Structure
- q1-encapsulation/
- q2-inheritance/
- q3-polymorphism/
- q4-abstraction/
- README.md
- .gitignore (excludes *.class)

## How to Run & Outputs

### Question 1: Encapsulation
- *How to run:* <add compile/run commands>
- *Output:*
```text
<Valid deposit (2000): true
Invalid deposit (-100): false
Withdraw wrong PIN: false
Withdraw 400 (valid): true
Transfer 500 to Kwame: true
Withdraw > balance: false
Withdraw 4200 (exceeds daily limit): false
Change PIN (invalid): false
Change PIN (valid): true
Caught invalid phone number: Phone number must be 10 digits starting with 0.
--- Final Wallets ---
Ama Mensah (024**567): GHS 7100.00 | Transactions: 4
Kwame Boateng (020**543): GHS 500.00 | Transactions: 1
PS C:\Users\CHISOM\Desktop\DCIT201-Assignment1\q1-encapsulation> >
<Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina | Fare (20 km): GHS 21.00
Reg: GW-4410-23 | Capacity: 4 | A/C: Yes | Fare (20 km): GHS 45.60
Reg: GC-8821-22 | Capacity: 45 | Company: STC | Fare (20 km): GHS 50.00
Reg: GT-9901-25 | Capacity: 36 | Company: VIP Jeoun | Wi-Fi: Yes | Fare (20 km): GHS 90.00
PS C:\Users\CHISOM\Desktop\DCIT201-Assignment1\q2-inheritance> >
<EMP-001 | Ama Mensah | Role: Salaried | Pay: GHS 4500.00
EMP-002 | Kwame Boateng | Role: Hourly | Pay: GHS 6387.50
EMP-003 | Efua Owusu | Role: Commission | Pay: GHS 3200.00
EMP-004 | Kojo Appiah | Role: Intern | Pay: GHS 1200.00
Total Payroll: GHS 15287.50
Bonus (default 10%) for Ama Mensah: GHS 450.00
Bonus (15%) for Ama Mensah: GHS 675.00
Ama Mensah is on a fixed amount (GHS 4500.00).
Kwame Boateng worked 175.0 hours.
Efua Owusu made GHS 15000.00 in sales.
Kojo Appiah is on a fixed amount (GHS 1200.00).
PS C:\Users\CHISOM\Desktop\DCIT201-Assignment1\q3-polymorphism> >
cd q4-abstraction
javac Schedulable.java Notification.java SmsNotification.java EmailNotification.java PushNotification.java NotificationService.java NotificationTest.java
java -cp . NotificationTest