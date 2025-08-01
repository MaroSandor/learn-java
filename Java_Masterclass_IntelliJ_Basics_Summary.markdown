# Java Masterclass: IntelliJ Basics - Összefoglaló és Interaktív Oktatóanyag

Ez az összefoglaló a "Java Masterclass" kurzus **IntelliJ Basics** szekciójának diái alapján készült, hogy segítsen gyorsan átlátni a tartalmat, eldönteni, mit érdemes átugranod, és felkészülni a Java programozási nyelv munkában való alkalmazására. Az anyag magyar nyelven, részletesen, de a lényeget kiemelve készült, interaktív példákkal és feladatokkal, gyors olvasók számára optimalizálva. A szekció a JShell-ről az IntelliJ IDEA környezetbe való átállást, az IntelliJ telepítését és konfigurációját, valamint az alapvető programozási fogalmakat (osztályok, metódusok, operátorok, vezérlési szerkezetek) fedi le. A telepítési útmutató a fájl elején található, ahogy kértétek, és a kurzus logikai sorrendjét követi.

## 0. IntelliJ IDEA Telepítése Windows, Mac és Linux Rendszereken

### Összefoglaló
Az **IntelliJ IDEA** egy erőteljes Integrated Development Environment (IDE), amelyet a JetBrains fejlesztett Java nyelven. Főbb jellemzői:
- **Szövegszerkesztő**: Kód írására szolgál, kódkiegészítéssel.
- **Fordítás és futtatás**: Automatikusan fordítja és futtatja a programokat.
- **Hibajelzés**: Valós időben figyelmeztet a kód hibáira.
- **Előnyök**: Növeli a produktivitást, támogatja a hibakeresést, verziókezelést és csapatmunkát.
- **Telepítési lehetőségek**: Ingyenes közösségi kiadás érhető el. Más IDE-k (pl. Eclipse, NetBeans) is használhatók, de az IntelliJ ajánlott a kurzus videóival való kompatibilitás miatt.

**Telepítési útmutató**:
- **Windows**: Töltsd le az IntelliJ IDEA közösségi kiadást a JetBrains weboldaláról, és kövesd a telepítő utasításait. Ellenőrizd, hogy a Java Development Kit (JDK, pl. Oracle JDK 17) telepítve van.
- **Mac**: Hasonlóan, töltsd le a közösségi kiadást, és kövesd a Mac-specifikus telepítési lépéseket. A JDK telepítése szintén szükséges.
- **Linux (pl. Ubuntu 22.04)**: A telepítés egyszerű, a JetBrains weboldaláról letölthető csomaggal vagy csomagkezelővel (pl. `snap` vagy `apt` Ubuntu esetén). A JDK-t külön kell telepíteni.

**Gyakorlati tanácsok**:
- Ha már használsz egy másik IDE-t (pl. Eclipse), folytathatod annak használatát, de az IntelliJ követése egyszerűbb a kurzus szempontjából.
- A telepítés után konfiguráld a JDK-t az IntelliJ-ben (lásd a "Configuring IntelliJ IDEA" dia videóját).

### Interaktív Feladat
**Feladat**: Töltsd le és telepítsd az IntelliJ IDEA közösségi kiadását a saját operációs rendszeredre (Windows, Mac vagy Linux). Hozz létre egy új projektet, és futtass egy egyszerű kódot az IntelliJ-ben, hogy ellenőrizd a telepítést.

**Megoldás**:
1. Látogass el a [JetBrains weboldalára](https://www.jetbrains.com/idea/download/), és töltsd le a közösségi kiadást.
2. Telepítsd a JDK-t (pl. Oracle JDK 17), ha még nem tetted meg.
3. Indítsd el az IntelliJ-t, hozz létre egy új projektet, és futtasd az alábbi kódot:
```java
public class Test {
    public static void main(String[] args) {
        System.out.println("IntelliJ telepítési teszt sikeres!");
    }
}
```

**Átugrandó?** Ha már telepítetted és használod az IntelliJ-t, valamint a JDK-t konfiguráltad, ezt a szekciót átugorhatod. Ha új vagy az IDE-k világában, kövesd a kurzus videóit a pontos lépésekért.

---

## 1. Átállás JShell-ről IntelliJ IDEA-ra

### Összefoglaló
Ez a szekció a JShell interaktív környezetből az IntelliJ IDEA környezetbe való átállást mutatja be. Az IDE-k előnyei:
- **Kódkiegészítés**: Automatikus javaslatok a kód írásakor.
- **Hibakeresés**: Hibák azonosítása és javítása.
- **Verziókezelés**: Csapatmunkát támogató eszközök.
- **Refaktorálás**: Kód átszervezése egyszerűen.
- **IntelliJ IDEA**: JetBrains által fejlesztett, Java-ban írt IDE, ingyenes közösségi kiadással.
- **JDK konfiguráció**: A Java Development Kit (JDK, pl. Oracle JDK 17) összekapcsolása az IntelliJ-vel szükséges a kód futtatásához.

**Gyakorlati tanácsok**:
- Konfiguráld a JDK-t az IntelliJ-ben a diák videói alapján.
- Az IntelliJ használata olyan, mint egy szövegszerkesztő programra váltás egy írógépről – jelentősen megkönnyíti a fejlesztést.

### Példa
JDK konfiguráció az IntelliJ-ben (lépések a diák videójában).

### Interaktív Feladat
**Feladat**: Hozz létre egy új projektet az IntelliJ-ben, és állítsd be az Oracle JDK 17-et. Futtass egy egyszerű kódot.

**Megoldás**:
```java
public class Test {
    public static void main(String[] args) {
        System.out.println("IntelliJ konfiguráció teszt");
    }
}
```

**Átugrandó?** Ha már használod az IntelliJ-t és a JDK-t konfiguráltad, ezt átugorhatod.

---

## 2. Hello World IntelliJ-ben

### Összefoglaló
Ez a szekció bemutatja, hogyan írj egy egyszerű "Hello World" programot az IntelliJ-ben, és bevezeti az alapvető Java fogalmakat:
- **Access Modifier**: A `public` kulcsszó meghatározza, hogy egy elem (pl. osztály, metódus) hozzáférhető-e más kódok számára.
- **Class Keyword**: A `class` definiál egy osztályt (pl. `public class FirstClass {}`), a `{}` jelzi az osztály törzsét.
- **Main Method**: A `public static void main(String[] args)` a program belépési pontja, amelyet a Java futtatókörnyezet keres.

### Példa
```java
public class FirstClass {
    public static void main(String[] args) {
        System.out.println("Hello, Tim");
    }
}
```

### Interaktív Feladat
**Feladat**: Hozz létre egy IntelliJ projektet, és írj egy osztályt `HelloWorld` néven, amely kiírja: "Hello, [A Te Neved]".

**Megoldás**:
```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, [A Te Neved]");
    }
}
```

**Átugrandó?** Ha már írtál IntelliJ-ben programot és ismered az osztályok és `main` metódus alapjait, ezt átugorhatod.

---

## 3. If-Then és Feltételes Logika

### Összefoglaló
Az **if-then** a legegyszerűbb vezérlési szerkezet, amely egy feltétel igazsága alapján futtat kódot. A diák a következőket emelik ki:
- **Feltételes logika**: Boolean kifejezések alapján dönt (pl. `isAlien == false`).
- **Kódblokk**: `{}` használata ajánlott több utasítás esetén a jobb olvashatóság és hibakeresés érdekében.
- **Best Practice**: Mindig használj kódblokkot az `if` utasításokhoz.

### Példa
```java
boolean isAlien = false;
if (isAlien == false) {
    System.out.println("Not an alien!"); // Kimenet: Not an alien!
}
```

### Interaktív Feladat
**Feladat**: Írj egy programot, amely ellenőrzi, hogy egy `int score = 85` nagyobb-e 80-nál, és kiírja: "Good score!".

**Megoldás**:
```java
int score = 85;
if (score > 80) {
    System.out.println("Good score!");
}
```

**Átugrandó?** Ha ismered az if-then szerkezetet, átugorhatod, de a kódblokk használata jó gyakorlat a valós projektekben.

---

## 4. Operátorok: Hozzárendelés, Egyenlőség, Logikai Operátorok

### Összefoglaló
Ez a szekció az operátorokat és azok helyes használatát tárgyalja:
- **Hozzárendelés (`=`)**: Értéket rendel egy változóhoz (pl. `isAlien = false`).
- **Egyenlőség (`==`)**: Két operandus egyenlőségét teszteli (pl. `isAlien == false`).
- **Logikai NOT (`!`)**: A boolean érték ellentettjét adja (pl. `!isAlien` → `true`, ha `isAlien` `false`).
- **Logikai AND (`&&`) és OR (`||`)**: Boolean operandusokon működnek, feltételek kombinálására (pl. `score >= 80 && score <= 100`).
- **Bitwise operátorok (`&`, `|`)**: Bit szinten működnek, ritkábban használatosak.
- **Hiba figyelmeztetés**: Az `=` használata `==` helyett gyakori hiba, mert az IntelliJ nem mindig jelzi boolean változók esetén.
- **+= vs. =+**: Korábban részleteztem, hogy a `+=` egy összetett hozzárendelési operátor (pl. `x += 3` → `x = x + 3`), míg az `=+` nem operátor, csak hozzárendelés pozitív előjellel (pl. `x =+ 3` → `x = 3`).

### Példa
```java
boolean isAlien = false;
if (!isAlien) {
    System.out.println("Not an alien!"); // Kimenet: Not an alien!
}
int score = 90;
if (score >= 80 && score <= 100) {
    System.out.println("Valid score!"); // Kimenet: Valid score!
}
```

### Interaktív Feladat
**Feladat**: Írj egy programot, amely ellenőrzi, hogy egy `int age = 15` kisebb-e 18-nál, és kiírja: "Minor" vagy "Adult" a `!` operátor segítségével.

**Megoldás**:
```java
int age = 15;
if (!(age >= 18)) {
    System.out.println("Minor");
} else {
    System.out.println("Adult");
}
```

**Átugrandó?** Ha ismered a logikai operátorokat és a `==` vs. `=` különbséget, átugorhatod, de a `!` operátor és a hibák elkerülése hasznos gyakorlás.

---

## 5. Ternary Operátor

### Összefoglaló
A **ternary operátor (`?:`)** három operandussal működik, az if-then-else rövidített formája.
- **Szintaxis**: `feltétel ? értékHaIgaz : értékHaHamis`.
- **Használat**: Egy változó értékének feltételes hozzárendelésére.
- **Best Practice**: Használj zárójeleket az olvashatóság érdekében.

### Példa
```java
int ageOfClient = 20;
String ageText = (ageOfClient >= 18) ? "Over Eighteen" : "Still a kid";
System.out.println(ageText); // Kimenet: Over Eighteen
```

### Interaktív Feladat
**Feladat**: Írj egy ternary operátort, amely egy `int score = 75` alapján dönti el, hogy "Pass" vagy "Fail" (60 a határ).

**Megoldás**:
```java
int score = 75;
String result = (score >= 60) ? "Pass" : "Fail";
System.out.println(result); // Kimenet: Pass
```

**Átugrandó?** Ha érted az if-then-else-t, a ternary operátor gyors áttekintés elég.

---

## 6. Operátor Precedencia és Kihívás

### Összefoglaló
Az **operátor precedencia** meghatározza az operátorok végrehajtási sorrendjét (pl. `*` előbb, mint `+`). A diák kihívása gyakorlati példát ad:
1. Hozz létre két `double` változót: `first = 20.00`, `second = 80.00`.
2. Add össze, majd szorozd 100-zal.
3. Számítsd ki a maradékot 40.00-val (`%`).
4. Hozz létre egy `boolean` változót, amely `true`, ha a maradék 0.00.
5. Írj egy if-then-t, amely kiírja: "Got some remainder", ha a maradék nem 0.

### Példa
```java
double first = 20.00;
double second = 80.00;
double result = (first + second) * 100.00;
double remainder = result % 40.00;
boolean isZero = remainder == 0.00;
System.out.println("Is zero? " + isZero);
if (!isZero) {
    System.out.println("Got some remainder");
}
```

### Interaktív Feladat
**Feladat**: Módosítsd a fenti kódot úgy, hogy a `first` értéke 25.00 legyen, és ellenőrizd az eredményt.

**Megoldás**:
```java
double first = 25.00;
double second = 80.00;
double result = (first + second) * 100.00; // 10500.0
double remainder = result % 40.00; // 20.0
boolean isZero = remainder == 0.00; // false
System.out.println("Is zero? " + isZero); // Kimenet: false
if (!isZero) {
    System.out.println("Got some remainder"); // Kimenet: Got some remainder
}
```

**Átugrandó?** Ha ismered a precedenciát és az operátorokat, átugorhatod, de a kihívás jó gyakorlat valós számításokhoz.

---

## 7. Munka Világában Való Alkalmazás
Az **IntelliJ Basics** szekció a valós projektekhez szükséges alapokat fekteti le:
- **IntelliJ IDEA**: Széles körben használt IDE backend fejlesztéshez (pl. Spring, JavaFX), növeli a hatékonyságot.
- **If-Then és Logikai Operátorok**: Gyakoriak adatvalidációban, üzleti logikában (pl. jogosultságok ellenőrzése).
- **Ternary Operátor**: Egyszerű feltételekhez hasznos, pl. UI állapotok kezelésében.
- **Operátor Precedencia**: Fontos összetett számításoknál, pl. pénzügyi rendszerekben vagy adatfeldolgozásban.

### Interaktív Gyakorlat a Munka Világához
**Feladat**: Írj egy programot, amely egy dolgozó bérét számolja ki:
1. Hozz létre egy `double hoursWorked = 45.0` és `double hourlyRate = 15.0` változót.
2. Ha `hoursWorked > 40`, használd a ternary operátort a túlóra (1.5x) kiszámításához.
3. Írd ki az eredményt.

**Megoldás**:
```java
double hoursWorked = 45.0;
double hourlyRate = 15.0;
double totalSalary = hoursWorked > 40 ? (40 * hourlyRate + (hoursWorked - 40) * hourlyRate * 1.5) : hoursWorked * hourlyRate;
System.out.println("A dolgozó bére: " + totalSalary + " USD"); // Kimenet: 712.5 USD
```

---

## Összegzés és Ajánlás
- **Átugorható részek**: Ha már használod az IntelliJ-t, ismered az osztályokat, a `main` metódust, az if-then szerkezeteket, a logikai operátorokat és a ternary operátort, a szekció nagy részét átugorhatod. Érdemes azonban átnézni:
  - A telepítési és konfigurációs lépéseket, ha új vagy az IntelliJ-ben.
  - A kódblokk használatát az if-then szerkezetekben.
  - A `==` vs. `=` hibák elkerülését.
  - Az operátor preced