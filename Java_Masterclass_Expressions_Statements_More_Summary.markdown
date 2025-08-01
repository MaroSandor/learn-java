# Java Masterclass: Expressions, Statements & More - Összefoglaló és Interaktív Oktatóanyag

Ez az összefoglaló a "Java Masterclass" kurzus **Expressions, Statements & More** szekciójának diái alapján készült, hogy segítsen gyorsan átlátni a tartalmat, eldönteni, mit érdemes átugranod, és felkészülni a Java programozási nyelv munkában való alkalmazására. Az anyag magyar nyelven, részletesen, de a lényeget kiemelve készült, interaktív példákkal és feladatokkal, gyors olvasók számára optimalizálva. A szekció a metódusok, kifejezések, utasítások, kódblokkok, if-then-else szerkezetek, valamint a metódus túlterhelés (overloading) alapjait fedi le, kiegészítve gyakorlati kihívásokkal és kódolási gyakorlatokkal. A tartalom a kurzus logikai sorrendjét követi, az általad megadott diák sorrendjében.

## 1. Bevezetés

### Összefoglaló
A szekció a metódusok bevezetésével indul, amelyek a kódot csoportosítják, hasonlóan a kódblokkokhoz, de nagyobb rugalmasságot és erőt kínálnak. A metódusok kombinálják az eddig tanult kifejezéseket, utasításokat és kódblokkok ismeretét, új szintre emelve azokat.

**Kulcsfogalmak**:
- A metódusok csökkentik a kódduplikációt, és lehetővé teszik az újrafelhasználható, strukturált kód írását.
- A szekció az IntelliJ IDEA-t használja, így feltételezi, hogy az IDE már telepítve és konfigurálva van.

### Interaktív Feladat
**Feladat**: Hozz létre egy egyszerű IntelliJ projektet egy `Main` osztállyal, amely kiírja: "Üdv a metódusok világában!".

**Megoldás**:
```java
public class Main {
    public static void main(String[] args) {
        System.out.println("Üdv a metódusok világában!");
    }
}
```

**Átugrandó?** Ha már ismered az IntelliJ alapjait és a `main` metódust, ezt a szekciót átugorhatod.

## 2. Kulcsszavak és Kifejezések

### Összefoglaló
A Java kód hierarchikus egységekből áll:
- **Kifejezés (Expression)**: Egyetlen értéket adó kód (pl. `5 + 3`, `score >= 100`).
- **Utasítás (Statement)**: Önálló munkát végző egység, amely gyakran kifejezéseket tartalmaz (pl. `int score = 100;`).
- **Kódblokk**: Utasítások csoportja `{}` között, egy cél elérése érdekében.

**Példa**:
```java
int score = 100; // Utasítás, amely tartalmazza a "score = 100" kifejezést
System.out.println(score + 50); // A "score + 50" kifejezés
```

### Interaktív Feladat
**Feladat**: Az alábbi kód alapján azonosítsd a kifejezéseket:
```java
int score = 100;
if (score > 50) {
    System.out.println("High score: " + score);
}
```
**Kérdés**: Mely részek kifejezések a fenti kódban?

**Megoldás**:
- Kifejezések: `score = 100`, `score > 50`, `"High score: " + score`.
- Utasítások: `int score = 100;`, `System.out.println("High score: " + score);`.

**Átugrandó?** Ha érted a kifejezések és utasítások különbségét, átugorhatod, de a gyakorlat segít a kódolási logika mélyebb megértésében.

## 3. Utasítások, Szóközök és Behúzás (Kódszervezés)

### Összefoglaló
- **Szóközök (Whitespace)**: Extra hely (vízszintes vagy függőleges) a kód körül, az olvashatóság érdekében. A Java figyelmen kívül hagyja őket.
- **Behúzás (Indentation)**: A kód strukturálására szolgál, de nem befolyásolja a funkcionalitást.
- **Kódszervezési konvenciók**: A Google Java Style Guide ajánlásokat ad a szóközök és behúzás használatára (lásd a kurzus erőforrásait).

**Példa**:
```java
int x=10; // Ez ugyanaz, mint:
int x = 10;
if(x>5){System.out.println("Ok");} // Ez ugyanaz, mint:
if (x > 5) {
    System.out.println("Ok");
}
```

### Interaktív Feladat
**Feladat**: Írj egy kódot, amely egy `int x = 10` változót deklarál, és kiírja, ha `x > 5`. Használj megfelelő behúzást és szóközöket a Google Java Style Guide szerint.

**Megoldás**:
```java
int x = 10;
if (x > 5) {
    System.out.println("x nagyobb, mint 5");
}
```

**Átugrandó?** Ha ismered a kódszervezési alapokat és a behúzás fontosságát, átugorhatod.

## 4. Kódblokkok és If-Then-Else Vezérlési Szerkezetek

### Összefoglaló
- **Kódblokk**: Utasítások csoportja `{}` között, amely egy egységet alkot.
- **If-Then-Else**: Feltételes logika, amely lehetővé teszi különböző kódblokkok futtatását egy feltétel alapján.
  - **If**: Csak akkor fut, ha a feltétel igaz.
  - **Else**: Alternatív kódblokk, ha a feltétel hamis.
  - **Else If**: További feltételek ellenőrzésére.

**Példa**:
```java
int score = 75;
if (score >= 80) {
    System.out.println("Good");
} else if (score >= 60) {
    System.out.println("Pass");
} else {
    System.out.println("Fail");
}
```

### Interaktív Feladat
**Feladat**: Írj egy kódot, amely egy `int temperature = 25` alapján kiírja: "Hot" (30+), "Warm" (20–29) vagy "Cold" (20 alatt).

**Megoldás**:
```java
int temperature = 25;
if (temperature >= 30) {
    System.out.println("Hot");
} else if (temperature >= 20) {
    System.out.println("Warm");
} else {
    System.out.println("Cold");
}
```

**Átugrandó?** Ha érted az if-then-else szerkezeteket, átugorhatod, de a kódblokkok használata kulcsfontosságú a strukturált kódhoz.

## 5. If-Then-Else Kihívás

### Összefoglaló
A kihívás egy meglévő kód kiegészítését kéri:
- Változók: `score = 10_000`, `levelCompleted = 8`, `bonus = 200`.
- Feltétel: Ha `gameOver` igaz, számítsd ki a `finalScore`-t (`score + levelCompleted * bonus`), és írd ki.

**Példa**:
```java
boolean gameOver = true;
int score = 800;
int levelCompleted = 5;
int bonus = 100;
if (gameOver) {
    int finalScore = score + (levelCompleted * bonus);
    System.out.println("Your final score: " + finalScore);
}
```

### Interaktív Feladat
**Feladat**: Írj egy kódot a kihívás alapján: `score = 10_000`, `levelCompleted = 8`, `bonus = 200`.

**Megoldás**:
```java
boolean gameOver = true;
int score = 10_000;
int levelCompleted = 8;
int bonus = 200;
if (gameOver) {
    int finalScore = score + (levelCompleted * bonus);
    System.out.println("Your final score: " + finalScore); // Kimenet: 11600
}
```

**Átugrandó?** Ha érted az if-then szerkezeteket és az alapvető számításokat, átugorhatod.

## 6. Metódusok a Java-ban

### Összefoglaló
A metódusok végrehajtható kódot deklarálnak, fix számú argumentummal hívhatók meg.
- **Előnyök**: Csökkentik a kódduplikációt, lehetővé teszik különböző eredmények elérését különböző argumentumokkal.
- **Struktúra**: `public static void methodName() {}` (nincs visszatérés) vagy paraméterekkel (pl. `public static void calculateScore(boolean gameOver, int score, int levelCompleted, int bonus)`).
- **Paraméterek vs. Argumentumok**: A paraméter a deklarációban van, az argumentum a híváskor átadott érték.
- **Hívás**: A paraméterek típusának, sorrendjének és számának egyeznie kell.

**Példa**:
```java
public static void calculateScore(boolean gameOver, int score, int levelCompleted, int bonus) {
    if (gameOver) {
        int finalScore = score + (levelCompleted * bonus);
        System.out.println("Final score: " + finalScore);
    }
}
calculateScore(true, 800, 5, 100); // Hívás
```

### Interaktív Feladat
**Feladat**: Írj egy `printMessage` metódust, amely egy `String` üzenetet fogad, és kiírja.

**Megoldás**:
```java
public static void printMessage(String message) {
    System.out.println("Üzenet: " + message);
}
public static void main(String[] args) {
    printMessage("Hello, Java!");
}
```

**Átugrandó?** Ha ismered a metódusok alapjait, átugorhatod, de a paraméterek helyes használata fontos.

## 7. További Részletek a Metódusokról

### Összefoglaló
- **Visszatérési típus**: A metódus deklarálhat típusos visszatérést (pl. `int`), ilyenkor `return` utasítás szükséges.
- **Void**: Ha nincs visszatérés, a `return` opcionális, de használható a metódus korai kilépésére.
- **Példa**: `public static int calculateScore(int score) { return score + 100; }`.

**Példa**:
```java
public static int addBonus(int score) {
    return score + 100;
}
public static void main(String[] args) {
    int result = addBonus(500);
    System.out.println("Score with bonus: " + result); // Kimenet: 600
}
```

### Interaktív Feladat
**Feladat**: Írj egy `multiplyByTwo` metódust, amely egy `int` paramétert kétszerez, és visszaadja az eredményt.

**Megoldás**:
```java
public static int multiplyByTwo(int number) {
    return number * 2;
}
public static void main(String[] args) {
    int result = multiplyByTwo(5);
    System.out.println("Eredmény: " + result); // Kimenet: 10
}
```

**Átugrandó?** Ha érted a visszatérési típusokat, átugorhatod.

## 8. Metódusok Összegzése

### Összefoglaló
- **Meghatározás**: A metódus végrehajtható kód, fix számú argumentummal.
- **Utasítás vagy kifejezés**: A metódus lehet utasítás (hívás) vagy kifejezés (ha visszatér értéket).
- **Funkció vs. Procedúra**: A visszatérő metódusokat néha "függvénynek", a `void` metódusokat "eljárásnak" hívják.
- **Deklaráció**:
  - **Módosítók**: Pl. `public`, `static`.
  - **Visszatérési típus**: `void` vagy más típus (pl. `int`, `String`).
  - **Név**: Kisbetűs tevePúp (camelCase).
  - **Paraméterek**: Típus és név, vesszővel elválasztva.
  - **Kódblokk**: `{}` tartalmazza a metódus törzsét.
- **Alapértelmezett paraméterek**: A Java nem támogatja, minden argumentumot meg kell adni.
- **Metódus aláírás (Signature)**: A név és a paraméterek száma/típusa együtt egyedi.
- **Main metódus**: Különleges, a JVM belépési pontja (`public static void main(String[] args)`).
- **IntelliJ tipp**: A `psvm` beírása automatikusan generálja a `main` metódust.

**Példa**:
```java
public static String getGreeting(String name) {
    return "Hello, " + name;
}
public static void main(String[] args) {
    System.out.println(getGreeting("Tim")); // Kimenet: Hello, Tim
}
```

### Interaktív Feladat
**Feladat**: Írj egy `isPositive` metódust, amely egy `int` számról eldönti, pozitív-e, és `boolean`-t ad vissza.

**Megoldás**:
```java
public static boolean isPositive(int number) {
    return number > 0;
}
public static void main(String[] args) {
    System.out.println(isPositive(5)); // Kimenet: true
    System.out.println(isPositive(-3)); // Kimenet: false
}
```

**Átugrandó?** Ha érted a metódusok deklarációját és a visszatérési típusokat, átugorhatod.

## 9. Metódus Kihívás

### Összefoglaló
A kihívás két metódus létrehozását kéri:
1. **displayHighScorePosition**: Két paraméter (`String playerName`, `int position`), kiírja a játékos helyezését.
2. **calculateHighScorePosition**: Egy paraméter (`int score`), 1–4 közötti helyezést ad vissza:
   - 1: `score >= 1000`
   - 2: `score >= 500 && score < 1000`
   - 3: `score >= 100 && score < 500`
   - 4: Minden más esetben.
- Teszteld a metódusokat a következő pontszámokkal: 1500, 1000, 500, 100, 25.

**Példa**:
```java
public static void displayHighScorePosition(String playerName, int position) {
    System.out.println(playerName + " managed to get into position " + position + " on the high score list");
}
public static int calculateHighScorePosition(int score) {
    if (score >= 1000) return 1;
    else if (score >= 500) return 2;
    else if (score >= 100) return 3;
    return 4;
}
```

### Interaktív Feladat
**Feladat**: Írd meg a két metódust, és teszteld a megadott pontszámokkal.

**Megoldás**:
```java
public class HighScore {
    public static void displayHighScorePosition(String playerName, int position) {
        System.out.println(playerName + " managed to get into position " + position + " on the high score list");
    }
    public static int calculateHighScorePosition(int score) {
        if (score >= 1000) return 1;
        else if (score >= 500) return 2;
        else if (score >= 100) return 3;
        return 4;
    }
    public static void main(String[] args) {
        int[] scores = {1500, 1000, 500, 100, 25};
        for (int score : scores) {
            displayHighScorePosition("Player", calculateHighScorePosition(score));
        }
    }
}
```

**Átugrandó?** Ha érted a metódusokat és az if-then-else-t, átugorhatod.

## 10. Kód Összehasonlítás az IntelliJ-ben

### Összefoglaló
- **Kód összehasonlítás**: Az IntelliJ lehetővé teszi a kódod összehasonlítását a megoldással (zip fájl a kurzus erőforrásaiban).
- **Verzióelőzmények**: Az IntelliJ nyomon követi a kód változásait, így visszaállíthatod a korábbi verziókat.

**Példa**: Az IntelliJ "Compare with" funkciójának használata (lásd a diák videóját).

### Interaktív Feladat
**Feladat**: Hozz létre egy egyszerű kódot az IntelliJ-ben, módosítsd, majd használd a verzióelőzményeket a korábbi verzió megtekintéséhez.

**Megoldás**: (Lépések az IntelliJ-ben, lásd a videót.)
```java
public class Test {
    public static void main(String[] args) {
        System.out.println("Eredeti");
        // Módosítsd: System.out.println("Módosított");
    }
}
```

**Átugrandó?** Ha ismered az IntelliJ összehasonlító és verziókezelő funkcióit, átugorhatod.

## 11. Kódolási Gyakorlatok Bevezetése

### Összefoglaló
A kódolási gyakorlatok (Coding Exercises) a Udemy platformján futnak, Java 17 kompatibilisek:
- **Cél**: Fogalmak megerősítése, önálló megoldások tervezése.
- **Működés**: Írd meg a kódot a böngészőben, és egy gombnyomással ellenőrizheted a megoldást.
- **Különbség a kihívásoktól**: Nincs videós megoldás, de más diákok megoldásait megtekintheted, és megoszthatod a sajátodat.
- **Több mint 50 gyakorlat**: A kurzus több szekciójában megtalálhatók.

**Példa**: A diák egy minta gyakorlatot mutatnak be (lásd a videót).

### Interaktív Feladat
**Feladat**: Próbálj ki egy egyszerű kódolási gyakorlatot a Udemy platformján, pl. egy metódus megírását, amely két szám összegét adja vissza.

**Megoldás**:
```java
public int addNumbers(int a, int b) {
    return a + b;
}
```

**Átugrandó?** Ha már használtál hasonló online kódolási platformokat, átugorhatod.

## 12. Metódus Túlterhelés (Overloading)

### Összefoglaló
- **Metódus túlterhelés**: Több azonos nevű metódus különböző paraméterekkel (szám, típus, sorrend).
- **Aláírás (Signature)**: A metódus neve + paraméterek száma/típusa/sorrendje.
- **Nem része az aláírásnak**: Visszatérési típus, paraméternevek.
- **Érvényes túlterhelés**: Pl. `doSomething(int x)` és `doSomething(int x, String y)`.

**Példa**:
```java
public static void printMessage() {
    System.out.println("No params");
}
public static void printMessage(String message) {
    System.out.println(message);
}
```

### Interaktív Feladat
**Feladat**: Írj két túlterhelt `printValue` metódust: egyet `int`, egyet `double` paraméterrel.

**Megoldás**:
```java
public static void printValue(int value) {
    System.out.println("Integer: " + value);
}
public static void printValue(double value) {
    System.out.println("Double: " + value);
}
public static void main(String[] args) {
    printValue(5); // Kimenet: Integer: 5
    printValue(5.5); // Kimenet: Double: 5.5
}
```

**Átugrandó?** Ha érted a metódus túlterhelést, átugorhatod.

## 13. Metódus Túlterhelés Kihívás

### Összefoglaló
Két `convertToCentimeters` metódust kell írni:
1. Egy paraméter: `int inches`, konvertálja centire (1 inch = 2.54 cm).
2. Két paraméter: `int feet`, `int inches`, konvertálja lábakat és hüvelyket centire (1 foot = 12 inch).

**Példa**:
```java
public static double convertToCentimeters(int inches) {
    return inches * 2.54;
}
public static double convertToCentimeters(int feet, int inches) {
    return convertToCentimeters(feet * 12 + inches);
}
```

### Interaktív Feladat
**Feladat**: Írd meg a két metódust, és teszteld 5 láb 8 hüvelykkel.

**Megoldás**:
```java
public class HeightConverter {
    public static double convertToCentimeters(int inches) {
        return inches * 2.54;
    }
    public static double convertToCentimeters(int feet, int inches) {
        return convertToCentimeters(feet * 12 + inches);
    }
    public static void main(String[] args) {
        System.out.println("5 láb 8 hüvelyk = " + convertToCentimeters(5, 8) + " cm"); // Kimenet: 172.72 cm
    }
}
```

**Átugrandó?** Ha érted a túlterhelést és a konverziós számításokat, átugorhatod.

## 14. Másodpercek és Percek Kihívás

### Összefoglaló
Két `getDurationString` metódust kell írni:
1. Egy paraméter: `int seconds`, átalakítja órákra, percekre, másodpercekre.
2. Két paraméter: `int minutes`, `int seconds`, ugyanezt teszi.
- Formátum: "XXh YYm ZZs".
- Az első metódus hívja a másodikat.

**Példa**:
```java
public static String getDurationString(int seconds) {
    int minutes = seconds / 60;
    return getDurationString(minutes, seconds % 60);
}
public static String getDurationString(int minutes, int seconds) {
    int hours = minutes / 60;
    minutes = minutes % 60;
    return hours + "h " + minutes + "m " + seconds + "s";
}
```

### Interaktív Feladat
**Feladat**: Írd meg a két metódust, és teszteld 3665 másodperccel.

**Megoldás**:
```java
public class DurationConverter {
    public static String getDurationString(int seconds) {
        int minutes = seconds / 60;
        return getDurationString(minutes, seconds % 60);
    }
    public static String getDurationString(int minutes, int seconds) {
        int hours = minutes / 60;
        minutes = minutes % 60;
        return hours + "h " + minutes + "m " + seconds + "s";
    }
    public static void main(String[] args) {
        System.out.println(getDurationString(3665)); // Kimenet: 1h 1m 5s
    }
}
```

**Átugrandó?** Ha érted a túlterhelést és az időkonverziót, átugorhatod.

## 15. Bónusz Kihívás (Másodpercek és Percek Érvényesítése)

### Összefoglaló
A fenti kihíváshoz validációt kell hozzáadni:
- Első metódus: `seconds >= 0`.
- Második metódus: `minutes >= 0`, `seconds >= 0 && seconds <= 59`.
- Érvénytelen input esetén írj ki hibaüzenetet.

**Példa**:
```java
public static String getDurationString(int seconds) {
    if (seconds < 0) {
        return "Invalid seconds value";
    }
    return getDurationString(seconds / 60, seconds % 60);
}
public static String getDurationString(int minutes, int seconds) {
    if (minutes < 0 || seconds < 0 || seconds > 59) {
        return "Invalid minutes or seconds value";
    }
    int hours = minutes / 60;
    minutes = minutes % 60;
    return hours + "h " + minutes + "m " + seconds + "s";
}
```

### Interaktív Feladat
**Feladat**: Módosítsd a fenti kódot validációval, és teszteld érvénytelen inputtal (pl. -5 másodperc).

**Megoldás**:
```java
public class DurationConverter {
    public static String getDurationString(int seconds) {
        if (seconds < 0) {
            return "Invalid seconds value";
        }
        return getDurationString(seconds / 60, seconds % 60);
    }
    public static String getDurationString(int minutes, int seconds) {
        if (minutes < 0 || seconds < 0 || seconds > 59) {
            return "Invalid minutes or seconds value";
        }
        int hours = minutes / 60;
        minutes = minutes % 60;
        return hours + "h " + minutes + "m " + seconds + "s";
    }
    public static void main(String[] args) {
        System.out.println(getDurationString(-5)); // Kimenet: Invalid seconds value
        System.out.println(getDurationString(3665)); // Kimenet: 1h 1m 5s
    }
}
```

**Átugrandó?** Ha érted az input validációt, átugorhatod.

## Munka Világában Való Alkalmazás
Ez a szekció kulcsfontosságú a valós projektekhez:
- **Metódusok**: Csökkentik a kódduplikációt, pl. adatfeldolgozó rendszerekben.
- **If-Then-Else**: Üzleti logika (pl. jogosultságok ellenőrzése).
- **Túlterhelés**: Rugalmas API-k tervezése (pl. különböző input típusok kezelése).
- **Validáció**: Adatbázisokból vagy felhasználói inputból származó adatok ellenőrzése.

### Interaktív Gyakorlat a Munka Világához
**Feladat**: Írj egy túlterhelt `calculateTax` metódust:
1. Egy paraméter: `double income`, 20% adót számol.
2. Két paraméter: `double income`, `double taxRate`, az adott adókulccsal számol.
- Validáld, hogy `income >= 0` és `taxRate >= 0`.

**Megoldás**:
```java
public class TaxCalculator {
    public static double calculateTax(double income) {
        if (income < 0) {
            System.out.println("Invalid income");
            return -1;
        }
        return income * 0.20;
    }
    public static double calculateTax(double income, double taxRate) {
        if (income < 0 || taxRate < 0) {
            System.out.println("Invalid income or tax rate");
            return -1;
        }
        return income * taxRate;
    }
    public static void main(String[] args) {
        System.out.println("Tax (20%): " + calculateTax(1000)); // Kimenet: 200.0
        System.out.println("Tax (10%): " + calculateTax(1000, 0.10)); // Kimenet: 100.0
    }
}
```

## Összegzés és Ajánlás
- **Átugorható részek**: Ha ismered a metódusokat, a túlterhelést, az if-then-else-t és az input validációt, a szekció nagy részét átugorhatod. Érdemes átnézni:
  - A kódszervezési konvenciókat (Google Java Style Guide).
  - A metódus aláírás fogalmát és a túlterhelés szabályait.
  - A validációs technikákat a valós projektekhez.
- **Haladóbb témákra való felkészülés**: A következő szekciók valószínűleg ciklusokat, tömböket, osztályokat és objektumorientált programozást (OOP) fednek le.

**Tipp**: Gyakorolj az IntelliJ-ben kisebb projektekkel, pl. egy egyszerű számológéppel, amely túlterhelt metódusokat használ különböző típusú inputokhoz.