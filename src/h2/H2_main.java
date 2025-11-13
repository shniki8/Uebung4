package h2;
public class H2_main {
public static void main(String[] args) {
boolean x = true;
boolean y = false;
boolean a = true,b = false,c=true;
int input = 10;



switch (input) {
    case 10:
        x = true;
        y = false;
        break;
    case 11:
        x = true;
        y = true;
        break;
    case 1:
        y = true;
        x = false;
        break;
    default:
        x = false;
        y = false;
        break;
}



if (x && y) {
    a = true;
}
else{
    a = false;
}
if (x || (x!=y)) {
    b = true;
}
else{ 
    b = false;
}
if (!y) {
    c = true;
}
else{
    c = false;
}
System.out.println("x: " + x + " y: " + y + " a: " + a + " b: " + b + " c: " + c);
}}
