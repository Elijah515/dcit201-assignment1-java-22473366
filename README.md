# DCIT 201 -Assignment 1: Object-Oriented Programming in Java

**Name:** Asamoah Elijah Adofo\
**Student ID:** 22473366\
**Course:** DCIT 201 - Programming I\
**Academic Year:** 2026/2027\
**Repository:** https://github.com/Elijah515/dcit201-assignment1-java-22473366

## Project Structure

``` text
dcit201-assignment1-java-22473366
├── q1-encapsulation
├── q2-inheritance
├── q3-polymorphism
├── q4-abstraction
├── .gitignore
└── README.md
```

## How to Run the Programs

Each question is stored in a separate folder and can be compiled and
executed independently.

### Question 1: Encapsulation

``` bash
cd q1-encapsulation
javac *.java
java WalletTest
```

**Program Output:**

```text
John Stack (024****567): GHS 0.00
Kofi Mensah (024****321): GHS 0.00
Valid deposit: true
Deposit amount must be greater than zero.
Invalid deposit: false
Valid withdrawal: true
Incorrect PIN.
Invalid withdrawal (wrong PIN): false
Insufficient balance.
Insufficient balance: false
Additional deposit: true
John's balance: 5000.0
Daily withdrawal limit exceeded.
Daily limit exceeded: false
Successful transfer: true
John's balance after transfer: 4500.0
Kofi's balance after receiving transfer: 500.0
Cannot transfer to the same wallet.
Same wallet transfer: false
Successful PIN change: true
Incorrect old PIN.
Incorrect old PIN: false
Invalid phone number rejected: Invalid phone number.

Final wallet balances:
John Stack (024****567): GHS 4500.00
Kofi Mensah (024****321): GHS 500.00
```


### Question 2: Inheritance

``` bash
cd q2-inheritance
javac *.java
java VehicleTest
```

**Program Output:**
```text
Reg: GR-1234-24| Capacity: 15 | Route: Accra-Kasoa
Fare for 20 km: GHS 26.0
-------------------------
Reg: GR-5678-24| Capacity: 4 | Air Conditioned: Yes
Fare for 20 km: GHS 60.0
-------------------------
Reg: GR-9012-24| Capacity: 50 | Company: STC
Fare for 20 km: GHS 60.0
-------------------------
Reg: GR-3456-24| Capacity: 40 | Company: VIP Transport | WiFi: Yes
Fare for 20 km: GHS 120.0
```

### Question 3: Polymorphism

``` bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

**Program Output:**
```text
Staff ID: EMP001 | Name: Ama | Role: Salaried | Pay: GHS 3000.0
Staff ID: EMP002 | Name: Kofi | Role: Hourly | Pay: GHS 3800.0
Staff ID: EMP003 | Name: Yaw | Role: Commission | Pay: GHS 3000.0
Staff ID: EMP004 | Name: Akosua | Role: Intern | Pay: GHS 1200.0
Total Payroll: GHS 11000.0
10% Bonus: GHS 300.0
15% Bonus: GHS 450.0
Ama is on a fixed amount.
Kofi worked 180.0 hours.
Yaw made sales of GHS 10000.0
Akosua is on a fixed amount.
```

### Question 4: Abstraction

``` bash
cd q4-abstraction
javac *.java
java NotificationTest
```

**Program Output:**
```text
=== Sending Notifications ===
Channel: SMS | Recipient: 0241234567 | Message: Your registration was successf... | Cost: GHS 0.05
Channel: SMS | Recipient: 0201234567 | Message: Dear student, this is a remind... | Cost: GHS 0.1
Channel: Email | Recipient: student@gmail.com | Message: Your examination timetable is ... | Cost: GHS 0.0
Channel: Push | Recipient: tok_1234567890 | Message: You have a new notification. | Cost: GHS 0.0
Failed: Invalid recipient

Total Notification Cost: GHS 0.15

=== Scheduling Notifications ===
SMS scheduled for 2026-12-27 09:00
SMS scheduled for 2026-12-27 09:00
Email scheduled for 2026-12-27 09:00
```
------------------------------------------------------------------------

## Question 1: Encapsulation

### Why does MoMoWallet have no setBalance() and no getPin?
```text
The MoMoWallet class does not have a setBalance() method because the balance should only be changed through controlled methods such as deposit(), withdraw() and transfer(). These methods check the transaction rules before changing the balance.

It also does not have a getPin() method because the PIN is confidential and should not be exposed to other classes. Keeping it private helps protect the wallet from unauthorized access.
```
### What could go wrong if balance were public?
```text
If the balance were public, other classes could change it directly without using the wallet's validation methods. Someone could increase or decrease the balance without making a valid transaction. This would compromise the accuracy, security and reliability of the wallet.
```
## Question 2: Inheritance

### Vehicle Class Hierarchy

``` text
             Vehicle
          /     |      \
      Trotro   Taxi   IntercityBus
                         |
                       VipBus
```

### Attempting to Override getRegistrationNumber()

**Compiler Error:**
```text
.\Taxi.java:24: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```
**Explanation:**
```text
The getRegistrationNumber() method in the Vehicle class is declared as final. In Java, a final method cannot be overridden by a subclass. Therefore, when the Taxi class attempts to provide its own implementation of this method, the compiler reports an error. This ensures that subclasses use the original implementation defined in the Vehicle class.
```
## Question 3: Polymorphism

### Compile-Time and Run-Time Polymorphism
```text
Compile-time polymorphism: Demonstrated by the two overloaded calculateBonus() methods in the Payroll class. One calculates a 10% bonus, while the other accepts a percentage supplied by the caller. Java selects the appropriate method based on the arguments provided.

Run-time polymorphism: Demonstrated by method overriding in the Employee subclasses. Each subclass provides its own implementation of methods such as calculatePay() and getRole(). Java selects the appropriate implementation based on the actual object at run time.
```
### Why does each employee print the correct role even though the array type is Employee\[\]?
```text
The array stores objects of different subclasses of Employee. Java uses dynamic method dispatch to call the overridden getRole() method belonging to each object's actual class. Therefore, each employee displays the correct role even though the array reference type is Employee[]
```
## Question 4: Abstraction

### Attempting to Instantiate Notification

**Code Attempted:**

``` java
Notification notification = new Notification("recipient", "message");
```

**Compiler Error:**
``` java
NotificationTest.java:48: error: Notification is abstract; cannot be instantiated
        new Notification("recipient", "message");
        ^
1 error
```
**Explanation:**
```text
The Notification class is declared as an abstract class. In Java, an abstract class cannot be instantiated directly because it may contain abstract methods that have no implementation.

Instead, objects must be created from concrete subclasses such as SmsNotification, EmailNotification or PushNotification. These subclasses implement the abstract methods inherited from Notification.
```
### Why is Notification an Abstract Class while Schedulable is an Interface?

`Notification` is an abstract class because it provides shared fields and methods for all notification types.\
`Schedulable` is an interface because it defines a scheduling capability that only classes supporting scheduling need to implement.

------------------------------------------------------------------------

## Use of AI Tools
```text
I used AI tools to explain challenging parts of the assignment, clarify concepts and help me understand compiler errors. It served as a learning aid to improve my understanding of the assignment and its requirements.
```