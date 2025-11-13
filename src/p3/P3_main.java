package p3;
public class P3_main {
    public static void main(String[] args) {
        boolean x = true;
        boolean y = true;

        if (!(x!=y && x==y)) {
            System.out.println("Aufgabe a) : true (immer)");
        }
        if (x || true) {
            System.out.println("Aufgabe b) : true (immer)");
        }
        if (x && false) {
            System.out.println();
        }
        else{
            System.out.println("Aufgabe c) : false (immer)");
        }
        if ((x&&!y) || !x) {
            System.out.println("AUfgabe d) : true");
        }
        else{
            System.out.println("AUfgabe d) : false");
        }
    }
}
