package p3;

import java.util.Arrays;

public class P3_main {
    public static void main(String[] args) {
        System.out.println(methode2(new int[] {-1, -2, -3}));
    }

    public static int methode(int[] a) {
        int max = -1;
        int k = a.length - 1;
        for (int i = 0; i < k; i++) {
            for (int j = 0; j < k; j++) {
                if (a[j] > a[i]) {
                    max = a[j];
                }
            }
        }
        return max;
    }


    public static int methode2(int[] a) {
        if (a == null || a.length < 1) {
            return -1;
        }

        int[] kopie = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            kopie[i] = Math.abs(a[i]);
        }

        Arrays.sort(kopie);

        int k = kopie.length-1;

        while (k > 0 && kopie[k] == kopie[k-1]) {
            k--;
        }

        if (k < 1) {
            return -1;
        }

        int secMax = kopie[k-1];

        int rueckgabeWert = 0;

        for (int originalWert : a) {
            if (Math.abs(originalWert) == secMax) {
                
                if (originalWert >= 0) {
                    return originalWert;
                } else {
                    rueckgabeWert = originalWert;
                }
            }
        }
        return rueckgabeWert;
    }
}