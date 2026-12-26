# DCIT 201 – Assignment 1 (Java)

## Student Information

- **Full Name:** Theophilus Yalley
- **Student ID:** 22451820
- **Course:** DCIT 201 – Programming Fundamentals

--- 
## How to Compile and Run the Programs

Each question is stored in its own folder. Open the terminal in the relevant folder and use the following commands.
### Question 1 – Encapsulation

```bash
cd q1-encapsulation
javac *.java
java WalletTest
cd q2-inheritance
javac *.java
java VehicleTest
cd q3-polymorphism
javac *.java
java PayrollTest
cd q4-abstraction
javac *.java
java NotificationTest


---

# Question 1 – Encapsulation

## Program Output

```text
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
```

## Explanation

**Why is there no setBalance() method?**

The balance should only change through controlled operations such as deposits, withdrawals and transfers. This prevents unauthorized or invalid changes.

**Why is there no getPin() method?**

The PIN is confidential. Providing a getter could expose the user's security information.

**What could go wrong if balance were public?**

Anyone could change the balance directly without following the wallet's rules. This could cause unauthorized changes and incorrect balances.

---

# Question 2 – Inheritance

## Class Hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

## Program Output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 21.00

Reg: GR-5678-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 40.80

Reg: GT-1111-25 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 50.00

Reg: GT-2222-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 120.00
```

## Overriding Test

Compiler error:

```text
Taxi.java:34: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
              ^
  overridden method is final
1 error
```

**Explanation:**

The error occurred because `getRegistrationNumber()` in Vehicle was declared `final`. A final method cannot be overridden by a subclass.

---

# Question 3 – Polymorphism

## Program Output

```text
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
```

## Explanation

**Which parts demonstrate compile-time and run-time polymorphism?**

Compile-time polymorphism is demonstrated through method overloading in `calculateBonus()`. The method has different parameter lists.

Run-time polymorphism is demonstrated through method overriding. The subclasses provide their own implementations of methods such as `calculatePay()` and `getRole()`.

**Why does each employee print the correct role even though the array type is Employee[]?**

The array stores different employee objects. Java identifies the actual object type at runtime and calls the appropriate overridden method. This allows each employee to display the correct role and pay.

---

# Question 4 – Abstraction

## Program Output

```text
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
```

## Abstract Class Test

Compiler error:

```text
NotificationTest.java:54: error: Notification is abstract; cannot be instantiated
Notification test = new Notification("0241234567", "Hello");
                    ^
1 error
```

**Explanation:**

The error occurred because Notification is an abstract class. Abstract classes cannot be instantiated directly.

**Why is Notification an abstract class while Schedulable is an interface?**

Notification is an abstract class because it contains shared properties and methods for different notification types, as well as abstract methods that subclasses must implement.

Schedulable is an interface because it defines a capability that classes can implement. SMS and Email support scheduling, while Push Notification does not.

---

# AI Tool Usage Declaration

AI assistance was used during this assignment, including explaining Java concepts and compiler errors. 
