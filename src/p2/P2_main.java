package p2;
public class P2_main {

    public static void main(String[] args) {
        int a = 3, b = 5, c = 6;
        int intResult;
        double x = 1.5, y = 2.3;
        double doubleResult;
        int test = 0;
        double test2 = x + y * b;
        /*Aufgabe:
         * (a) intResult = c - a * 3;
         * = 6-9 = -3 (int) -> Punkt vor Strich
         * (b) intResult = c / b;
         * = 5/6 = 1 (int) Rest 1 => 1 -> Ganzzahlteilung, Rest fällt weg
         * (c) intResult = a + b / c; 
         * = (b/c)+a = 0+a = a = 3 -> Punkt vor Strich
         * (d) doubleResult = c / b; 
         * = 1,0 (int) -> einfache Divison mit integern gibt ein Ergebnis vom Typ int
         * (e) doubleResult = c + a / b; 
         * = 0,6 + 6 = 6,6 (double) -> Punkt vor Strich
         * (f) doubleResult = x + y * b;
         * = 11,5 + 1,5 = 13 (double)  -> Punkt vor Strich
         *Alle ohne Fehler moeglich.
         *
         */
        //System.out.println("i: "+ test + " d: " + test2);
        intResult = c-a*3;
        System.out.println("a: " + intResult);
        intResult = c / b;
        System.out.println("b: " + intResult);
        intResult = a + b / c; 
        System.out.println("c: " + intResult);
        doubleResult = c / b;
        doubleResult = (double)c / b;
        System.out.println("d: " + doubleResult);
        doubleResult = c + a / b;   
        System.out.println("e: " + doubleResult);
        doubleResult = x + y * b;
        System.out.println("f: " + doubleResult);

    }
}
