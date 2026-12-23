package de.timo.p.p7;

import java.util.Arrays;

public class P2_main {
    public static void main (String[] args) {
        // TEST System.out.println(res(0) + ", " + res(1) + ", " + res(2) + ", " + res(3) + ", " + res(4) + ", " + res(5));

        // int[] bin = {1,0,1,1,0,1,0}; // 90 in Dezimalzahl
        int[] bin = {1, 0, 0, 0, 0};
        System.out.print(Arrays.toString(bin) + " -> " + toDezi(toRArray(toRString(bin))));
        System.out.println("\nUmwandlungen: " + toRString(bin) + " <- In beide Richtungen -> " + Arrays.toString(toRArray(toRString(bin))));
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

    public static int[] toRArray(String binCode) {
        int[] a = new int[binCode.length()];
        for (int i = 0; i < binCode.length(); i++) {
            a[i] = Integer.parseInt(binCode.substring(i, i+1));
        }
        return a;
    }

    public static String toRString(int[] array) {
        String a = "";
        for (int i = 0; i < array.length; i++) {
            a += array[i];
        }
        return a;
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
