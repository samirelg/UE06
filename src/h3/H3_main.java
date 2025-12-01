package h3;

import java.util.Arrays;


public class H3_main {
    public static void main(String[] args) {
        System.out.println(compareArraysVal(new int[] {1, 2, 3}, new int[] {1, 2, 3} ));
        
    }

    public static boolean compareArraysVal(int[]a, int []b) {
        if (a.length != b.length) {
            return false;
        }

        Arrays.sort(a);
        Arrays.sort(b);

        for (int i = 0; i < a.length; i++) {

            if (a[i] != b[i]) {
                return false;
            }
        }
        
    return true;
    }
}

