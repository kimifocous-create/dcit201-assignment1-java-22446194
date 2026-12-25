# DCIT 201 Assignment 1: OOP Principles in Java

**Name:** Manaf Sulemani
**Student ID:** 22446194
**Repository:** https://github.com/kimifocous-create/dcit201-assignment1-java-22446194

## Question 1: Encapsulation

Run:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```
Deposit 8000: true
Deposit -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to null: false
Transfer to self: false
Kofi withdraws more than balance: false
Ama breaks daily limit (4500): false
Change PIN with wrong old PIN: false
Change PIN to 12: false
Change PIN to 4321: true
Old PIN after change: false
New PIN after change: true
Invalid phone caught: Phone number must be 10 digits starting with 0
Invalid PIN caught: PIN must be exactly 4 digits
Ama transactions: 4
Ama Mensah (024****567): GHS 7190.00
Kofi Boateng (020****543): GHS 300.00
```

### In your README

There is no `setBalance()` because the balance should only change through `deposit()`, `withdraw()` and `transfer()`, which check the rules. There is no `getPin()` because no outside code needs to know the PIN. The class checks it internally, so exposing it would let anyone who holds the object withdraw money.

If `balance` were public, any code could write `wallet.balance = 1000000;` or make it negative, skipping the PIN check, the daily limit and the transaction count.

## Question 2: Inheritance

Run:

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Reg: GR-1234-24 | Capacity: 15
Fare for 20 km: GHS 35.00
Reg: GT-2345-23 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GW-3456-22 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-4567-21 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 70.00
Reg: GE-5678-25 | Capacity: 33 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 135.00
```

### In your README

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Adding this method to `Taxi`:

```java
@Override
public String getRegistrationNumber() { return "X"; }
```

gives this error:

```
Taxi.java:21: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`, so no subclass may override it. This guarantees every vehicle reports the number it was created with.

## Question 3: Polymorphism

Run:

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
S001 | Akua Owusu | Salaried | GHS 4500.00
S002 | Yaw Darko | Hourly | GHS 4375.00
S003 | Esi Quaye | Commission | GHS 3500.00
S004 | Kwame Asante | Intern | GHS 1200.00
Total payroll: GHS 13575.00
Default bonus for Akua Owusu: GHS 450.00
15% bonus for Akua Owusu: GHS 675.00
Akua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Esi Quaye sold GHS 30000.00
Kwame Asante is on a fixed amount
```

### In your README

**Compile-time polymorphism:** the two overloaded `calculateBonus` methods in `Payroll`. The compiler picks one based on the arguments.

**Run-time polymorphism:** the overridden `calculatePay()` and `getRole()` methods, called through `Employee` references in `toString()` and `totalPayroll()`.

Each employee prints the correct role although the array type is `Employee[]` because Java uses dynamic method dispatch. The array type decides which methods may be called, but the actual object's class decides which version runs.

## Question 4: Abstraction

Run:

```
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```
SMS to 0241234567: Lecture moved to 2pm (cost GHS 0.05)
SMS to 0209876543: Reminder: DCIT 201 assignment ... (cost GHS 0.10)
Email to ama@st.ug.edu.gh: Your results are now available (cost GHS 0.00)
Push to tok_abc123456: Library closes at 10pm today (cost GHS 0.00)
FAILED: invalid SMS recipient: 12345
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-11 09:00
SMS to 0209876543 scheduled for 2027-01-11 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-11 09:00
```

### In your README

Writing `Notification n = new Notification("a", "b");` in `main` gives:

```
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```

`Notification` has abstract methods with no body, so an object of it would be incomplete.

`Notification` is an abstract class because all channels share state (recipient and message) and code (`send()`). `Schedulable` is an interface because it is only a capability that some channels have (SMS and email, not push), and it needs no shared state.

## AI use statement

I used an AI tool (Claude, by Anthropic). It wrote the Java code and test programs, ran them, and drafted this README including the written answers.
