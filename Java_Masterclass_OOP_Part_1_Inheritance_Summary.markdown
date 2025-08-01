# Java Masterclass: OOP Part 1 Inheritance - Összefoglaló és Interaktív Oktatóanyag

Ez az összefoglaló a "Java Masterclass" kurzus **OOP Part 1 Inheritance** szekciójának 25 diája alapján készült, hogy segítsen gyorsan átlátni a tartalmat, eldönteni, mit érdemes átugranod, és felkészülni a Java programozási nyelv objektumorientált programozási (OOP) alapjainak munkában való alkalmazására. Az anyag magyar nyelven, részletesen, de a lényeget kiemelve készült, interaktív példákkal és feladatokkal, gyors olvasók számára optimalizálva. A szekció az osztályokat, objektumokat, konstruktorokat, öröklődést, kapszulázást, polimorfizmust, valamint a String és StringBuilder osztályokat fedi le. A tartalom az általad megadott sorrendet követi, és figyelembe veszi az eddigi tudásodat (First Steps, IntelliJ Basics, Expressions, Statements & More, Control Flow).

## 1. Bevezetés az Objektumorientált Programozásba

### Összefoglaló
Az objektumorientált programozás (OOP) alapjait mutatja be:
- **Főbb fogalmak**: Osztályok, objektumok, konstruktorok.
- **OOP alapelvek**: Öröklődés (inheritance), kapszulázás (encapsulation), polimorfizmus (polymorphism), kompozíció (composition).
- A szekció az öröklődésre fókuszál, a többi alapelv a következő szekcióban kerül részletezésre.

### Interaktív Feladat
**Feladat**: Gondolj egy valós tárgyra (pl. autó), és azonosítsd annak állapotát (state) és viselkedését (behavior).

**Megoldás**:
- **Tárgy**: Autó
- **Állapot**: Szín, sebesség, üzemanyagszint.
- **Viselkedés**: Gyorsítás, fékezés, dudálás.

**Átugrandó?** Ha érted az OOP alapelveit, átugorhatod.

## 2. Osztályok és Objektumok Bevezetése

### Összefoglaló
- **OOP lényege**: Valós tárgyak modellezése szoftverobjektumokkal, amelyek adatokat (mezők) és kódot (metódusok) tartalmaznak.
- **Osztály**: Sablon objektumok létrehozására (blueprint).
- **Objektum**: Osztály példánya, egyedi adatokkal.
- **Állapot (state)**: Az objektum jellemzői (pl. számítógép RAM-ja, egy hangya kora).
- **Viselkedés (behavior)**: Az objektum által végrehajtható műveletek (pl. számítógép bekapcsolása, hangya étkezése).
- **Csomagok**: Osztályok logikai csoportosítása (`package` kulcsszó).
- **Hozzáférési módosítók**:
  - Osztályszint: `public` vagy nincs (csomag-hozzáférés).
  - Tagok szintje: `public`, `protected`, csomag-hozzáférés, `private`.
- **Kapszulázás**: Adatok és metódusok egy objektumban való összekapcsolása, illetve az adatok elrejtése.

**Példa**:
```java
package com.example;
public class Computer {
    private int ram; // Állapot
    public void bootUp() { // Viselkedés
        System.out.println("Computer booting up with " + ram + "GB RAM");
    }
}
```

### Interaktív Feladat
**Feladat**: Hozz létre egy `Car` osztályt egy `color` mezővel és egy `honk` metódussal.

**Megoldás**:
```java
public class Car {
    private String color;
    public void honk() {
        System.out.println("Beep! Color: " + color);
    }
}
```

**Átugrandó?** Ha érted az osztályok és objektumok alapjait, átugorhatod.

## 3. Osztályok és Getter Metódusok

### Összefoglaló
- **Null**: Egy változó típusú, de nem hivatkozik objektumra. Primitív típusok nem lehetnek `null`.
- **Alapértelmezett értékek**: Java automatikusan inicializálja a mezőket (pl. `int`: 0, `boolean`: false).
- **Getterek**: `private` mezők értékének lekérése, kapszulázás része.

**Példa**:
```java
public class Student {
    private String name;
    public String getName() {
        return name;
    }
}
```

### Interaktív Feladat
**Feladat**: Hozz létre egy `Book` osztályt egy `private String title` mezővel és egy getterrel.

**Megoldás**:
```java
public class Book {
    private String title;
    public String getTitle() {
        return title;
    }
}
```

**Átugrandó?** Ha érted a gettereket és a `null` fogalmát, átugorhatod.

## 4. Osztályok, Setterek és Objektumok Létrehozása

### Összefoglaló
- **this kulcsszó**: Az aktuális objektumra hivatkozik, hasznos konstruktorokban és setterekben, ha a paraméter neve megegyezik a mező nevével.
- **Setterek**: `private` mezők értékének beállítása, kapszulázás része.

**Példa**:
```java
public class Student {
    private String name;
    public void setName(String name) {
        this.name = name; // this megkülönbözteti a mezőt a paramétertől
    }
}
```

### Interaktív Feladat
**Feladat**: Adj egy `setTitle` metódust a `Book` osztályhoz.

**Megoldás**:
```java
public class Book {
    private String title;
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
}
```

**Átugrandó?** Ha érted a `this` kulcsszót és a settereket, átugorhatod.

## 5. Osztályok Kihívás Gyakorlat

### Összefoglaló
- **Feladat**: Hozz létre egy `BankAccount` osztályt:
  - Mezők: `accountNumber`, `balance`, `customerName`, `email`, `phoneNumber` (`private`).
  - Getter és setter minden mezőhöz.
  - Két metódus: `deposit` (befizetés), `withdraw` (kivétel, nem mehet negatívba).
  - Teszteld egy `Main` osztályban.

**Példa**:
```java
public class BankAccount {
    private String accountNumber;
    private double balance;
    private String customerName;
    private String email;
    private String phoneNumber;
    
    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }
    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) balance -= amount;
    }
}
```

### Interaktív Feladat
**Feladat**: Írd meg a `BankAccount` osztályt, és teszteld 1000 befizetéssel, majd 500 kivétellel.

**Megoldás**:
```java
public class BankAccount {
    private String accountNumber;
    private double balance;
    private String customerName;
    private String email;
    private String phoneNumber;

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount + ", New balance: " + balance);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + ", New balance: " + balance);
        } else {
            System.out.println("Invalid withdrawal amount or insufficient funds");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.setCustomerName("John Doe");
        account.deposit(1000);
        account.withdraw(500);
        account.withdraw(600); // Nem sikerül
    }
}
```

**Átugrandó?** Ha érted a kapszulázást és a metódusok validációját, átugorhatod.

## 6. Konstruktorok 1. Rész

### Összefoglaló
- **Konstruktor**: Objektum létrehozására szolgál, az osztály nevével megegyezik, nincs visszatérési típusa.
- **Alapértelmezett konstruktor**: Ha nincs konstruktor deklarálva, Java biztosít egy paraméter nélküli konstruktor (no-args).
- **Konstruktor túlterhelés**: Több konstruktor különböző paraméterekkel.

**Példa**:
```java
public class Dog {
    private String name;
    public Dog(String name) {
        this.name = name;
    }
}
```

### Interaktív Feladat
**Feladat**: Hozz létre egy `Person` osztályt egy `name` mezővel és egy konstruktorral.

**Megoldás**:
```java
public class Person {
    private String name;
    public Person(String name) {
        this.name = name;
    }
}
```

**Átugrandó?** Ha érted a konstruktorokat, átugorhatod.

## 7. Konstruktorok 2. Rész

### Összefoglaló
- **Konstruktor láncolás**: Egy konstruktor másik konstruktor hívása `this()`-sel.
- **this()**: Az osztály másik konstruktorát hívja, az első utasítás kell legyen.
- **Szabályok**: Csak konstruktorban használható, csökkenti a kódduplikációt.

**Példa**:
```java
public class Dog {
    private String name;
    private int age;
    public Dog() {
        this("Unknown", 0); // Hívja a másik konstruktort
    }
    public Dog(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
```

### Interaktív Feladat
**Feladat**: Adj egy no-args konstruktort a `Person` osztályhoz, amely a másik konstruktort hívja.

**Megoldás**:
```java
public class Person {
    private String name;
    public Person() {
        this("Unknown");
    }
    public Person(String name) {
        this.name = name;
    }
}
```

**Átugrandó?** Ha érted a konstruktor láncolást, átugorhatod.

## 8. Konstruktor Kihívás Gyakorlat

### Összefoglaló
- **Feladat**: Hozz létre egy `Customer` osztályt:
  - Mezők: `name`, `creditLimit`, `emailAddress` (`private`).
  - Csak getterek, nem kell setter.
  - Három konstruktor:
    1. Mindhárom mezőt inicializál.
    2. No-args, másik konstruktort hív literál értékekkel.
    3. `name` és `emailAddress`, másik konstruktort hív.

**Példa**:
```java
public class Customer {
    private String name;
    private double creditLimit;
    private String emailAddress;

    public Customer(String name, double creditLimit, String emailAddress) {
        this.name = name;
        this.creditLimit = creditLimit;
        this.emailAddress = emailAddress;
    }
}
```

### Interaktív Feladat
**Feladat**: Írd meg a `Customer` osztályt a három konstruktorral.

**Megoldás**:
```java
public class Customer {
    private String name;
    private double creditLimit;
    private String emailAddress;

    public Customer(String name, double creditLimit, String emailAddress) {
        this.name = name;
        this.creditLimit = creditLimit;
        this.emailAddress = emailAddress;
    }

    public Customer() {
        this("Default Name", 1000.0, "default@email.com");
    }

    public Customer(String name, String emailAddress) {
        this(name, 500.0, emailAddress);
    }

    public String getName() { return name; }
    public double getCreditLimit() { return creditLimit; }
    public String getEmailAddress() { return emailAddress; }
}
```

**Átugrandó?** Ha érted a konstruktor láncolást és a gettereket, átugorhatod.

## 9. Hivatkozás vs. Objektum vs. Példány vs. Osztály

### Összefoglaló
- **Osztály**: Sablon (blueprint) objektumokhoz.
- **Objektum/Példány**: Osztályból létrehozott konkrét entitás, `new` operátorral.
- **Hivatkozás**: Memóriacím, amely egy objektumra mutat.
- **Analógia**: Osztály = tervrajz, objektum = ház, hivatkozás = cím a papíron.
- Több hivatkozás mutathat ugyanarra az objektumra, de az objektum csak egy létezik.

**Példa**:
```java
House blueHouse = new House("blue");
House anotherHouse = blueHouse; // Ugyanaz az objektum
anotherHouse.setColor("yellow");
System.out.println(blueHouse.getColor()); // Kimenet: yellow
```

### Interaktív Feladat
**Feladat**: Hozz létre két hivatkozást ugyanarra a `Car` objektumra, és módosítsd az egyiket.

**Megoldás**:
```java
public class Car {
    private String color;
    public Car(String color) { this.color = color; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
}
public class Main {
    public static void main(String[] args) {
        Car car1 = new Car("red");
        Car car2 = car1;
        car2.setColor("blue");
        System.out.println(car1.getColor()); // Kimenet: blue
    }
}
```

**Átugrandó?** Ha érted a hivatkozások és objektumok különbségét, átugorhatod.

## 10. Statikus vs. Példány Változók

### Összefoglaló
- **Statikus változók**: `static` kulcsszó, osztályszintű, minden példány megosztja.
- **Példány változók**: Példányszintű, minden objektumnak saját másolata van.
- **Használat**: Statikus változók pl. számlálókhoz, egyedi ID-khoz, állandókhoz (pl. `Math.PI`).

**Példa**:
```java
public class Counter {
    public static int count = 0;
    public Counter() { count++; }
}
```

### Interaktív Feladat
**Feladat**: Hozz létre egy `Student` osztályt egy statikus `studentCount` változóval, amely számlálja a példányokat.

**Megoldás**:
```java
public class Student {
    public static int studentCount = 0;
    public Student() { studentCount++; }
}
public class Main {
    public static void main(String[] args) {
        new Student();
        new Student();
        System.out.println(Student.studentCount); // Kimenet: 2
    }
}
```

**Átugrandó?** Ha érted a statikus és példány változókat, átugorhatod.

## 11. Statikus vs. Példány Metódusok

### Összefoglaló
- **Statikus metódusok**: `static` kulcsszó, osztályszintű, nem férnek hozzá példányváltozókhoz közvetlenül, pl. `main`.
- **Példány metódusok**: Példányhoz kötöttek, férnek hozzá példány- és statikus tagokhoz.
- **Használat**: Statikus metódusok általános segédfunkciókhoz (pl. `Math.sqrt`).

**Példa**:
```java
public class Calculator {
    public static void printSum(int a, int b) {
        System.out.println(a + b);
    }
}
```

### Interaktív Feladat
**Feladat**: Írj egy statikus `multiply` metódust két szám szorzására.

**Megoldás**:
```java
public class Calculator {
    public static int multiply(int a, int b) {
        return a * b;
    }
}
public class Main {
    public static void main(String[] args) {
        System.out.println(Calculator.multiply(5, 3)); // Kimenet: 15
    }
}
```

**Átugrandó?** Ha érted a statikus és példány metódusokat, átugorhatod.

## 12. A POJO (Plain Old Java Object)

### Összefoglaló
- **POJO**: Egyszerű osztály, főként adatokat tárol (mezők, getterek, setterek).
- **Használat**: Adatbázisok, fájlok, adatátvitel (DTO, JavaBean, Entity).
- **Generálás**: IntelliJ támogatja a getterek, setterek automatikus generálását.

**Példa**:
```java
public class Student {
    private int id;
    private String name;
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
```

### Interaktív Feladat
**Feladat**: Hozz létre egy `Product` POJO-t `id` és `name` mezőkkel.

**Megoldás**:
```java
public class Product {
    private int id;
    private String name;
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
```

**Átugrandó?** Ha érted a POJO-kat, átugorhatod.

## 13. Java Implicit POJO Típusa: A Record

### Összefoglaló
- **Record**: JDK 14+ (hivatalosan JDK 16), immutable adat tárolására, kevesebb boilerplate kód.
- **Tulajdonságok**: Automatikusan generál `private final` mezőket, gettereket, `toString`-et.
- **Használat**: Adatbázis rekordok, adatátvitel, ha nem kell módosítani az adatokat.

**Példa**:
```java
public record Person(String name, int age) {}
```

### Interaktív Feladat
**Feladat**: Hozz létre egy `Book` recordot `title` és `author` mezőkkel.

**Megoldás**:
```java
public record Book(String title, String author) {}
public class Main {
    public static void main(String[] args) {
        Book book = new Book("Java", "Tim");
        System.out.println(book); // Kimenet: Book[title=Java, author=Tim]
    }
}
```

**Átugrandó?** Ha érted a recordokat és az immutabilitást, átugorhatod.

## 14. Öröklődés 1. Rész

### Összefoglaló
- **Öröklődés**: Kód újrafelhasználás, szülő-gyermek hierarchia (`extends` kulcsszó).
- **Szülő osztály**: Általános (pl. `Animal`).
- **Gyermek osztály**: Specializált (pl. `Dog`).
- **super()**: Szülő osztály konstruktorának hívása, első utasítás kell legyen.
- **Szabályok**: Egy osztály csak egy közvetlen szülőt örökölhet.

**Példa**:
```java
public class Animal {
    protected String type;
    public Animal(String type) { this.type = type; }
}
public class Dog extends Animal {
    public Dog(String type) {
        super(type);
    }
}
```

### Interaktív Feladat
**Feladat**: Hozz létre egy `Vehicle` és egy `Car` osztályt, ahol `Car` örököl `Vehicle`-től.

**Megoldás**:
```java
public class Vehicle {
    protected String brand;
    public Vehicle(String brand) { this.brand = brand; }
}
public class Car extends Vehicle {
    public Car(String brand) {
        super(brand);
    }
}
```

**Átugrandó?** Ha érted az öröklődést és a `super`-t, átugorhatod.

## 15. Öröklődés 2. Rész

### Összefoglaló
- **Kód újrafelhasználás**: A gyermek osztály használhatja a szülő metódusait.
- **Metódus felülírás (overriding)**: Gyermek osztály újradefiniálja a szülő metódusát azonos aláírással.
- **Felülírás típusai**:
  - Teljesen új viselkedés.
  - Szülő metódus hívása (`super.methodName()`).
  - Szülő metódus kiterjesztése.

**Példa**:
```java
public class Animal {
    public void makeNoise() { System.out.println("Generic noise"); }
}
public class Dog extends Animal {
    @Override
    public void makeNoise() { System.out.println("Woof"); }
}
```

### Interaktív Feladat
**Feladat**: Írj egy `Vehicle` osztályt egy `move` metódussal, és egy `Car` osztályt, amely felülírja.

**Megoldás**:
```java
public class Vehicle {
    public void move() { System.out.println("Vehicle moving"); }
}
public class Car extends Vehicle {
    @Override
    public void move() { System.out.println("Car driving"); }
}
```

**Átugrandó?** Ha érted a metódus felülírást, átugorhatod.

## 16. Öröklődés 3. Rész

### Összefoglaló
- **Polimorfizmus**: "Sok forma", lehetővé teszi a kód egyszerűsítését és kiterjeszthetőségét.
- **Példa**: `Animal` típusú hivatkozás mutathat `Dog` vagy `Fish` objektumra, különböző viselkedéssel.

**Példa**:
```java
Animal animal = new Dog();
animal.makeNoise(); // Kimenet: Woof
```

### Interaktív Feladat
**Feladat**: Hozd létre a fenti polimorfikus példát `Vehicle` és `Car` osztályokkal.

**Megoldás**:
```java
public class Vehicle {
    public void move() { System.out.println("Vehicle moving"); }
}
public class Car extends Vehicle {
    @Override
    public void move() { System.out.println("Car driving"); }
}
public class Main {
    public static void main(String[] args) {
        Vehicle vehicle = new Car();
        vehicle.move(); // Kimenet: Car driving
    }
}
```

**Átugrandó?** Ha érted a polimorfizmust, átugorhatod.

## 17. Mi az a java.lang.Object?

### Összefoglaló
- **java.lang.Object**: Minden Java osztály alapértelmezett szülője, implicit módon öröklődik.
- **Fontos metódusok**: `toString()`, `equals()`, stb., amelyeket felülírhatsz.
- **Példa**: `String` osztály felülírja az `Object` `toString()` és `equals()` metódusait.

**Példa**:
```java
public class Student {
    @Override
    public String toString() {
        return "Student object";
    }
}
```

### Interaktív Feladat
**Feladat**: Írj egy `Person` osztályt, amely felülírja a `toString()` metódust.

**Megoldás**:
```java
public class Person {
    private String name;
    public Person(String name) { this.name = name; }
    @Override
    public String toString() { return "Person: " + name; }
}
```

**Átugrandó?** Ha érted az `Object` osztályt, átugorhatod.

## 18. Öröklődés Kihívás 1. Rész

### Összefoglaló
- **Feladat**: Hozz létre `Worker`, `Employee`, és `SalariedEmployee` vagy `HourlyEmployee` osztályokat:
  - `Worker`: `name`, `birthDate`, `endDate`, `getAge`, `collectPay`, `toString`.
  - `Employee`: `employeeId`, `hireDate`, örökli `Worker`-t.
  - `SalariedEmployee`: `annualSalary`, `isRetired`, `retire`, felülírja `collectPay`.
  - `HourlyEmployee`: `hourlyRate`, `getDoublePay`, felülírja `collectPay`.
  - Teszteld a `Main`-ben.

**Példa**:
```java
public class Worker {
    protected String name;
    public Worker(String name) { this.name = name; }
    public double collectPay() { return 0.0; }
}
public class SalariedEmployee extends Worker {
    private double annualSalary;
    public SalariedEmployee(String name, double annualSalary) {
        super(name);
        this.annualSalary = annualSalary;
    }
    @Override
    public double collectPay() { return annualSalary / 12; }
}
```

### Interaktív Feladat
**Feladat**: Írd meg a `Worker` és `SalariedEmployee` osztályokat, teszteld.

**Megoldás**:
```java
public class Worker {
    protected String name;
    protected String birthDate;
    protected String endDate;
    public Worker(String name, String birthDate) {
        this.name = name;
        this.birthDate = birthDate;
    }
    public double collectPay() { return 0.0; }
    public int getAge() { return 2025 - Integer.parseInt(birthDate.substring(0, 4)); }
    @Override
    public String toString() { return "Worker: " + name; }
}
public class SalariedEmployee extends Worker {
    private double annualSalary;
    private boolean isRetired;
    public SalariedEmployee(String name, String birthDate, double annualSalary) {
        super(name, birthDate);
        this.annualSalary = annualSalary;
    }
    public void retire() { isRetired = true; }
    @Override
    public double collectPay() { return isRetired ? 0 : annualSalary / 12; }
}
public class Main {
    public static void main(String[] args) {
        SalariedEmployee joe = new SalariedEmployee("Joe", "1990-01-01", 60000);
        System.out.println(joe.collectPay()); // Kimenet: 5000.0
        joe.retire();
        System.out.println(joe.collectPay()); // Kimenet: 0.0
    }
}
```

**Átugrandó?** Ha érted az öröklődést és a metódus felülírást, átugorhatod.

## 19. Öröklődés Kihívás 2. Rész

### Összefoglaló
- **Feladat kiegészítése**: Implementáld a `HourlyEmployee` osztályt:
  - Mezők: `hourlyRate`.
  - Metódusok: `getDoublePay` (kétszeres fizetés), felülírja `collectPay`.
  - Teszteld a `Main`-ben.

**Példa**:
```java
public class HourlyEmployee extends Worker {
    private double hourlyRate;
    public HourlyEmployee(String name, double hourlyRate) {
        super(name, "1990-01-01");
        this.hourlyRate = hourlyRate;
    }
    @Override
    public double collectPay() { return hourlyRate * 160; } // 160 óra/hónap
    public double getDoublePay() { return hourlyRate * 2 * 160; }
}
```

### Interaktív Feladat
**Feladat**: Írd meg a `HourlyEmployee` osztályt, és teszteld.

**Megoldás**:
```java
public class HourlyEmployee extends Worker {
    private double hourlyRate;
    public HourlyEmployee(String name, String birthDate, double hourlyRate) {
        super(name, birthDate);
        this.hourlyRate = hourlyRate;
    }
    @Override
    public double collectPay() { return hourlyRate * 160; }
    public double getDoublePay() { return hourlyRate * 2 * 160; }
}
public class Main {
    public static void main(String[] args) {
        HourlyEmployee mary = new HourlyEmployee("Mary", "1995-01-01", 20);
        System.out.println(mary.collectPay()); // Kimenet: 3200.0
        System.out.println(mary.getDoublePay()); // Kimenet: 6400.0
    }
}
```

**Átugrandó?** Ha érted az öröklődést és a polimorfizmust, átugorhatod.

## 20. this vs super

### Összefoglaló
- **this**: Aktuális osztály tagjaira (mezők, metódusok) hivatkozik.
- **super**: Szülő osztály tagjaira hivatkozik.
- **this()**: Aktuális osztály másik konstruktorát hívja.
- **super()**: Szülő osztály konstruktorát hívja, első utasítás kell legyen.
- **Szabályok**: `this()` és `super()` nem használható ugyanabban a konstruktorban.

**Példa**:
```java
public class Shape {
    protected int x;
    public Shape(int x) { this.x = x; }
}
public class Rectangle extends Shape {
    private int width;
    public Rectangle(int x, int width) {
        super(x);
        this.width = width;
    }
}
```

### Interaktív Feladat
**Feladat**: Hozz létre egy `Vehicle` és `Car` osztályt `this` és `super` használatával.

**Megoldás**:
```java
public class Vehicle {
    protected String brand;
    public Vehicle(String brand) { this.brand = brand; }
}
public class Car extends Vehicle {
    private String model;
    public Car(String brand, String model) {
        super(brand);
        this.model = model;
    }
}
```

**Átugrandó?** Ha érted a `this` és `super` kulcsszavakat, átugorhatod.

## 21. Metódus Túlterhelés vs. Felülírás Összegzése

### Összefoglaló
- **Túlterhelés (Overloading)**:
  - Ugyanaz a metódusnév, különböző paraméterek.
  - Lehet azonos vagy különböző visszatérési típus.
  - Fordítási időben eldől (compile-time polymorphism).
- **Felülírás (Overriding)**:
  - Gyermek osztály újradefiniálja a szülő metódusát azonos aláírással.
  - `@Override` annotáció ajánlott.
  - Futási időben eldől (runtime polymorphism).
  - Nem lehet szigorúbb hozzáférési módosító.

**Példa**:
```java
public class Animal {
    public void move() { System.out.println("Moving"); }
}
public class Dog extends Animal {
    @Override
    public void move() { System.out.println("Running"); }
    public void move(int speed) { System.out.println("Running at " + speed); } // Túlterhelés
}
```

### Interaktív Feladat
**Feladat**: Írj egy osztályt túlterhelt és felülírt metódusokkal.

**Megoldás**:
```java
public class Vehicle {
    public void start() { System.out.println("Vehicle starting"); }
}
public class Car extends Vehicle {
    @Override
    public void start() { System.out.println("Car starting"); }
    public void start(String fuel) { System.out.println("Car starting with " + fuel); }
}
```

**Átugrandó?** Ha érted a túlterhelést és felülírást, átugorhatod.

## 22. Szövegblokk és Egyéb Formázási Lehetőségek

### Összefoglaló
- **Szövegblokk**: Több soros String literálok (JDK 15+).
- **Escape szekvenciák**: Pl. `\n` (új sor), `\t` (tabulátor).
- **Formázási specifikátorok**: Pl. `%d` egész számhoz.

**Példa**:
```java
String textBlock = """
    Hello
    World
    """;
System.out.println(textBlock);
```

### Interaktív Feladat
**Feladat**: Írj egy szövegblokkot egy üdvözlő üzenettel.

**Megoldás**:
```java
String greeting = """
    Üdvözöllek,
    Java világ!
    """;
System.out.println(greeting);
```

**Átugrandó?** Ha érted a szövegblokkokat, átugorhatod.

## 23. Újabb Nézet a String Osztályra

### Összefoglaló
- **String**: Karakterlánc, indexelt (0-tól).
- **Metódusok**:
  - **Ellenőrzés**: `length()`, `charAt()`, `indexOf()`, `isEmpty()`, `isBlank()` (JDK 11+).
  - **Összehasonlítás**: `equals()`, `equalsIgnoreCase()`, `contains()`, `startsWith()`, `endsWith()`.
- **Immutable**: String objektumok nem módosíthatók.

**Példa**:
```java
String text = "Hello World";
System.out.println(text.charAt(0)); // Kimenet: H
System.out.println(text.contains("World")); // Kimenet: true
```

### Interaktív Feladat
**Feladat**: Ellenőrizd, hogy egy String tartalmaz-e egy szót.

**Megoldás**:
```java
String text = "Java is fun";
System.out.println(text.contains("Java")); // Kimenet: true
```

**Átugrandó?** Ha ismered a String metódusokat, átugorhatod.

## 24. String Manipulációs Metódusok

### Összefoglaló
- **Manipulációs metódusok**:
  - `indent` (JDK 15+), `strip`, `trim`, `toLowerCase`, `toUpperCase`: Formázás.
  - `concat`, `join`, `repeat`, `replace`, `substring`: Tartalom módosítása.
- **Immutable**: Új String objektumot adnak vissza.

**Példa**:
```java
String text = "Hello";
System.out.println(text.toUpperCase()); // Kimenet: HELLO
System.out.println(text.replace("Hello", "Hi")); // Kimenet: Hi
```

### Interaktív Feladat
**Feladat**: Cserélj ki egy szót egy Stringben.

**Megoldás**:
```java
String text = "I love Java";
System.out.println(text.replace("Java", "Python")); // Kimenet: I love Python
```

**Átugrandó?** Ha érted a String manipulációt, átugorhatod.

## 25. A StringBuilder Osztály

### Összefoglaló
- **StringBuilder**: Mutable alternatíva a Stringhez, hatékony szövegmanipulációhoz.
- **Létrehozás**: `new StringBuilder()`, `new StringBuilder("text")`, stb.
- **Metódusok**: `append`, `delete`, `insert`, `reverse`, `setLength`.
- **Előny**: Nem hoz létre új objektumot minden módosításnál.

**Példa**:
```java
StringBuilder sb = new StringBuilder("Hello");
sb.append(" World");
System.out.println(sb); // Kimenet: Hello World
```

### Interaktív Feladat
**Feladat**: Hozz létre egy StringBuildert, és fűzz hozzá szöveget.

**Megoldás**:
```java
StringBuilder sb = new StringBuilder("Java");
sb.append(" is fun");
System.out.println(sb); // Kimenet: Java is fun
```

**Átugrandó?** Ha érted a StringBuilder működését, átugorhatod.

## Munka Világában Való Alkalmazás
Ez a szekció kulcsfontosságú a valós projektekhez:
- **Osztályok és objektumok**: Adatmodellezés (pl. ügyféladatok).
- **Öröklődés**: Kód újrafelhasználás (pl. különböző típusú felhasználók).
- **Kapszulázás**: Adatbiztonság (pl. privát mezők API-kban).
- **StringBuilder**: Hatékony szövegfeldolgozás (pl. naplózás).

### Interaktív Gyakorlat a Munka Világához
**Feladat**: Írj egy `Product` osztályt, amely örököl egy `Item` osztálytól, és használ StringBuildert a leírás generálására.

**Megoldás**:
```java
public class Item {
    protected String name;
    public Item(String name) { this.name = name; }
}
public class Product extends Item {
    private double price;
    public Product(String name, double price) {
        super(name);
        this.price = price;
    }
    public String getDescription() {
        StringBuilder sb = new StringBuilder();
        sb.append("Product: ").append(name).append(", Price: ").append(price);
        return sb.toString();
    }
}
public class Main {
    public static void main(String[] args) {
        Product product = new Product("Laptop", 1000.0);
        System.out.println(product.getDescription()); // Kimenet: Product: Laptop, Price: 1000.0
    }
}
```

## Összegzés és Ajánlás
- **Átugorható részek**: Ha ismered az OOP alapokat, konstruktorokat, öröklődést, String és StringBuilder osztályokat, a szekció nagy részét átugorhatod. Érdemes átnézni:
  - A `record` típus használatát (JDK 16+).
  - A polimorfizmus gyakorlati alkalmazását.
  - A StringBuilder hatékonyságát nagy szövegekkel.
- **Haladóbb témákra való felkészülés**: A következő szekciók valószínűleg a kapszulázást, polimorfizmust, kompozíciót, valamint tömböket és kollekciókat fednek le.

**Tipp**: Gyakorolj az IntelliJ-ben komplexebb osztályhierarchiák létrehozásával, pl. egy egyszerű nyilvántartó rendszerrel.