//Array

public class Main {
    public static void main(String[] args) {

        int[] zahlen = {5, 10, 15, 20};

        for (int i = 0; i < zahlen.length; i++) {
            System.out.println(zahlen[i]);
        }
    }
//Arraylist

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<String> namen = new ArrayList<>();

        namen.add("Ali");
        namen.add("Zeyna");
        namen.add("Lorena");

        for (int i = 0; i < namen.size(); i++) {
            System.out.println(namen.get(i));
        }
    }
}
