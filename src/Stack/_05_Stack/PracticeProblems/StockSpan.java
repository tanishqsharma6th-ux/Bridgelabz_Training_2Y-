package _05_Stack.PracticeProblems;

import java.util.Arrays;
import java.util.Stack;

public class StockSpan {

    static int[] calculateSpan(int[] price) {
        int n = price.length;
        int[] span = new int[n];
        Stack<Integer> stack = new Stack<>();   // stores indices

        for (int i = 0; i < n; i++) {
            // Remove days whose price is <= today's price
            while (!stack.isEmpty() && price[stack.peek()] <= price[i]) {
                stack.pop();
            }
            // If stack is empty, today's price is the highest so far
            span[i] = stack.isEmpty() ? i + 1 : i - stack.peek();
            stack.push(i);
        }
        return span;
    }

    public static void main(String[] args) {
        int[] price = {100, 80, 60, 70, 60, 75, 85};
        System.out.println(Arrays.toString(calculateSpan(price)));
        // [1, 1, 1, 2, 1, 4, 6]
    }
}