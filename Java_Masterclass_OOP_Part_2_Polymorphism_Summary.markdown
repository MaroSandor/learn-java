# Java Masterclass: OOP Part 2 Polymorphism - Összefoglaló és Interaktív Oktatóanyag

Ez az összefoglaló a "Java Masterclass" kurzus **OOP Part 2 Polymorphism** szekciójának 16 diája alapján készült, hogy segítsen gyorsan átlátni a tartalmat, eldönteni, mit érdemes átugranod, és felkészülni a Java objektumorientált programozási (OOP) koncepcióinak – különösen a kompozíció, kapszulázás és polimorfizmus – munkában való alkalmazására. Az anyag magyar nyelven, részletesen, de a lényeget kiemelve készült, interaktív példákkal és feladatokkal, gyors olvasók számára optimalizálva. A szekció a kompozíciót, kapszulázást, polimorfizmust, típusellenőrzést, valamint a csomagok és import utasítások használatát fedi le. A tartalom az általad megadott sorrendet követi, és figyelembe veszi az eddigi tudásodat (First Steps, IntelliJ Basics, Expressions, Statements & More, Control Flow, OOP Part 1 Inheritance).

## 1. Bevezetés a Kompozícióba, Kapszulázásba és Polimorfizmusba

### Összefoglaló
- **Téma**: A szekció az OOP három fő komponensét tárgyalja: **kompozíció**, **kapszulázás**, **polimorfizmus**.
- **Cél**: Megérteni, hogyan alkalmazhatók ezek a koncepciók Java programokban a kód újrafelhasználása és fenntarthatósága érdekében.
- **Kapcsolat az előző szekcióval**: Az OOP Part 1 az osztályokat, objektumokat, konstruktorokat és öröklődést fedte le; ez a szekció a fennmaradó alapelvekre fókuszál.

### Interaktív Feladat
**Feladat**: Gondolj egy valós tárgyra (pl. számítógép), és azonosítsd, hogyan modelleznéd kompozícióval, kapszulázással és polimorfizmussal.

**Megoldás**:
- **Kompozíció**: A számítógép tartalmaz egy monitort, alaplapot és házat.
- **Kapszulázás**: A számítógép belső adatait (pl. RAM méret) privát mezőkben tároljuk, getterekkel és setterekkel.
- **Polimorfizmus**: Különböző típusú számítógépek (pl. laptop, asztali PC) különböző viselkedést mutathatnak azonos metódus hívásakor.

**Átugrandó?** Ha érted az OOP alapelveit, átugorhatod.

## 2. Kompozíció 1. Rész

### Összefoglaló
- **Kompozíció fogalma**: Osztályok kombinálása egy egységes objektum létrehozásához ("HAS A" kapcsolat).
- **Öröklődés vs. Kompozíció**:
  - **Öröklődés**: "IS A" kapcsolat (pl. `PersonalComputer` örököl `Product`-tól).
  - **Kompozíció**: Alkatrészekből épít fel egy egészet (pl. `PersonalComputer` tartalmaz `Monitor`, `Motherboard`, `ComputerCase` objektumokat).
- **Példa**: Egy `PersonalComputer` osztály tartalmazza a részeit, amelyek külön osztályok.

**Példa**:
```java
public class Product {
    protected String model;
    public Product(String model) { this.model = model; }
}
public class PersonalComputer extends Product {
    private Monitor monitor;
    private Motherboard motherboard;
    private ComputerCase computerCase;
    public PersonalComputer(String model, Monitor monitor, Motherboard motherboard, ComputerCase computerCase) {
        super(model);
        this.monitor = monitor;
        this.motherboard = motherboard;
        this.computerCase = computerCase;
    }
}
```

### Interaktív Feladat
**Feladat**: Hozz létre egy `Car` osztályt, amely kompozícióval tartalmaz egy `Engine` és egy `Wheel` osztályt.

**Megoldás**:
```java
public class Engine {
    private String type;
    public Engine(String type) { this.type = type; }
}
public class Wheel {
    private int size;
    public Wheel(int size) { this.size = size; }
}
public class Car {
    private Engine engine;
    private Wheel wheel;
    public Car(Engine engine, Wheel wheel) {
        this.engine = engine;
        this.wheel = wheel;
    }
}
```

**Átugrandó?** Ha érted a kompozíció és öröklődés közötti különbséget, átugorhatod.

## 3. Kompozíció 2. Rész

### Összefoglaló
- **Kompozíció előnyei**:
  - Rugalmasabb, mint az öröklődés: alkatrészek hozzáadása/eltávolítása egyszerűbb.
  - Funkcionális újrafelhasználás hierarchián kívül.
  - Kevésbé sérti a kapszulázást, mint az öröklődés.
- **Öröklődés hátrányai**:
  - Kevésbé rugalmas, a hierarchia módosítása hatással van az alosztályokra.
  - Az alosztályok öröklik a szülő összes tulajdonságát, még ha nem is releváns (pl. `DigitalProduct` nem igényel méreteket).
- **Példa**: A `Product` osztály méreteit egy külön `Dimensions` osztályba helyezve rugalmasabbá válik a modell.

**Példa**:
```java
public class Dimensions {
    private int width, height, depth;
    public Dimensions(int width, int height, int depth) {
        this.width = width;
        this.height = height;
        this.depth = depth;
    }
}
public class Product {
    private String model;
    public Product(String model) { this.model = model; }
}
public class Motherboard extends Product {
    private Dimensions dimensions;
    public Motherboard(String model, Dimensions dimensions) {
        super(model);
        this.dimensions = dimensions;
    }
}
```

### Interaktív Feladat
**Feladat**: Módosítsd a `Car` osztályt, hogy a méreteket egy `Dimensions` osztály tartalmazza.

**Megoldás**:
```java
public class Dimensions {
    private int width, height, depth;
    public Dimensions(int width, int height, int depth) {
        this.width = width;
        this.height = height;
        this.depth = depth;
    }
}
public class Car {
    private Engine engine;
    private Wheel wheel;
    private Dimensions dimensions;
    public Car(Engine engine, Wheel wheel, Dimensions dimensions) {
        this.engine = engine;
        this.wheel = wheel;
        this.dimensions = dimensions;
    }
}
```

**Átugrandó?** Ha érted a kompozíció rugalmasságát, átugorhatod.

## 4. Kompozíció Kihívás

### Összefoglaló
- **Feladat**: Készíts egy `SmartKitchen` osztályt, amely IoT eszközöket kezel (kompozícióval):
  - **Eszközök**: `CoffeeMaker`, `Refrigerator`, `DishWasher`.
  - **Mezők**: `hasWorkToDo` (boolean) minden eszközön.
  - **Metódusok**:
    - `addWater()`, `pourMilk()`, `loadDishwasher()`: Beállítja a `hasWorkToDo`-t.
    - `doKitchenWork()`: Végrehajtja az eszközök munkáját.
    - Alternatíva: `setKitchenState(boolean, boolean, boolean)`.
  - **Működés**: Az eszközök csak akkor végeznek munkát, ha `hasWorkToDo` igaz.

**Példa**:
```java
public class CoffeeMaker {
    private boolean hasWorkToDo;
    public void setHasWorkToDo(boolean hasWorkToDo) { this.hasWorkToDo = hasWorkToDo; }
    public void brewCoffee() {
        if (hasWorkToDo) System.out.println("Brewing coffee");
    }
}
public class SmartKitchen {
    private CoffeeMaker coffeeMaker;
    public SmartKitchen(CoffeeMaker coffeeMaker) {
        this.coffeeMaker = coffeeMaker;
    }
    public void addWater() { coffeeMaker.setHasWorkToDo(true); }
    public void doKitchenWork() { coffeeMaker.brewCoffee(); }
}
```

### Interaktív Feladat
**Feladat**: Írj egy `SmartKitchen` osztályt `Refrigerator` és `DishWasher` eszközökkel, és teszteld.

**Megoldás**:
```java
public class Refrigerator {
    private boolean hasWorkToDo;
    public void setHasWorkToDo(boolean hasWorkToDo) { this.hasWorkToDo = hasWorkToDo; }
    public void orderFood() {
        if (hasWorkToDo) System.out.println("Ordering food");
    }
}
public class DishWasher {
    private boolean hasWorkToDo;
    public void setHasWorkToDo(boolean hasWorkToDo) { this.hasWorkToDo = hasWorkToDo; }
    public void doDishes() {
        if (hasWorkToDo) System.out.println("Doing dishes");
    }
}
public class SmartKitchen {
    private Refrigerator refrigerator;
    private DishWasher dishWasher;
    public SmartKitchen(Refrigerator refrigerator, DishWasher dishWasher) {
        this.refrigerator = refrigerator;
        this.dishWasher = dishWasher;
    }
    public void pourMilk() { refrigerator.setHasWorkToDo(true); }
    public void loadDishwasher() { dishWasher.setHasWorkToDo(true); }
    public void doKitchenWork() {
        refrigerator.orderFood();
        dishWasher.doDishes();
    }
}
public class Main {
    public static void main(String[] args) {
        SmartKitchen kitchen = new SmartKitchen(new Refrigerator(), new DishWasher());
        kitchen.pourMilk();
        kitchen.loadDishwasher();
        kitchen.doKitchenWork();
    }
}
```

**Átugrandó?** Ha érted a kompozíciót és a kapszulázást, átugorhatod.

## 5. Kapszulázás 1. Rész

### Összefoglaló
- **Kapszulázás fogalma**: Adatok és metódusok elrejtése `private` módosítóval, hogy egyszerűbb és biztonságosabb legyen az osztály használata.
- **Miért fontos?**:
  - Egyszerűbb interfész: Csak a szükséges tagok publikusak.
  - Adatvédelem: Elkerülhető a közvetlen hozzáférés, validáció biztosítható.
  - Csökkentett csatolás: Az osztály belső változásai nem befolyásolják a hívó kódot.
- **Problémák kapszulázás nélkül**:
  - Közvetlen hozzáférés megkerüli az ellenőrzéseket.
  - Mezők átnevezése tönkreteszi a hívó kódot.
  - Inicializálás a hívó kód felelőssége.

**Példa**:
```java
public class Player {
    private String name;
    private int health;
    public Player(String name, int health) {
        this.name = name;
        this.health = health > 0 ? health : 100;
    }
    public void loseHealth(int damage) {
        this.health = Math.max(0, this.health - damage);
    }
}
```

### Interaktív Feladat
**Feladat**: Hozz létre egy `Game` osztályt `private` mezőkkel és egy publikus metódussal.

**Megoldás**:
```java
public class Game {
    private String title;
    private int score;
    public Game(String title, int score) {
        this.title = title;
        this.score = score;
    }
    public void increaseScore(int points) {
        this.score += points;
    }
}
```

**Átugrandó?** Ha érted a kapszulázás alapelveit, átugorhatod.

## 6. Kapszulázás Kihívás

### Összefoglaló
- **Feladat**: Készíts egy `Printer` osztályt:
  - **Mezők**: `tonerLevel` (0-100%), `pagesPrinted`, `duplex` (boolean).
  - **Konstruktor**: Inicializálja `tonerLevel` és `duplex`.
  - **Metódusok**:
    - `addToner(int tonerAmount)`: Hozzáad tonert, max 100%, -1 ha érvénytelen.
    - `printPages(int pages)`: Számolja a lapokat (duplex esetén fele), növeli `pagesPrinted`, duplex esetén üzenet.

**Példa**:
```java
public class Printer {
    private int tonerLevel;
    private int pagesPrinted;
    private boolean duplex;
    public Printer(int tonerLevel, boolean duplex) {
        this.tonerLevel = tonerLevel;
        this.duplex = duplex;
        this.pagesPrinted = 0;
    }
    public int addToner(int tonerAmount) {
        int newLevel = tonerLevel + tonerAmount;
        if (newLevel > 100 || newLevel < 0) return -1;
        tonerLevel = newLevel;
        return tonerLevel;
    }
}
```

### Interaktív Feladat
**Feladat**: Írd meg a `Printer` osztályt, és teszteld 50% toner hozzáadásával és 10 oldal nyomtatásával.

**Megoldás**:
```java
public class Printer {
    private int tonerLevel;
    private int pagesPrinted;
    private boolean duplex;
    public Printer(int tonerLevel, boolean duplex) {
        this.tonerLevel = tonerLevel > 0 && tonerLevel <= 100 ? tonerLevel : 100;
        this.duplex = duplex;
        this.pagesPrinted = 0;
    }
    public int addToner(int tonerAmount) {
        int newLevel = tonerLevel + tonerAmount;
        if (newLevel > 100 || newLevel < 0) return -1;
        tonerLevel = newLevel;
        return tonerLevel;
    }
    public int printPages(int pages) {
        int sheets = duplex ? (pages + 1) / 2 : pages;
        pagesPrinted += sheets;
        if (duplex) System.out.println("Printing in duplex mode");
        return sheets;
    }
    public int getPagesPrinted() { return pagesPrinted; }
}
public class Main {
    public static void main(String[] args) {
        Printer printer = new Printer(50, true);
        System.out.println("Toner level: " + printer.addToner(50));
        System.out.println("Sheets used: " + printer.printPages(10));
        System.out.println("Total pages printed: " + printer.getPagesPrinted());
    }
}
```

**Átugrandó?** Ha érted a kapszulázást és a validációt, átugorhatod.

## 7. Polimorfizmus 1. Rész

### Összefoglaló
- **Polimorfizmus fogalma**: "Sok forma", a futási időben különböző viselkedés azonos metódushívásra.
- **Hogyan működik?**: Öröklődésen keresztül, az alosztályok felülírják a szülő metódusait.
- **Példa**: `Movie` osztály `watchMovie()` metódussal, különböző alosztályok (`Adventure`, `Comedy`, `ScienceFiction`) különböző viselkedéssel.

**Példa**:
```java
public class Movie {
    protected String title;
    public Movie(String title) { this.title = title; }
    public void watchMovie() { System.out.println("Watching " + title); }
}
public class Adventure extends Movie {
    public Adventure(String title) { super(title); }
    @Override
    public void watchMovie() { System.out.println("Watching adventure: " + title); }
}
```

### Interaktív Feladat
**Feladat**: Hozz létre egy `Vehicle` osztályt egy `move()` metódussal, és egy `Bike` alosztályt, amely felülírja.

**Megoldás**:
```java
public class Vehicle {
    protected String name;
    public Vehicle(String name) { this.name = name; }
    public void move() { System.out.println(name + " is moving"); }
}
public class Bike extends Vehicle {
    public Bike(String name) { super(name); }
    @Override
    public void move() { System.out.println(name + " is pedaling"); }
}
```

**Átugrandó?** Ha érted a polimorfizmus alapjait, átugorhatod.

## 8. Polimorfizmus 2. Rész

### Összefoglaló
- **Polimorfizmus előnyei**:
  - Általános kód írása a szülő osztály alapján.
  - Kiterjeszthető: új alosztályok hozzáadása nem igényel módosítást a hívó kódban.
- **Példa**: Egy `Movie` típusú hivatkozás különböző alosztályokat kezelhet futási időben.

**Példa**:
```java
public class Main {
    public static void main(String[] args) {
        Movie movie = new Adventure("Indiana Jones");
        movie.watchMovie(); // Kimenet: Watching adventure: Indiana Jones
        movie = new Comedy("The Mask");
        movie.watchMovie(); // Kimenet: Watching comedy: The Mask
    }
}
```

### Interaktív Feladat
**Feladat**: Teszteld a `Vehicle` és `Bike` osztályokat polimorfikusan.

**Megoldás**:
```java
public class Main {
    public static void main(String[] args) {
        Vehicle vehicle = new Bike("Mountain Bike");
        vehicle.move(); // Kimenet: Mountain Bike is pedaling
    }
}
```

**Átugrandó?** Ha érted a polimorfizmus gyakorlati alkalmazását, átugorhatod.

## 9. Osztályok Típuskonverziója és Object/var Hivatkozások

### Összefoglaló
- **var kulcsszó**: Java 10+ helyi változó típusinferencia (Local Variable Type Inference, LVTI), csak lokális változókhoz, nem mezőkhöz vagy metódusparaméterekhez.
- **Fordítási vs. Futási típus**:
  - **Fordítási idő**: Deklarált típus (pl. `Movie`).
  - **Futási idő**: Valódi típus (pl. `Adventure`), polimorfizmus miatt eltérhet.
- **Típuskonverzió**: Alosztály példánya szülő típusú hivatkozásba helyezhető (pl. `Movie movie = new Adventure("...")`).

**Példa**:
```java
var movie = new Adventure("Indiana Jones"); // var infers Adventure
movie.watchMovie();
```

### Interaktív Feladat
**Feladat**: Használj `var`-t egy `Vehicle` típusú változóhoz, amely `Bike`-ot tárol.

**Megoldás**:
```java
public class Main {
    public static void main(String[] args) {
        var vehicle = new Bike("Road Bike");
        vehicle.move(); // Kimenet: Road Bike is pedaling
    }
}
```

**Átugrandó?** Ha érted a `var` és a típuskonverzió fogalmát, átugorhatod.

## 10. Futási Típus Ellenőrzése az instanceof Operátorral

### Összefoglaló
- **instanceof operátor**: Ellenőrzi, hogy egy objektum adott típusú-e futási időben.
- **Mintaillesztés (JDK 14+)**: Ha az `instanceof` igaz, a változó automatikusan a cél típusra konvertálódik.
- **Használat**: Polimorfikus kódokban a futási típus kezelése.

**Példa**:
```java
Movie movie = new Comedy("The Mask");
if (movie instanceof Comedy comedy) {
    System.out.println("This is a Comedy: " + comedy.getTitle());
}
```

### Interaktív Feladat
**Feladat**: Használj `instanceof` mintaillesztést egy `Vehicle` típusú változóval.

**Megoldás**:
```java
public class Main {
    public static void main(String[] args) {
        Vehicle vehicle = new Bike("Mountain Bike");
        if (vehicle instanceof Bike bike) {
            System.out.println("This is a Bike: " + bike.getName());
        }
    }
}
```

**Átugrandó?** Ha érted az `instanceof` és a mintaillesztést, átugorhatod.

## 11. Polimorfizmus Kihívás Gyakorlat 1. Rész

### Összefoglaló
- **Feladat**: Készíts egy `Car` osztályt és alosztályokat:
  - **Osztályok**: `Car` (alap), `GasPoweredCar`, `ElectricCar`, `HybridCar`.
  - **Mezők**: `description` (`Car`).
  - **Metódusok**: `startEngine()`, `drive()` (publikus), `runEngine()` (védett, `drive` hívja).
  - **Cél**: Az alosztályok különböző viselkedést implementálnak.

**Példa**:
```java
public class Car {
    protected String description;
    public Car(String description) { this.description = description; }
    public void startEngine() { System.out.println("Car engine starting"); }
    protected void runEngine() { System.out.println("Car engine running"); }
    public void drive() { runEngine(); }
}
public class ElectricCar extends Car {
    public ElectricCar(String description) { super(description); }
    @Override
    public void startEngine() { System.out.println(description + ": Electric engine starting"); }
    @Override
    protected void runEngine() { System.out.println(description + ": Electric engine running"); }
}
```

### Interaktív Feladat
**Feladat**: Írj egy `GasPoweredCar` osztályt, és teszteld.

**Megoldás**:
```java
public class GasPoweredCar extends Car {
    public GasPoweredCar(String description) { super(description); }
    @Override
    public void startEngine() { System.out.println(description + ": Gas engine starting"); }
    @Override
    protected void runEngine() { System.out.println(description + ": Gas engine running"); }
}
public class Main {
    public static void main(String[] args) {
        Car car = new GasPoweredCar("Ford");
        car.startEngine(); // Kimenet: Ford: Gas engine starting
        car.drive(); // Kimenet: Ford: Gas engine running
    }
}
```

**Átugrandó?** Ha érted a polimorfizmust és a metódus felülírást, átugorhatod.

## 12. Polimorfizmus Kihívás Gyakorlat 2. Rész

### Összefoglaló
- **Feladat kiegészítése**: Implementáld a `HybridCar` osztályt, és teszteld a `Main`-ben, hogy minden típus különböző viselkedést mutasson.

**Példa**:
```java
public class HybridCar extends Car {
    public HybridCar(String description) { super(description); }
    @Override
    public void startEngine() { System.out.println(description + ": Hybrid engine starting"); }
    @Override
    protected void runEngine() { System.out.println(description + ": Hybrid engine running"); }
}
```

### Interaktív Feladat
**Feladat**: Írj egy `Main` osztályt, amely három különböző autót tesztel.

**Megoldás**:
```java
public class Main {
    public static void main(String[] args) {
        Car gasCar = new GasPoweredCar("Ford");
        Car electricCar = new ElectricCar("Tesla");
        Car hybridCar = new HybridCar("Toyota");
        gasCar.drive(); // Kimenet: Ford: Gas engine running
        electricCar.drive(); // Kimenet: Tesla: Electric engine running
        hybridCar.drive(); // Kimenet: Toyota: Hybrid engine running
    }
}
```

**Átugrandó?** Ha érted a polimorfizmus gyakorlati alkalmazását, átugorhatod.

## 13. OOP Mester Kihívás Gyakorlat 1. Rész

### Összefoglaló
- **Feladat**: Készíts egy hamburger étterem alkalmazást (Bill's Burger):
  - **Osztályok**:
    - `Item`: `name`, `type`, `price`, `size`, `getBasePrice()`, `getAdjustedPrice()`, `printItem()`.
    - `Burger`: Örököl `Item`-től, max. 3 extra feltét (`Item` típusú).
    - `MealOrder`: Kompozícióval tartalmaz `Burger`, `Drink`, `Side`.
    - `Drink`, `Side`: Örököl `Item`-től, `Drink` ár függ a mérettől.
  - **Funkcionalitás**:
    - Alapértelmezett étel (no-args konstruktor).
    - Egyedi étel választott burgerrel, itallal, feltétekkel.
    - Itemizált lista nyomtatása és teljes ár.

**Példa**:
```java
public class Item {
    protected String name, type;
    protected double price;
    protected String size = "MEDIUM";
    public Item(String name, String type, double price) {
        this.name = name;
        this.type = type;
        this.price = price;
    }
    public double getBasePrice() { return price; }
    public double getAdjustedPrice() { return price; }
    public void printItem() { System.out.printf("%s %s: %.2f%n", name, size, getAdjustedPrice()); }
}
public class Burger extends Item {
    private Item[] toppings = new Item[3];
    private int toppingCount = 0;
    public Burger(String name, double price) { super(name, "BURGER", price); }
    public void addTopping(Item topping) {
        if (toppingCount < 3) toppings[toppingCount++] = topping;
    }
}
```

### Interaktív Feladat
**Feladat**: Írj egy `Drink` osztályt, amely az `Item`-ből örököl, és kezeli a méretet.

**Megoldás**:
```java
public class Drink extends Item {
    public Drink(String name, double price) { super(name, "DRINK", price); }
    @Override
    public double getAdjustedPrice() {
        return switch (size) {
            case "SMALL" -> price * 0.8;
            case "LARGE" -> price * 1.2;
            default -> price;
        };
    }
    public void setSize(String size) { this.size = size; }
}
```

**Átugrandó?** Ha érted a kompozíciót, öröklődést és polimorfizmust, átugorhatod.

## 14. OOP Mester Kihívás Gyakorlat 2. Rész

### Összefoglaló
- **Feladat kiegészítése**: Implementáld a `MealOrder` osztályt:
  - Kompozícióval tartalmaz `Burger`, `Drink`, `Side`.
  - Metódusok: feltétek hozzáadása, ital méretének változtatása, itemizált lista, teljes ár.

**Példa**:
```java
public class MealOrder {
    private Burger burger;
    private Item drink;
    private Item side;
    public MealOrder() {
        this(new Burger("Regular", 5.0), new Drink("Coke", 1.5), new Item("Fries", "SIDE", 2.0));
    }
    public MealOrder(Burger burger, Item drink, Item side) {
        this.burger = burger;
        this.drink = drink;
        this.side = side;
    }
    public void addTopping(Item topping) { burger.addTopping(topping); }
    public void setDrinkSize(String size) { drink.setSize(size); }
    public void printItemizedList() {
        burger.printItem();
        drink.printItem();
        side.printItem();
        System.out.printf("Total: %.2f%n", getTotalPrice());
    }
    public double getTotalPrice() {
        return burger.getAdjustedPrice() + drink.getAdjustedPrice() + side.getAdjustedPrice();
    }
}
```

### Interaktív Feladat
**Feladat**: Teszteld a `MealOrder` osztályt egy alapértelmezett étellel és egy feltéttel.

**Megoldás**:
```java
public class Main {
    public static void main(String[] args) {
        MealOrder order = new MealOrder();
        order.addTopping(new Item("Cheese", "TOPPING", 1.0));
        order.printItemizedList();
    }
}
```

**Átugrandó?** Ha érted a kompozíciót és a polimorfizmust, átugorhatod.

## 15. OOP Mester Kihívás Gyakorlat - Bónusz

### Összefoglaló
- **Feladat**: Implementálj egy `DeluxeBurger` osztályt:
  - Örököl `Burger`-től.
  - Fix ár, max. 5 feltét, a feltétek nem növelik az árat.

**Példa**:
```java
public class DeluxeBurger extends Burger {
    public DeluxeBurger(String name, double price) {
        super(name, price);
    }
    @Override
    public void addTopping(Item topping) {
        if (toppingCount < 5) toppings[toppingCount++] = topping;
    }
    @Override
    public double getAdjustedPrice() { return price; } // Fix ár
}
```

### Interaktív Feladat
**Feladat**: Teszteld a `DeluxeBurger`-t egy `MealOrder`-ben.

**Megoldás**:
```java
public class Main {
    public static void main(String[] args) {
        MealOrder deluxeOrder = new MealOrder(new DeluxeBurger("Deluxe", 10.0), new Drink("Sprite", 1.5), new Item("Chips", "SIDE", 2.0));
        deluxeOrder.addTopping(new Item("Cheese", "TOPPING", 1.0));
        deluxeOrder.addTopping(new Item("Bacon", "TOPPING", 1.5));
        deluxeOrder.printItemizedList();
    }
}
```

**Átugrandó?** Ha érted a polimorfizmust és a fix áras logikát, átugorhatod.

## 16. Java Osztályok Szervezése, Csomagok és Import Utasítások

### Összefoglaló
- **Csomagok**:
  - Névtér osztályok csoportosítására, hierarchikus (pl. `java.util`).
  - Konvenció: fordított domain név (pl. `com.abccompany`), kisbetűs.
  - `package` utasítás az első sorban, csak egy lehet.
- **Import utasítások**:
  - Szükséges `java.lang` kivételével (pl. `java.util.Scanner`).
  - Több import vagy wildcard (`*`) használható.
- **Teljes osztálynév (FQCN)**: Csomag + osztálynév (pl. `java.util.Scanner`).
- **Alapértelmezett csomag**: Hátrány, hogy nem importálható más csomagokból.

**Példa**:
```java
package com.example;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
    }
}
```

### Interaktív Feladat
**Feladat**: Hozz létre egy osztályt egy egyedi csomagban, és importálj egy `Scanner`-t.

**Megoldás**:
```java
package dev.example;
import java.util.Scanner;
public class InputHandler {
    public void readInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Input: " + scanner.nextLine());
    }
}
```

**Átugrandó?** Ha érted a csomagokat és importokat, átugorhatod.

## Munka Világában Való Alkalmazás
Ez a szekció kulcsfontosságú a valós projektekhez:
- **Kompozíció**: Moduláris rendszerek (pl. microservices komponensek).
- **Kapszulázás**: API-k biztonságos tervezése, adatvédelem.
- **Polimorfizmus**: Rugalmas kód, pl. különböző fizetési módok kezelése.
- **Csomagok**: Nagy projektek szervezése, kód újrafelhasználás.

### Interaktív Gyakorlat a Munka Világához
**Feladat**: Készíts egy `PaymentProcessor` osztályt, amely kompozícióval tartalmaz különböző fizetési módokat (`CreditCard`, `PayPal`), és polimorfikusan kezeli őket.

**Megoldás**:
```java
package com.payment;
public abstract class PaymentMethod {
    protected String name;
    public PaymentMethod(String name) { this.name = name; }
    public abstract void processPayment(double amount);
}
public class CreditCard extends PaymentMethod {
    public CreditCard(String name) { super(name); }
    @Override
    public void processPayment(double amount) { System.out.println(name + " paid " + amount + " via Credit Card"); }
}
public class PayPal extends PaymentMethod {
    public PayPal(String name) { super(name); }
    @Override
    public void processPayment(double amount) { System.out.println(name + " paid " + amount + " via PayPal"); }
}
public class PaymentProcessor {
    private PaymentMethod method;
    public PaymentProcessor(PaymentMethod method) { this.method = method; }
    public void process(double amount) { method.processPayment(amount); }
}
public class Main {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor(new CreditCard("Visa"));
        processor.process(100.0); // Kimenet: Visa paid 100.0 via Credit Card
        processor = new PaymentProcessor(new PayPal("User"));
        processor.process(50.0); // Kimenet: User paid 50.0 via PayPal
    }
}
```

## Összegzés és Ajánlás
- **Átugorható részek**: Ha ismered a kompozíciót, kapszulázást, polimorfizmust, `instanceof` operátort és a csomagokat, a szekció nagy részét átugorhatod. Érdemes átnézni:
  - A `var` típusinferenciát (JDK 10+).
  - A mintaillesztéses `instanceof` használatát (JDK 14+).
  - Az OOP mester kihívást a komplex alkalmazás tervezéséhez.
- **Haladóbb témákra való felkészülés**: A következő szekciók valószínűleg tömböket, kollekciókat, kivételkezelést vagy interfészeket fednek le.

**Tipp**: Gyakorolj az IntelliJ-ben egy komplex alkalmazással, pl. egy éttermi rendelési rendszerrel, amely kombinálja a kompozíciót, kapszulázást és polimorfizmust.