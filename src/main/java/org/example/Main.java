package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println(a()+b());
    }

    private static String b() {
        return "world!";
    }

    public static String  a() {return "salem! ";}

}