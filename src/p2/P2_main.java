package p2;

import java.util.Set;
import java.util.HashSet;

public class P2_main {
    public static void main(String[] args) {
        System.out.println(pairwiseDifferent(new int[] {1, 2, 3, 4, 4}));
    }

    public static boolean pairwiseDifferent(int[] someNumbers) {
        Set<Integer> uniqueCheck = new HashSet<>();

        for (int number  : someNumbers) {

            if ( ! (uniqueCheck.add(number)) ) {
                return false;
            }
        }
        return true;

    }

}
