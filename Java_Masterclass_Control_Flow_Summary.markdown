# Java Masterclass: Control Flow - Összefoglaló és Interaktív Oktatóanyag

Ez az összefoglaló a "Java Masterclass" kurzus **Control Flow** szekciójának diái alapján készült, hogy segítsen gyorsan átlátni a tartalmat, eldönteni, mit érdemes átugranod, és felkészülni a Java programozási nyelv munkában való alkalmazására. Az anyag magyar nyelven, részletesen, de a lényeget kiemelve készült, interaktív példákkal és feladatokkal, gyors olvasók számára optimalizálva. A szekció a vezérlési szerkezeteket (switch, for, while, do-while), változók hatókörét, osztályokat, objektumokat, statikus és példány metódusokat, valamint felhasználói input olvasását és kivételkezelést fedi le. A tartalom az általad megadott sorrendet követi.

## 1. Bevezetés a Vezérlési Szerkezetekbe

### Összefoglaló
A vezérlési szerkezetek meghatározzák a program futásának sorrendjét és feltételeit:
- **Switch**: Alternatíva az if-then-else helyett, egyetlen változó értékének tesztelésére.
- **For, While, Do-While**: Ciklusok kód ismétlésére, különböző feltételek alapján.
- A szekció bemutatja, hogyan irányíthatod a program futását, és hogyan kezelheted az ismétlődő kódot.

**Példa**:
```java
int value = 2;
if (value == 2) {
    System.out.println("Value is 2");
}
```

### Interaktív Feladat
**Feladat**: Írj egy programot, amely egy `int x = 3` alapján kiírja: "x értéke 3", ha igaz.

**Megoldás**:
```java
int x = 3;
if (x == 3) {
    System.out.println("x értéke 3");
}
```

**Átugrandó?** Ha érted a vezérlési szerkezetek alapjait, átugorhatod.

## 2. A Switch Utasítás

### Összefoglaló
- **Switch**: Egy változó értékét teszteli, és különböző kódblokkok futnak az érték alapján.
- **Értéktípusok**: `byte`, `short`, `int`, `char`, `String`, `enum` (nem használható `long`, `float`, `double`, `boolean`).
- **Fall-through**: Ha nincs `break`, a következő esetek kódja is fut.

**Példa**:
```java
int value = 1;
switch (value) {
    case 1:
        System.out.println("One");
        break;
    case 2:
        System.out.println("Two");
        break;
    default:
        System.out.println("Other");
}
```

### Interaktív Feladat
**Feladat**: Írj egy switch utasítást, amely egy `char grade = 'B'` alapján kiírja: "Good" (A vagy B), "Average" (C), vagy "Fail" (egyéb).

**Megoldás**:
```java
char grade = 'B';
switch (grade) {
    case 'A':
    case 'B':
        System.out.println("Good");
        break;
    case 'C':
        System.out.println("Average");
        break;
    default:
        System.out.println("Fail");
}
```

**Átugrandó?** Ha ismered a switch utasítást és a fall-through-t, átugorhatod.

## 3. További Részletek a Switch Utasításról

### Összefoglaló
- **Hagyományos vs. Továbbfejlesztett Switch**:
  - Hagyományos: `case` címkék `:`-val, `break` szükséges.
  - Továbbfejlesztett (JDK 14+): `->` operátor, nincs fall-through, egyszerűbb szintaxis.
- **Switch kifejezés**: Értéket ad vissza, használható változóhoz rendeléshez.
- **Yield**: Érték visszaadása egy switch kifejezés kódblokkjából.

**Példa**:
```java
int day = 2;
String dayName = switch (day) {
    case 1 -> "Monday";
    case 2 -> "Tuesday";
    default -> "Invalid";
};
System.out.println(dayName); // Kimenet: Tuesday
```

### Interaktív Feladat
**Feladat**: Írj egy továbbfejlesztett switch kifejezést, amely egy `int month = 3` alapján visszaadja a hónap nevét ("March") vagy "Invalid".

**Megoldás**:
```java
int month = 3;
String monthName = switch (month) {
    case 3 -> "March";
    default -> "Invalid";
};
System.out.println(monthName); // Kimenet: March
```

**Átugrandó?** Ha ismered a továbbfejlesztett switch-et, átugorhatod.

## 4. Hagyományos Switch Kihívás

### Összefoglaló
- **Feladat**: Írj egy hagyományos switch utasítást, amely egy `char` betűt a NATO fonetikus ábécé szavára konvertál (A–E: Able, Baker, Charlie, Dog, Easy).
- **Default**: "not found" üzenet, ha a betű nem A–E.

**Példa**:
```java
char letter = 'C';
switch (letter) {
    case 'A':
        System.out.println("Letter A is Able");
        break;
    case 'C':
        System.out.println("Letter C is Charlie");
        break;
    default:
        System.out.println(letter + " not found");
}
```

### Interaktív Feladat
**Feladat**: Írj egy switch utasítást `char letter = 'D'`-re, amely kiírja a NATO szót.

**Megoldás**:
```java
char letter = 'D';
switch (letter) {
    case 'A':
        System.out.println("Letter A is Able");
        break;
    case 'B':
        System.out.println("Letter B is Baker");
        break;
    case 'C':
        System.out.println("Letter C is Charlie");
        break;
    case 'D':
        System.out.println("Letter D is Dog");
        break;
    case 'E':
        System.out.println("Letter E is Easy");
        break;
    default:
        System.out.println(letter + " not found");
}
```

**Átugrandó?** Ha érted a hagyományos switch-et, átugorhatod.

## 5. Switch Kifejezés Kihívás

### Összefoglaló
- **Feladat**: Írj egy `printDayOfWeek` metódust, amely egy `int day` (0–6) alapján visszaadja a hét napját ("Sunday"–"Saturday") továbbfejlesztett switch kifejezéssel. Értéktelen nap esetén: "Invalid Day".
- **Bónusz**: Írj egy `printWeekDay` metódust if-then-else segítségével.

**Példa**:
```java
public static void printDayOfWeek(int day) {
    String dayOfTheWeek = switch (day) {
        case 0 -> "Sunday";
        case 1 -> "Monday";
        default -> "Invalid Day";
    };
    System.out.println("Day " + day + ": " + dayOfTheWeek);
}
```

### Interaktív Feladat
**Feladat**: Írd meg a `printDayOfWeek` metódust, és teszteld 0–7 értékekkel.

**Megoldás**:
```java
public class DayOfWeek {
    public static void printDayOfWeek(int day) {
        String dayOfTheWeek = switch (day) {
            case 0 -> "Sunday";
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            default -> "Invalid Day";
        };
        System.out.println("Day " + day + ": " + dayOfTheWeek);
    }
    public static void main(String[] args) {
        for (int day = 0; day <= 7; day++) {
            printDayOfWeek(day);
        }
    }
}
```

**Átugrandó?** Ha ismered a switch kifejezést, átugorhatod.

## 6. A For Utasítás

### Összefoglaló
- **For ciklus**: Ismétlődő kód futtatására, ismert értéktartományhoz.
- **Struktúra**: `for (init; condition; increment) {}`.
  - **init**: Változó inicializálása.
  - **condition**: Feltétel, amíg igaz, a ciklus fut.
  - **increment**: Változó módosítása minden iteráció után.
- **Break**: Kilépés a ciklusból.

**Példa**:
```java
for (int i = 1; i <= 3; i++) {
    System.out.println("i = " + i);
}
```

### Interaktív Feladat
**Feladat**: Írj egy for ciklust, amely 1-től 5-ig kiírja a számokat.

**Megoldás**:
```java
for (int i = 1; i <= 5; i++) {
    System.out.println("i = " + i);
}
```

**Átugrandó?** Ha érted a for ciklust, átugorhatod.

## 7. For Utasítás Gyakorlat Kihívás

### Összefoglaló
- **Feladat**: Számold meg a prímeket 1–1000 között:
  - Használj egy `isPrime` metódust.
  - Ha 3 prímet találsz, lépj ki (`break`).
  - Írd ki a prímeket és növeld a számlálót.

**Példa**:
```java
public static boolean isPrime(int n) {
    if (n <= 1) return false;
    for (int i = 2; i <= Math.sqrt(n); i++) {
        if (n % i == 0) return false;
    }
    return true;
}
```

### Interaktív Feladat
**Feladat**: Írj egy programot, amely megtalálja az első 3 prímet 1–1000 között.

**Megoldás**:
```java
public class PrimeCounter {
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        int primeCount = 0;
        for (int i = 1; i <= 1000; i++) {
            if (isPrime(i)) {
                System.out.println("Prime: " + i);
                primeCount++;
                if (primeCount == 3) break;
            }
        }
    }
}
```

**Átugrandó?** Ha érted a for ciklust és a prímellenőrzést, átugorhatod.

## 8. Összeg 3 és 5 Kihívás és IntelliJ Debugger

### Összefoglaló
- **Feladat**: For ciklus 1–1000 között:
  - Összegezd a 3-mal és 5-tel osztható számokat.
  - Írd ki ezeket a számokat.
  - Lépj ki, ha 5 számot találsz.
  - Írd ki az összeget.
- **Debugger**: Az IntelliJ debugger segít a kód futásának nyomon követésében.

**Példa**:
```java
int sum = 0;
int count = 0;
for (int i = 1; i <= 1000; i++) {
    if (i % 3 == 0 && i % 5 == 0) {
        System.out.println("Number: " + i);
        sum += i;
        count++;
        if (count == 5) break;
    }
}
System.out.println("Sum: " + sum);
```

### Interaktív Feladat
**Feladat**: Írd meg a fenti kódot, és teszteld az IntelliJ debuggerrel.

**Megoldás**:
```java
public class Sum3and5 {
    public static void main(String[] args) {
        int sum = 0;
        int count = 0;
        for (int i = 1; i <= 1000; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("Number: " + i);
                sum += i;
                count++;
                if (count == 5) break;
            }
        }
        System.out.println("Sum: " + sum);
    }
}
```

**Átugrandó?** Ha érted a for ciklust és a debugger alapjait, átugorhatod.

## 9. For Ciklus Összegzése

### Összefoglaló
- **For ciklus részei**: Inicializálás, feltétel, inkrementálás.
- **Kódblokk**: `{}` határolja a ciklus törzsét.
- **Hibák**: Végtelen ciklus, soha nem futó ciklus.
- **Példa kimenet**:
  - `for (int number = 1; number < 7; number += 2)` → 1, 3, 5.

**Példa**:
```java
for (int number = 1; number < 7; number += 2) {
    System.out.println("number = " + number);
}
```

### Interaktív Feladat
**Feladat**: Írj egy for ciklust, amely 10-től 20-ig kiírja a páros számokat.

**Megoldás**:
```java
for (int number = 10; number <= 20; number += 2) {
    System.out.println("number = " + number);
}
```

**Átugrandó?** Ha érted a for ciklus működését, átugorhatod.

## 10. A While és Do-While Utasítások

### Összefoglaló
- **While**: Amíg a feltétel igaz, fut a kódblokk.
- **Do-While**: Legalább egyszer fut, majd ellenőrzi a feltételt.
- **Continue**: Ugrás a következő iterációra.
- **Break**: Kilépés a ciklusból.

**Példa**:
```java
int i = 1;
while (i <= 3) {
    System.out.println("i = " + i);
    i++;
}
```

### Interaktív Feladat
**Feladat**: Írj egy do-while ciklust, amely 1-től 5-ig kiírja a számokat.

**Megoldás**:
```java
int i = 1;
do {
    System.out.println("i = " + i);
    i++;
} while (i <= 5);
```

**Átugrandó?** Ha érted a while és do-while ciklusokat, átugorhatod.

## 11. While Ciklus Gyakorlat Kihívás

### Összefoglaló
- **1. lépés**: Írj egy `isEvenNumber` metódust, amely ellenőrzi, hogy egy szám páros-e.
- **2. lépés**: While ciklus 5–20 között, csak páros számokat ír ki, és számolja őket. Lépj ki, ha 5 páros számot találsz, és írd ki az páros és páratlan számok számát.

**Példa**:
```java
public static boolean isEvenNumber(int number) {
    return number % 2 == 0;
}
```

### Interaktív Feladat
**Feladat**: Írd meg a teljes kódot a kihíváshoz.

**Megoldás**:
```java
public class EvenNumberChecker {
    public static boolean isEvenNumber(int number) {
        return number % 2 == 0;
    }
    public static void main(String[] args) {
        int number = 5;
        int evenCount = 0;
        int oddCount = 0;
        while (number <= 20) {
            if (isEvenNumber(number)) {
                System.out.println("Even: " + number);
                evenCount++;
                if (evenCount == 5) break;
            } else {
                oddCount++;
            }
            number++;
        }
        System.out.println("Even numbers found: " + evenCount);
        System.out.println("Odd numbers found: " + oddCount);
    }
}
```

**Átugrandó?** Ha érted a while ciklust és az input validációt, átugorhatod.

## 12. Számjegy Összeg Kihívás

### Összefoglaló
- **Feladat**: Írj egy `sumDigits` metódust, amely egy pozitív `int` szám jegyeit összeadja. Negatív szám esetén adj vissza -1-et.
- **Folyamat**: Használj ciklust, `%` és `/` operátorokkal a számjegyek kivonására.

**Példa**:
```java
public static int sumDigits(int number) {
    if (number < 0) return -1;
    int sum = 0;
    while (number > 0) {
        sum += number % 10;
        number /= 10;
    }
    return sum;
}
```

### Interaktív Feladat
**Feladat**: Teszteld a `sumDigits` metódust 125-tel és -5-tel.

**Megoldás**:
```java
public class DigitSum {
    public static int sumDigits(int number) {
        if (number < 0) return -1;
        int sum = 0;
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        return sum;
    }
    public static void main(String[] args) {
        System.out.println(sumDigits(125)); // Kimenet: 8
        System.out.println(sumDigits(-5)); // Kimenet: -1
    }
}
```

**Átugrandó?** Ha érted a ciklusokat és a számjegyfeldolgozást, átugorhatod.

## 13. While és Do-While Összegzése

### Összefoglaló
- **While**: Feltétel ellenőrzése az elején.
- **Do-While**: Legalább egyszer fut, feltétel ellenőrzése a végén.
- **Continue**: Ugrás a következő iterációra.
- **Break**: Kilépés a ciklusból.
- **Hibák**: Végtelen ciklusok, soha nem futó ciklusok kerülendők.

**Példa**:
```java
int number = 0;
do {
    if (number >= 10) break;
    number++;
} while (number < 15);
System.out.println("number = " + number); // Kimenet: 10
```

### Interaktív Feladat
**Feladat**: Írj egy while ciklust, amely 1-től 10-ig számol, de kihagyja a 6-ot (`continue`).

**Megoldás**:
```java
int number = 1;
while (number <= 10) {
    if (number == 6) {
        number++;
        continue;
    }
    System.out.println("number = " + number);
    number++;
}
```

**Átugrandó?** Ha érted a while és do-while ciklusokat, átugorhatod.

## 14. Helyi Változók és Hatókör

### Összefoglaló
- **Helyi változó**: Csak abban a kódblokkban érhető el, ahol deklarálták, és annak belső blokkjaiban.
- **Hatókör (Scope)**: A változó hozzáférhetőségét írja le.
  - **In scope**: A deklaráló blokkban és annak belső blokkjaiban.
  - **Out of scope**: Külső blokkokban nem érhető el.
- **Legjobb gyakorlatok**:
  - Deklarálj és inicializálj egyszerre.
  - Használj minél szűkebb hatókört.
- **Switch és for**: A ciklusban vagy switch-ben deklarált változók csak ott érhetők el.

**Példa**:
```java
for (int i = 0; i < 3; i++) {
    System.out.println(i); // i itt elérhető
}
// System.out.println(i); // Hiba: i out of scope
```

### Interaktív Feladat
**Feladat**: Írj egy kódot, amely egy for ciklusban deklarál egy `int i` változót, és próbáld meg kiírni a cikluson kívül.

**Megoldás**:
```java
for (int i = 0; i < 3; i++) {
    System.out.println("i = " + i);
}
// System.out.println(i); // Fordítási hiba: i nem létezik
```

**Átugrandó?** Ha érted a hatókört és a helyi változókat, átugorhatod.

## 15. Osztályok, Objektumok, Statikus és Példány Mezők/Metódusok

### Összefoglaló
- **Osztály**: Egyéni adattípus, sablon objektumok létrehozására.
- **Objektum**: Osztály példánya, egyedi adatokkal.
- **Statikus**: Osztályszintű, `static` kulcsszóval (pl. `Integer.parseInt`).
- **Példány**: Objektumszintű, nincs `static` (pl. `"hello".toUpperCase()`).
- **New kulcsszó**: Objektum létrehozása (pl. `new Scanner(System.in)`).

**Példa**:
```java
String name = new String("Tim");
System.out.println(name.toUpperCase()); // Kimenet: TIM
```

### Interaktív Feladat
**Feladat**: Hozz létre egy `String` objektumot a `new` kulcsszóval, és hívd meg a `toUpperCase` metódust.

**Megoldás**:
```java
String text = new String("Hello");
System.out.println(text.toUpperCase()); // Kimenet: HELLO
```

**Átugrandó?** Ha érted az osztályokat és objektumokat, átugorhatod.

## 16. Értékek Feldolgozása és Input Olvasása System.console()-lal

### Összefoglaló
- **String parsing**: Szövegből szám konvertálása (pl. `Integer.parseInt("123")`).
- **Input olvasás**:
  - `System.in`: Alacsony szintű, nehéz használni.
  - `System.console()`: Egyszerű, de IDE-kben nem működik.
  - `Scanner`: Ajánlott kezdőknek.
  - Parancssori argumentumok: Nem interaktív.

**Példa**:
```java
String input = "123";
int number = Integer.parseInt(input);
System.out.println(number + 1); // Kimenet: 124
```

### Interaktív Feladat
**Feladat**: Írj egy kódot, amely egy `String` "500" szöveget `int`-té konvertál, és hozzáad 10-et.

**Megoldás**:
```java
String input = "500";
int number = Integer.parseInt(input);
System.out.println(number + 10); // Kimenet: 510
```

**Átugrandó?** Ha érted a string parsingot, átugorhatod.

## 17. Kivételkezelés és a Scanner Osztály Bevezetése

### Összefoglaló
- **Kivétel**: Futásidejű hiba, amelyet try-catch blokkal kezelhetsz.
- **Scanner osztály**: Szöveg beolvasására alkalmas, `System.in` vagy fájl használatával.
- **Import**: `java.util.Scanner` szükséges.
- **IntelliJ Auto-import**: Automatikusan hozzáadja az importokat, ha engedélyezve van.

**Példa**:
```java
import java.util.Scanner;
Scanner scanner = new Scanner(System.in);
System.out.println("Enter a number: ");
int number = scanner.nextInt();
System.out.println("You entered: " + number);
```

### Interaktív Feladat
**Feladat**: Írj egy kódot, amely a Scannerrel beolvas egy számot, és kiírja.

**Megoldás**:
```java
import java.util.Scanner;
public class InputReader {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number = scanner.nextInt();
        System.out.println("You entered: " + number);
    }
}
```

**Átugrandó?** Ha érted a Scanner osztályt és a kivételkezelést, átugorhatod.

## 18. Felhasználói Input Olvasás Kihívás

### Összefoglaló
- **Feladat**: Olvass be 5 érvényes egész számot a konzolról:
  - Prompt: "Enter number #x:" (x = 1–5).
  - Érvénytelen szám esetén: "Invalid number", és folytasd.
  - Számold össze az érvényes számokat.

**Példa**:
```java
import java.util.Scanner;
Scanner scanner = new Scanner(System.in);
int sum = 0;
int count = 0;
while (count < 5) {
    System.out.println("Enter number #" + (count + 1) + ":");
    try {
        sum += Integer.parseInt(scanner.nextLine());
        count++;
    } catch (NumberFormatException e) {
        System.out.println("Invalid number");
    }
}
System.out.println("Sum: " + sum);
```

### Interaktív Feladat
**Feladat**: Írd meg a fenti kódot, és teszteld érvénytelen inputtal (pl. "abc").

**Megoldás**:
```java
import java.util.Scanner;
public class NumberReader {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        int count = 0;
        while (count < 5) {
            System.out.println("Enter number #" + (count + 1) + ":");
            try {
                sum += Integer.parseInt(scanner.nextLine());
                count++;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number");
            }
        }
        System.out.println("Sum: " + sum);
    }
}
```

**Átugrandó?** Ha érted a Scanner és a kivételkezelést, átugorhatod.

## 19. Minimum és Maximum Kihívás

### Összefoglaló
- **Feladat**: Végtelen ciklus, amely:
  - Bekéri a felhasználótól a számokat.
  - Érvénytelen input esetén kilép.
  - Nyomon követi a minimum és maximum számokat.
  - Kilépéskor kiírja a minimumot és maximumot.

**Példa**:
```java
import java.util.Scanner;
Scanner scanner = new Scanner(System.in);
double min = Double.MAX_VALUE;
double max = Double.MIN_VALUE;
while (true) {
    System.out.println("Enter a number or any character to quit:");
    try {
        double number = Double.parseDouble(scanner.nextLine());
        min = Math.min(min, number);
        max = Math.max(max, number);
    } catch (NumberFormatException e) {
        break;
    }
}
System.out.println("Min: " + min + ", Max: " + max);
```

### Interaktív Feladat
**Feladat**: Írd meg a fenti kódot, és teszteld 3 számmal, majd egy érvénytelen inputtal.

**Megoldás**:
```java
import java.util.Scanner;
public class MinMaxChallenge {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double min = Double.MAX_VALUE;
        double max = Double.MIN_VALUE;
        boolean hasNumbers = false;
        while (true) {
            System.out.println("Enter a number or any character to quit:");
            try {
                double number = Double.parseDouble(scanner.nextLine());
                min = Math.min(min, number);
                max = Math.max(max, number);
                hasNumbers = true;
            } catch (NumberFormatException e) {
                break;
            }
        }
        if (hasNumbers) {
            System.out.println("Min: " + min + ", Max: " + max);
        } else {
            System.out.println("No valid numbers entered");
        }
    }
}
```

**Átugrandó?** Ha érted a Scanner és a ciklusokat, átugorhatod.

## Munka Világában Való Alkalmazás
Ez a szekció kulcsfontosságú a valós projektekhez:
- **Switch**: Adatfeldolgozás (pl. menüválasztás).
- **Ciklusok**: Adatbázis-lekérdezések, adatfeldolgozás.
- **Kivételkezelés**: Felhasználói input validációja, hibakezelés.
- **Scanner**: Interaktív alkalmazások (pl. konzolos CLI).

### Interaktív Gyakorlat a Munka Világához
**Feladat**: Írj egy programot, amely bekéri a felhasználó nevét és életkorát, majd kiírja, hogy jogosult-e szavazni (18+).

**Megoldás**:
```java
import java.util.Scanner;
public class VotingEligibility {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = scanner.nextLine();
        System.out.println("Enter your age:");
        try {
            int age = Integer.parseInt(scanner.nextLine());
            String result = age >= 18 ? "eligible to vote" : "not eligible to vote";
            System.out.println(name + " is " + result);
        } catch (NumberFormatException e) {
            System.out.println("Invalid age");
        }
    }
}
```

## Összegzés és Ajánlás
- **Átugorható részek**: Ha ismered a switch-et, ciklusokat, kivételkezelést, Scanner-t és a hatókört, a szekció nagy részét átugorhatod. Érdemes átnézni:
  - A továbbfejlesztett switch kifejezést (JDK 14+).
  - A debugger használatát az IntelliJ-ben.
  - A validációs technikákat (pl. Scanner és try-catch).
- **Haladóbb témákra való felkészülés**: A következő szekciók valószínűleg objektumorientált programozást, tömböket, kollekciókat és haladóbb hibakezelést fednek le.

**Tipp**: Gyakorolj az IntelliJ-ben interaktív programokkal, pl. egy egyszerű számológéppel, amely felhasználói inputot olvas.