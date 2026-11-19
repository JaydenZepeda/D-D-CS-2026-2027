import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RecursionTester {
    public static void main(String[] args) {
        ListNode d = new ListNode("d", null);
        ListNode c = new ListNode("c", d);
        ListNode b = new ListNode("b", c);
        ListNode a = new ListNode("a", b);

        Recursion.printListInReverse(null);
        Recursion.printListInReverse(d);
        Recursion.printListInReverse(a);

        String[][] grid = new String[5][5];
        for (int i = 0; i < 5; i++) {
            for (int index = 0; index < 5; index++) {
                grid[i][index] = i + ", " + index;
            }
        }
        grid[3][3] = "vaccinated";

        Recursion.infect(grid, 2, 3);
        for (int r = 0; r < 5; r++) {
            for (int col = 0; col < 5; col++) {
                System.out.println(grid[r][col]);
            }
        }

        System.out.println(Recursion.countNonConsecutiveSubsets(1));
        System.out.println(Recursion.countNonConsecutiveSubsets(6)); // 21
        System.out.println(Recursion.countWaysToJumpUpStairs(5)); // 13
        System.out.println(Recursion.countWaysToJumpUpStairs(1)); // 1
        System.out.println(Recursion.countWaysToJumpUpStairs(2)); // 2
        System.out.println(Recursion.countWaysToJumpUpStairs(3)); // 4

        Recursion.printSubsets("a");
        Recursion.printSubsets("barn");
        Recursion.printPermutations("a");
        Recursion.printPermutations("abc");
        Recursion.solveHanoi(3);
        Recursion.solveHanoi(1);

        int[] times = new int[] { 0, 4, 8, 10, 13 };
        int[] points = new int[] { 10, 14, 17, 4, 8 };
        System.out.println(Recursion.scavHunt(times, points)); // 35
        int[] oneTime = new int[] { 0 };
        int[] onePoint = new int[] { 10 };
        System.out.println(Recursion.scavHunt(oneTime, onePoint));

        int[] unsortedMerge = { 7, 2, 1, 6, 8, 5, 3, 4 };
        Recursion.mergeSort(unsortedMerge);
        System.out.println(Arrays.toString(unsortedMerge));

        int[] unsortedQuick = { 7, 2, 1, 6, 8, 5, 3, 4 };
        Recursion.quickSort(unsortedQuick);
        System.out.println(Arrays.toString(unsortedQuick));

        int[] one = { 1 };
        Recursion.mergeSort(one);
        System.out.println(Arrays.toString(one));
        Recursion.quickSort(one);
        System.out.println(Arrays.toString(one));
    }
}
