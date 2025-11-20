package BIBLIOTECA.Ivan;

public class MCM {
    static void main(String[] args) {
        a();
    }
    static void a() {
        //System.out.println("Numerin esta en a" );
        //b(5);
        System.out.println(b(5));


    }
    static int b(int x){
        //System.out.println("Numerin esta en b " + --x);
        --x;
        return c(x);
    }
    static int c(int y){
        //System.out.println("Numerin esta en c " + --y);
        --y;
        return y;
    }
}
