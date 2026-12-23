package de.timo.p.p7;

import java.util.Arrays;

public class P2_main {
    public static void main (String[] args) {
        // TEST System.out.println(res(0) + ", " + res(1) + ", " + res(2) + ", " + res(3) + ", " + res(4) + ", " + res(5));

        // int[] bin = {1,0,1,1,0,1,0}; // 90 in Dezimalzahl
        int[] bin = {1, 0, 0, 0, 0};
        System.out.print(Arrays.toString(bin) + " -> " + toDezi(bin));
    }

    public static int toDezi(int[] array) {
        int ergebnis = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[(array.length-1)-i] == 1) {
                ergebnis = (int) (ergebnis + Math.pow(2, i));
            }
        }
        return ergebnis;
    }

    public static int res(int pot) {
        int a = 1;
        int b = 2;
        for (int i = 0; i < pot; i++) {
            a = a * b;
        }
        return a;
    }
}
