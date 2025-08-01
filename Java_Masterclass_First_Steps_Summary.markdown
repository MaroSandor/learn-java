# Java Masterclass: First Steps - Összefoglaló és Interaktív Oktatóanyag

Ez az összefoglaló a "Java Masterclass" kurzus "First Steps" szekciójának diái alapján készült, hogy segítsen gyorsan átlátni a tartalmat, eldönteni, mit érdemes átugranod, és felkészülni a Java programozási nyelv munkában való alkalmazására. Az anyag magyar nyelven, részletesen, de a lényeget kiemelve készült, interaktív példákkal és feladatokkal, gyors olvasók számára optimalizálva. A diák tartalma az alapvető Java fogalmakat fedi le (JShell, változók, primitív típusok, operátorok, típuskonverzió, stb.), és a sorrend követi a tipikus programozási nyelvtanulási logikát: először a "Hello World" és a változók, majd az adattípusok, operátorok, és így tovább.

## 1. Kezdeti Lépések: Hello World és JShell

### Összefoglaló
A kurzus a "Hello World" programmal indul, amely a programozás hagyományos első lépése. A Java Shell Tool (JShell) egy interaktív környezet, amely lehetővé teszi a kód gyors tesztelését anélkül, hogy teljes programot kellene írni. Ez a szekció bemutatja az alapvető Java szintaxist és a hibakeresés fontosságát.

- **JShell**: Interaktív eszköz kódtesztelésre, ahol azonnal láthatod a parancsok eredményét. A fel/le nyilakkal navigálhatsz a korábbi parancsok között, a `/exit` vagy `/ex` paranccsal kiléphetsz, a `Ctrl+C`/`Ctrl+D` megszakítja a futást.
- **Utasítás (Statement)**: Egy végrehajtható parancs, amely lehet egyszerű (pl. `System.out.println("Hello World");`) vagy kifejezéseket tartalmaz.
- **Gyakorlati tanácsok**: A kód begépelése segít a szintaxis megértésében és a gyakori hibák (pl. elírások, idézőjelek hiánya) felismerésében. A JShell biztonságos környezet a kísérletezésre.

### Példa
```java
System.out.println("Hello World"); // Kimenet: Hello World
System.out.println("Hello Tim");   // Módosított kimenet
```

### Interaktív Feladat
**Feladat**: Írj egy JShell parancsot, amely kiírja a saját nevedet a "Hello" szóval együtt. Használj egy korábbi parancsot a fel nyíl segítségével, és módosítsd a szöveget.

**Megoldás**:
```java
System.out.println("Hello [A Te Neved]"); // Pl. System.out.println("Hello Anna");
```

**Átugrandó?** Ha már írtál egyszerű Java programokat és ismered a `System.out.println` használatát, ezt a szekciót átugorhatod. A JShell azonban hasznos lehet prototípusok tesztelésére, így érdemes egy gyors pillantást vetni rá, ha még nem használtad.

## 2. Változók és Kulcsszavak

### Összefoglaló
A változók a Java programozás alapvető elemei, amelyek adatokat tárolnak a memóriában. A kulcsszavak (keywords) a Java nyelv előredefiniált, fenntartott szavai, amelyek speciális jelentéssel bírnak (pl. `int`, `class`).

- **Változók**:
  - Deklaráció: `típus név = érték;` (pl. `int myNumber = 10;`).
  - A változók nevei érzékenyek a kis- és nagybetűkre (pl. `myNumber` ≠ `MyNumber`).
  - A JShell-ben a változó újradefiniálása megengedett, de normál Java programban hibát okoz.
- **Kulcsszavak**: Pl. `int`, `double`, `class`. Mindig kisbetűsek, és nem használhatók változónevekként.
- **Kifejezések (Expressions)**: Olyan kód, amely egyetlen értéket állít elő (pl. `myNumber + 5`).
- **Operátorok**: Matematikai (pl. `+`, `-`, `*`, `/`) és más műveletek végrehajtására szolgálnak.

### Példa
```java
int myFirstNumber = 10;
System.out.println("Érték: " + myFirstNumber); // Kimenet: Érték: 10
myFirstNumber = 1000; // Érték módosítása
System.out.println("Új érték: " + myFirstNumber); // Kimenet: Új érték: 1000
```

### Interaktív Feladat
**Feladat**: Deklarálj egy `int` változót `myNumber` néven, értékül 10-et adj neki. Ezután módosítsd az értékét 1000-re, és írd ki mindkét értéket.

**Megoldás**:
```java
int myNumber = 10;
System.out.println("Eredeti érték: " + myNumber); // Kimenet: Eredeti érték: 10
myNumber = 1000;
System.out.println("Módosított érték: " + myNumber); // Kimenet: Módosított érték: 1000
```

**Átugrandó?** Ha már ismered a változók deklarálását, a kulcsszavakat és az alapvető kifejezéseket, ezt a szekciót átugorhatod. Azonban a JShell viselkedése (pl. változók újradefiniálása) és az operátorok alapjai később is fontosak lehetnek.

## 3. Primitív Adattípusok

### Összefoglaló
A Java nyolc primitív adattípussal rendelkezik, amelyek a nyelv alapvető építőkövei. Ezek egyszerű memóriafoglalók, amelyek konkrét értékeket tárolnak, és nem tartalmaznak objektumorientált funkcionalitást.

- **Egész számok**:
  - `byte`: 8 bit, -128-tól 127-ig (pl. ritkán használt, kis méretű adatokhoz).
  - `short`: 16 bit, -32,768-tól 32,767-ig.
  - `int`: 32 bit, -2,147,483,648-tól 2,147,483,647-ig (alapértelmezett egész típus).
  - `long`: 64 bit, -9,223,372,036,854,775,808-tól 9,223,372,036,854,775,807-ig ( nagy számokhoz, `L` suffix szükséges nagy literálokhoz).
- **Tizedes törtet tartalmazó számok**:
  - `float`: 32 bit, 1.4E-45-től 3.4E38-ig (kevésbé pontos, `f` vagy `F` suffix szükséges).
  - `double`: 64 bit, 4.9E-324-től 1.797E308-ig (alapértelmezett tizedes típus, pontosabb).
- **Karakter és logikai**:
  - `char`: 16 bit, egy karakter tárolására (pl. `'A'`, Unicode: `\u0041`, vagy decimális: `65`).
  - `boolean`: `true` vagy `false` értékeket tárol.
- **Wrapper osztályok**: Minden primitív típushoz tartozik egy osztály (pl. `int` → `Integer`, `char` → `Character`), amelyek extra funkcionalitást biztosítanak, például `MIN_VALUE` és `MAX_VALUE` lekérdezése.
- **Fontos megjegyzések**:
  - Az `int` és `double` az alapértelmezett típusok numerikus literálokhoz.
  - Az overflow/underflow problémák figyelmet igényelnek (pl. `int` túlcsordulás esetén a maximumról a minimumra vált).
  - Az `_` használható literálok olvashatóságának javítására (pl. `1_000_000`).

### Példa
```java
int myInt = 100; // Egész szám
long myLong = 50_000L; // Nagy egész szám, L suffix szükséges
double myDouble = 10.5; // Alapértelmezett tizedes tört
float myFloat = 5.25f; // f suffix szükséges
char myChar = 'A'; // Egy karakter
boolean isActive = true; // Logikai érték
System.out.println("Integer max: " + Integer.MAX_VALUE); // Wrapper osztály használata
```

### Interaktív Feladat
**Feladat**: Hozz létre egy programot, amely:
1. Deklarál egy `byte`, `short`, `int` és `long` változót.
2. A `long` értéke legyen 50,000 + 10 * (byte + short + int).
3. Írd ki az eredményt!

**Megoldás**:
```java
byte myByte = 10;
short myShort = 20;
int myInt = 50;
long myLong = 50_000L + 10 * (myByte + myShort + myInt);
System.out.println("Eredmény: " + myLong); // Várt kimenet: 50,080
```

**Átugrandó?** Ha már ismered az alapvető adattípusokat és azok tartományait, ezt a szekciót átugorhatod, de érdemes átnézni az overflow/underflow és a wrapper osztályok használatát, mert ezek a munkában (pl. nagy adathalmazok kezelésekor) gyakran előjönnek.

## 4. Típuskonverzió (Casting) Java-ban

### Összefoglaló
A típuskonverzió (casting) lehetővé teszi, hogy egy változót másik típusként kezeljünk. Ez különösen fontos, amikor különböző típusú változókkal végzünk műveleteket, mivel a Java szigorúan típusos nyelv.

- **Szabályok**:
  - Több változót egy utasításban csak azonos típus esetén deklarálhatsz (pl. `int a, b, c;`).
  - A Java fordító nem értékeli ki a változó értékét műveletek során, így típuseltérés esetén hibát dob, hacsak nem használsz explicit típuskonverziót.
  - Az `int` az alapértelmezett típus egész számokhoz, így a műveletek eredménye gyakran `int`, amit kisebb típusokhoz (pl. `byte`, `short`) konvertálni kell.
- **Casting szintaxis**: `(típus) kifejezés` (pl. `(byte) (myInt / 2)`).
- **Literálok vs. változók**: Ha literálokkal számolsz, a fordító ellenőrzi, hogy az eredmény belefér-e a cél típusba, így nem mindig szükséges casting.

### Példa
```java
int myInt = 100;
byte myByte = (byte) (myInt / 2); // Casting szükséges, mert az int / 2 eredménye int
System.out.println(myByte); // Kimenet: 50
short myShort = (short) (myInt / 2); // Casting short típusra
System.out.println(myShort); // Kimenet: 50
```

### Interaktív Feladat
**Feladat**: Hozz létre egy `short` változót, és oszd el egy `int` értékét 2-vel, majd rendelj hozzá az eredményt a `short` változóhoz casting segítségével. Írd ki az eredményt.

**Megoldás**:
```java
int myInt = 1000;
short myShort = (short) (myInt / 2);
System.out.println("Eredmény: " + myShort); // Kimenet: Eredmény: 500
```

**Átugrandó?** Ha már érted a típuskonverzió szükségességét és a casting szintaxisát, ezt a szekciót átugorhatod. Azonban a casting gyakran előjön valós projektekben (pl. adatbázisokból származó adatok kezelésekor), így érdemes gyakorolni.

## 5. Operátorok, Operandusok és Kifejezések

### Összefoglaló
Az operátorok speciális szimbólumok, amelyek műveleteket végeznek operandusokon (változók, literálok). A kifejezések operandusok és operátorok kombinációi, amelyek értéket adnak vissza.

- **Főbb operátorok**:
  - **Matematikai**: `+` (összeadás, String esetén konkatenáció), `-` (kivonás), `*` (szorzás), `/` (osztás), `%` (maradék).
  - **Rövidítő operátorok**:
    - `++` (növelés eggyel), `--` (csökkentés eggyel).
    - Összetett hozzárendelési operátorok: `+=`, `-=`, `*=`, `/=` (pl. `x += 5` ugyanaz, mint `x = x + 5`).
- **Megjegyzések**: Az operátorok viselkedése típusfüggő (pl. `char` esetén a `+` numerikus összeadást végez, String esetén konkatenációt).

### Példa
```java
int result = 10;
result += 5; // result most 15
result++; // result most 16
System.out.println(result % 3); // Kimenet: 1 (16 / 3 = 5, maradék 1)
String greeting = "Hello, " + "World!"; // Kimenet: Hello, World!
```

### Interaktív Feladat
**Feladat**: Írj egy programot, amely:
1. Inicializál egy `int result = 10` változót.
2. Használj összetett hozzárendelési operátort (`-=`) egy tetszőleges érték kivonására.
3. Írd ki az eredményt.

**Megoldás**:
```java
int result = 10;
result -= 3; // result most 7
System.out.println("Eredmény: " + result);
```

**Átugrandó?** Ha az alapvető matematikai operátorokat és a String konkatenációt már ismered, ezt a szekciót átugorhatod. Az összetett hozzárendelési operátorok azonban gyakran használatosak valós projektekben (pl. ciklusokban vagy állapotfrissítéseknél), így érdemes egy gyors pillantást vetni rájuk.

## 6. Tizedes Számok (Float és Double)

### Összefoglaló
A `float` és `double` típusok tizedes törtet tartalmazó számok tárolására szolgálnak. A `double` az alapértelmezett típus, mert pontosabb és nagyobb tartományt támogat.

- **float**: 32 bit, kisebb tartomány, `f` vagy `F` suffix szükséges (pl. `5.25f`).
- **double**: 64 bit, nagyobb tartomány, nincs szükség suffixre (pl. `10.5`).
- **Tudományos jelölés**: Pl. `5e1` = 50.0, `5E7` = 50,000,000.0.
- **Pontosság**: A `double` gyorsabb és pontosabb, a Java könyvtárak (pl. matematikai függvények) gyakran `double`-t használnak. A `float` és `double` nem alkalmas pontos számításokra (pl. pénzügyi alkalmazásokhoz), ehelyett a `BigDecimal` osztály ajánlott.

### Példa
```java
double myDouble = 10.5;
float myFloat = 5.25f;
System.out.println(myDouble * 2); // Kimenet: 21.0
System.out.println(myFloat / 2); // Kimenet: 2.625
```

### Interaktív Feladat
**Feladat**: Konvertálj fontot kilogrammá:
1. Hozz létre egy `double` változót a font érték tárolására (pl. `200.0`).
2. Számítsd ki a kilogramm értéket (1 font = 0.45359237 kg).
3. Írd ki az eredményt.

**Megoldás**:
```java
double pounds = 200.0;
double kilograms = pounds * 0.45359237;
System.out.println(pounds + " font = " + kilograms + " kg"); // Kimenet: 200.0 font = 90.718474 kg
```

**Átugrandó?** Ha már ismered a tizedes törtet tartalmazó típusokat és a tudományos jelölést, ezt átugorhatod. Azonban a `BigDecimal` használata fontos lehet pénzügyi alkalmazásokban, így érdemes később átnézni.

## 7. Karakter (char) és Logikai (boolean) Típusok

### Összefoglaló
- **char**: Egy karakter tárolására szolgál, 16 bit (Unicode támogatás). Három módon adható meg:
  - Literál: `'A'`
  - Unicode: `\u0041`
  - Decimális: `65`
- **boolean**: Csak `true` vagy `false` értéket tárol. Gyakran használják logikai feltételekhez, változónevekben az `is` prefix gyakori (pl. `isActive`).
- **String**: Nem primitív típus, de gyakran használják, mint egy "9. primitív típust". Immutable (nem módosítható), a `+` operátor konkatenációra szolgál. A `StringBuilder` módosítható alternatíva.

### Példa
```java
char myChar = 'D';
char myUnicodeChar = '\u0044';
char myDecimalChar = 68;
System.out.println("Karakterek: " + myChar + ", " + myUnicodeChar + ", " + myDecimalChar); // Kimenet: D, D, D
boolean isActive = true;
System.out.println("Aktív? " + isActive); // Kimenet: Aktív? true
String greeting = "Hello";
greeting = greeting + " World"; // Új String jön létre
System.out.println(greeting); // Kimenet: Hello World
```

### Interaktív Feladat
**Feladat**: Hozz létre három `char` változót, amelyek a kérdőjel (`?`) karaktert tárolják különböző módokon (literál, Unicode, decimális). Írd ki őket egy sorban.

**Megoldás**:
```java
char mySimpleChar = '?';
char myUnicodeChar = '\u003F';
char myDecimalChar = 63;
System.out.println("My values are: " + mySimpleChar + ", " + myUnicodeChar + ", " + myDecimalChar); // Kimenet: My values are: ?, ?, ?
```

**Átugrandó?** Ha a `char` és `boolean` típusokkal már tisztában vagy, ezt a szekciót átugorhatod. A `String` immutable tulajdonsága és a `StringBuilder` azonban fontos a hatékony kódolás szempontjából (pl. nagy szövegek kezelésekor).

## 8. JShell és Több Soros Kód Végrehajtása

### Összefoglaló
A JShell egy interaktív eszköz a Java kód tesztelésére. Több soros kód futtatásához használhatsz:
- Egy sorban több utasítást pontosvesszővel (`;`).
- Több sort `{}` kapcsos zárójelek között.

### Példa
```java
{
    int x = 5;
    x += 10;
    System.out.println(x); // Kimenet: 15
}
```

**Átugrandó?** Ha már használtál JShell-t vagy más IDE-t, ezt a szekciót átugorhatod, de a kapcsos zárójelek használata később fontos lehet ciklusokban és metódusokban.

## 9. Munka Világában Való Alkalmazás
A "First Steps" szekció alapvető, de fontos fogalmakat fed le, amelyek a Java programozás alapjait képezik. Ezek a munkában a következőképpen hasznosulnak:
- **JShell**: Gyors prototípusok készítésére és hibakeresésre használható, különösen API-k vagy logikai folyamatok tesztelésekor.
- **Változók és Kulcsszavak**: A pontos változókezelés és a típusbiztonság alapvető a hibamentes kód írásához, például backend fejlesztésnél vagy adatfeldolgozásnál.
- **Adattípusok**: A megfelelő típus kiválasztása (pl. `int` vs. `long`, `double` vs. `BigDecimal`) kritikus adatbázisok, pénzügyi rendszerek vagy nagy adathalmazok kezelésekor.
- **Casting**: Adatbázisokból vagy külső rendszerekből származó adatok típuskonverziója gyakori (pl. JSON adatok kezelésekor).
- **Operátorok**: Gyakran használatosak ciklusokban, feltételekben és adatfeldolgozásban (pl. API-k, adatvalidáció).
- **String**: Webszerverek, API-válaszok és naplózás során kulcsfontosságú.

### Interaktív Gyakorlat a Munka Világához
**Feladat**: Írj egy programot, amely egy dolgozó bérének kiszámítását szimulálja:
1. Hozz létre egy `double` változót az órabér (`hourlyRate`) és az órák száma (`hoursWorked`) tárolására.
2. Számítsd ki a teljes bért (`totalSalary`) a `*= 1.5` operátor használatával, ha az órák száma meghaladja a 40-et (túlóra szorzó).
3. Írd ki az eredményt egy String konkatenációval.

**Megoldás**:
```java
double hourlyRate = 15.0;
double hoursWorked = 45.0;
double totalSalary = hoursWorked > 40 ? (40 * hourlyRate + (hoursWorked - 40) * hourlyRate * 1.5) : hoursWorked * hourlyRate;
System.out.println("A dolgozó bére: " + totalSalary + " USD"); // Kimenet: A dolgozó bére: 712.5 USD
```

**Alternatív Gyakorlat**: Írj egy programot, amely egy termék árát tárolja `double` típusú változóban, majd csökkenti az árát 10%-kal egy összetett hozzárendelési operátor (`*=`) segítségével. Használj castingot, ha szükséges, és írd ki az új árat.

**Megoldás**:
```java
double originalPrice = 99.99;
originalPrice *= 0.9; // 10% kedvezmény
System.out.println("Kedvezményes ár: " + originalPrice + " USD"); // Kimenet: Kedvezményes ár: 89.991 USD
```

## Összegzés és Ajánlás
- **Átugorható részek**: Ha már ismered a JShell-t, a változók deklarálását, a primitív típusokat, az alapvető operátorokat, a String konkatenációt és a típuskonverziót, a "First Steps" szekció nagy részét átugorhatod. Érdemes azonban átnézni a következőket:
  - **Overflow/underflow** és **wrapper osztályok**, mert ezek gyakran előjönnek nagy adathalmazok kezelésénél.
  - **Casting**, mert adatbázisok vagy külső rendszerek adataival való munka során gyakori.
  - **BigDecimal**, ha pénzügyi alkalmazásokkal foglalkozol.
  - **String immutable tulajdonsága** és a `StringBuilder`, mert nagy szövegek kezelésekor hatékonyabb kódot írhat.
- **Haladóbb témákra való felkészülés**: A diák alapján a kurzus következő részei valószínűleg az objektumorientált programozással (OOP), ciklusokkal, metódusokkal, kollekciókkal és haladóbb eszközökkel (pl. JavaFX, Spring) foglalkoznak, amelyek kulcsfontosságúak a munkában (pl. webalkalmazások, adatfeldolgozás).

**Tipp**: Használj IntelliJ IDEA-t a kódolás gyakorlására, és próbálj meg kisebb projekteket (pl. egyszerű számológép, To-Do app) készíteni a tanultak alkalmazására. Ez segíti az alapok megszilárdítását és a haladó témákra való felkészülést.