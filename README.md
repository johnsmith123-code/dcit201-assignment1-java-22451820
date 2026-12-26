# DCIT 201 – Assignment 1 (Java)

## Student Information

- **Full Name:** Theophilus Yalley
- **Student ID:** 22451820
- **Course:** DCIT 201 – Programming Fundamentals
## GitHub Repository

[View my DCIT 201 Assignment 1 Repository](https://github.com/johnsmith123-code/dcit201-assignment1-java-22451820)
--- 
How to Compile and Run the Programs

Each question is stored in its own folder. Open the terminal in the main project directory and use the following commands.

Question 1 – Encapsulation

cd q1-encapsulation
javac *.java
java WalletTest

Question 2 – Inheritance

cd q2-inheritance
javac *.java
java VehicleTest

Question 3 – Polymorphism

cd q3-polymorphism
javac *.java
java PayrollTest

Question 4 – Abstraction

cd q4-abstraction
javac *.java
java NotificationTest

Question 1 – Encapsulation

Description

This question demonstrates encapsulation using a Mobile Money Wallet system.

The MoMoWallet class protects important wallet information by keeping its fields private and providing public methods for controlled access.

The program supports deposits, withdrawals, transfers, PIN changes and transaction tracking.

Sample Output

Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Successful transfer: true
Withdrawal above balance: false
Daily limit exceeded: false
PIN changed: true
Invalid phone caught: Invalid phone number

Final Wallet Details:
Ama Mensah (024****567): GHS 2000.00
Kojo Mensah (055****543): GHS 1000.00
Ama transactions: 3
Kojo transactions: 1

Explanation

A setBalance() method was not provided because the balance should only be changed through controlled transactions such as deposits, withdrawals and transfers.

A getPin() method was not provided because the PIN is confidential and should not be exposed.

Making the balance public would allow other classes to change it directly without validation, which could lead to incorrect balances.

Question 2 – Inheritance

Description

This question demonstrates inheritance using a vehicle transport system.

The Vehicle class serves as the parent class, while Trotro, Taxi and IntercityBus inherit its properties and methods.

The VipBus class inherits from IntercityBus, demonstrating multilevel inheritance.

Inheritance Structure

Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus

Sample Output

Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 21.00

Reg: GR-5678-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 40.80

Reg: GT-1111-25 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 50.00

Reg: GT-2222-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 120.00

Explanation

Inheritance allows a child class to reuse properties and methods from a parent class.

For example, Taxi, Trotro and IntercityBus inherit common vehicle information from the Vehicle class.

VipBus inherits from IntercityBus, demonstrating multilevel inheritance.

The final keyword prevents a method from being overridden by a subclass.

Question 3 – Polymorphism

Description

This question demonstrates polymorphism using an employee payroll system.

The program uses an Employee parent class and different employee subclasses, including HourlyEmployee, CommissionEmployee and Intern.

It demonstrates both compile-time and runtime polymorphism.

Sample Output

Staff ID: ST001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 3000.00
Staff ID: ST002 | Name: Kojo Asare | Role: Hourly | Pay: GHS 3800.00
Staff ID: ST003 | Name: Akosua Boateng | Role: Commission | Pay: GHS 2500.00
Staff ID: ST004 | Name: Yaw Owusu | Role: Intern | Pay: GHS 1200.00
Total payroll: GHS 10500.00
Ama 10% bonus: GHS 300.00
Ama 15% bonus: GHS 450.00
Ama Mensah is on a fixed salary.
Kojo Asare worked 180.0 hours.
Akosua Boateng made sales of GHS 10000.0.
Yaw Owusu is on a fixed stipend.

Explanation

Compile-time polymorphism: This is demonstrated through method overloading. The calculateBonus() method has different versions with different parameter lists.

Runtime polymorphism: This is demonstrated through method overriding. The subclasses provide their own implementations of methods such as calculatePay() and getRole().

An Employee array can store different employee subclass objects. Java determines which overridden method to execute based on the actual object type.

Question 4 – Abstraction

Description

This question demonstrates abstraction using a notification system.

The abstract Notification class provides common properties and methods for different notification types.

The program includes SmsNotification, EmailNotification and PushNotification.

It also uses the Schedulable interface to demonstrate how different notification types can support scheduling.

Sample Output

===== SENDING NOTIFICATIONS =====
Channel: SMS | Recipient: 0241234567 | Message: Your registration has been com... | Cost: GHS 0.05
Channel: SMS | Recipient: 0551234567 | Message: This is a very long notificati... | Cost: GHS 0.10
Failed: Invalid recipient for SMS
Channel: Email | Recipient: student@example.com | Message: Your examination timetable is ... | Cost: GHS 0.00
Channel: Push Notification | Recipient: tok_123456789 | Message: You have received a new announ... | Cost: GHS 0.00

Total notification cost: GHS 0.15

===== SCHEDULING NOTIFICATIONS =====
SMS scheduled for 2026-12-27 09:00 AM to 0241234567
SMS scheduled for 2026-12-27 09:00 AM to 0551234567
Email scheduled for 2026-12-27 09:00 AM to student@example.com

Explanation

An abstract class cannot be instantiated directly. The Notification class provides common features that its subclasses can use and requires subclasses to implement specific notification behaviour.

The Schedulable interface defines the scheduling capability.

SmsNotification and EmailNotification implement the interface, while PushNotification does not.

AI Tool Usage Declaration

AI assistance was used during this assignment,  explaining Java concepts and clarifying compiler errors.  