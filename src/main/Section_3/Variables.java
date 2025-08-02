package main.Section_3;

public class Variables {
    public static void variablesDescription() {
        System.out.println("Változók és típusok:");

        System.out.println("Egész típusok:");
        System.out.println("byte - 8 bit - -128-tól 127-ig\n\t- pl. 45, -120");
        System.out.println("short - 16 bit - -32768-tól 32767-ig\n\t- pl. 27354, -12455");
        System.out.println("int - 32 bit - -2,147,483,648-tól 2,147,483,647-ig\n\t- pl. 1521212312, -34713616 - alapértelmezett");
        System.out.println("long - 64 bit - -9,223,372,036,854,775,808-tól 9,223,372,036,854,775,807-ig\n\t- pl. 6,223,376,854,775,808, -2,981,372,854,775,808");
        System.out.println("");

        System.out.println("Lebegőpontos típusok:");
        System.out.println("float - 32 bit - 1.4E-45-től 3.4E38-ig\n\t- pl. 3456.923576, -136998.1243136 - kevésbé pontos mint a double");
        System.out.println("double - 64 bit - 4.9E-324-től 1.797E308-ig\n\t- pl. 37581451458548.34575474425, -12435124.3146136 - alapértelmezett");
        System.out.println("");

        System.out.println("Karakter és logikai típus:");
        System.out.println("char - 16 bit - egy karakter tárolására szolgál\n\t- pl. 'A' vagy (backslash)u0041 vagy 65 (decimális alak)");
        System.out.println("boolean - true vagy false értéket vehet fel");
        System.out.println("");

        System.out.println("Wrapper osztályok:");
        System.out.println("Minden primitív típushoz tartozik egy osztály, amelyek extra funkcionalitást biztosítanak.\n\t- pl. int -> Integer -> MIN_VALUE/MAX_VALUE, char -> Character");
        System.out.println("");

        System.out.println("Egyéb megjegyzés:");
        System.out.println("Az '_' jel használható literálok  olvashatóságának javítására.\n\t- pl. 1_000_000 (egy millió)");
        System.out.println("Java-ban létezik overflow vagyis túlcsordulás, azaz amikor valamelyik határt eléri a szám, akkor átvált.\n\t- pl. 2,147,483,648 int típus esetén -> -2,147,483,648");
        System.out.println("");
    }

    public static void variablesPractice() {
        int myIntegerNumber = 140;
        long myLongNumber = 1_234_567_890L;
        double myDoubleNumber = 1.445;
        float myFloatNumber = 3.14f;
        char myCharacter = 'A';
        boolean myBoolean = true;

        System.out.printf("Integer number is %d, Long number is %d, Double number is %.3f, Float number is %.2f, Character is %c, Boolean value is %b\n",  myIntegerNumber, myLongNumber, myDoubleNumber, myFloatNumber, myCharacter, myBoolean);
        System.out.printf("The maximum integer number is %d. This was written with a wrapper class.", Integer.MAX_VALUE);
    }
}
