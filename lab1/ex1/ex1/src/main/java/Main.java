import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {

    private int n7;

    public static void main(String[] args) {
//        System.out.println("Hello, World!");

        //tipuri de variabile
        //primitive type
        //int, char, bool, byte, short, long, float, double

        //wrapper class
        //Integer, Character, Boolean, Byte, Short, Long, Float, Double

        int n1 = 10;
        Integer n2 = 40;
        Integer n3 = 30;

//        System.out.println("Comp result: " + n3.compareTo(n2));

        // int, short, byte long -> lucru cu numere intregi;
        // float, double -> lucru cu numere zecimale;
        // char -> lucru cu caractere;
        // boolean -> lucru cu valori de adevar(true/false);

        String str = "Hello, World!"; // clasa imutabila;

        var n4 = 10;
        var n5 = "abc";

//        var list = new ArrayList<Integer>();
//        list.add("sdada");
//        list.add(10);

        float f1 = 10.5F;
        Float f = 10.5F;

        int a1 = 5;
        Integer a2 = 10;
        a1 = a2; //unboxing
        a2 = a1; //autoboxing

//        System.out.println(Integer.parseInt("4"));

        //instructiuni de control:
        //switch-> instructiune ce difera de alte limbaje;


        //operator ternar sau operator Elvis
        int n6 = (a1 > 0) ? a1 : -a1;


        int [] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        //enhanced for loop
//        for(int i = 0; i < arr1.length; i++) {
//            System.out.println(arr1[i]);
//        }

        for(int el : arr1) {
            if(el % 2 == 0) {
                System.out.println(el*el);
            }
        }


        Arrays.stream(arr1)
                .filter(e -> e % 2 == 0)
                .map(e -> e*e)
                .forEach(System.out::println);


//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter a number: ");
//        int n = sc.nextInt();
//        System.out.println("Result: " + n);
//        System.out.println("Enter a number: ");

        try {
            Scanner sc1 = new Scanner(new File("C:\\Users\\cbadea\\OneDrive - ENDAVA\\EnDev\\Desktop\\pao-2026-241\\ex1\\untitled\\src\\main\\java\\util\\data.txt"));
                while(sc1.hasNextLine()) {
                    String line = sc1.nextLine();
                    System.out.println(line);
                }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        //arrays: au dimensiunea fixa;
        int [] arr2 = {1, 2, 3, 4, 5};
        int [] arr3 = new int[5];
        System.out.println(arr3[6]);


    }


    private static int f1(int a) {
        if(a > 0) {
            return a;
        } else {
            return -a;
        }
    }
}