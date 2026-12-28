# DCIT 201 Assignment 1: Java OOP

**Name:** Ebenezer Baidoo  
**Student ID:** 22479891  
**Public repository:** https://github.com/Bebenezer149/named-dcit201-assignment1-java-22479891

Each question is in its own folder and can be compiled from inside that folder. Use JDK 16 or newer for Question 3 because it uses pattern matching with `instanceof`.

## How to run

From the repository root, open a terminal in each folder and run the listed commands.

| Folder | Commands |
| --- | --- |
| `q1-encapsulation` | `javac *.java` then `java WalletTest` |
| `q2-inheritance` | `javac *.java` then `java VehicleTest` |
| `q3-polymorphism` | `javac *.java` then `java PayrollTest` |
| `q4-abstraction` | `javac *.java` then `java NotificationTest` |

## Question 1: Encapsulation

### Output

```text
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer: true
More than balance: false
Breaks daily limit: false
Change PIN: true
Invalid phone caught: Phone number must be 10 digits and start with 0.
Ama Mensah (024****567): GHS 5500.00
Kojo Asare (020****543): GHS 500.00
```

### Why there is no `setBalance()` or `getPin()`

There is no `setBalance()` because money should only change through a deposit, withdrawal, or transfer that checks the rules. There is no `getPin()` because showing the PIN would expose a secret. If `balance` were public, any other code could change it directly, including setting it to a negative amount or adding money without a real deposit.

## Question 2: Inheritance

### Class hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina to Circle
20 km fare: GHS 21.00
Reg: GR-5678-24 | Capacity: 4 | A/C: Yes
20 km fare: GHS 48.00
Reg: AS-1111-25 | Capacity: 40 | Company: STC
20 km fare: GHS 50.00
Reg: AS-2222-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
20 km fare: GHS 90.00
```

### Trying to override `getRegistrationNumber()` in Taxi

Adding a method with the same signature to `Taxi` gives a compiler error similar to:

```text
getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final
```

`Vehicle` marks the method `final`, so subclasses are not allowed to replace it. This keeps the registration number accessor consistent.

## Question 3: Polymorphism

### Output

```text
ST001 | Esi Owusu | Salaried | GHS 5000.00
ST002 | Yaw Boateng | Hourly | GHS 4375.00
ST003 | Akua Mensah | Commission | GHS 2500.00
ST004 | Kofi Addo | Intern | GHS 1200.00
Total payroll: GHS 13075.00
Default bonus: GHS 500.00
15% bonus: GHS 750.00
Esi Owusu is on a fixed salary.
Yaw Boateng worked 170.0 hours.
Akua Mensah sold GHS 10000.0.
Kofi Addo is on a fixed stipend.
```

The two `calculateBonus` methods show compile-time polymorphism: Java picks the method by its parameter list. The overridden `calculatePay()` and `getRole()` methods show run-time polymorphism: the object decides which implementation runs. Even though the array is declared as `Employee[]`, each entry still refers to its actual subclass object. Calls such as `toString()` then call `getRole()` and `calculatePay()` on that actual object, so each employee prints the right role and pay.

## Question 4: Abstraction

### Output

```text
SMS to 0241234567: This is a normal SMS notice. | Cost: GHS 0.05
SMS to 0201234567: This message is deliberately l... | Cost: GHS 0.10
Email to student@example.com: Your lecture starts at 9 am. | Cost: GHS 0.00
Failed: invalid recipient for Email
Push to tok_12345678: A new notice is available. | Cost: GHS 0.00
Total cost: GHS 0.15
SMS scheduled for 2026-12-29 09:00 to 0241234567
SMS scheduled for 2026-12-29 09:00 to 0201234567
Email scheduled for 2026-12-29 09:00 to student@example.com
```

### Trying `new Notification(...)`

Trying to create a `Notification` object directly gives a compiler error similar to:

```text
Notification is abstract; cannot be instantiated
```

`Notification` is an abstract class because every notification shares recipient and message data and a `send()` method, but each channel must provide its own channel name, recipient check, and cost. `Schedulable` is an interface because it describes an extra ability that SMS and email provide. Push notifications do not have to implement it.

## AI use

I used ChatGPT to generate the initial Java code and README explanations for this assignment. I will review the code and make sure I understand it before submitting.
