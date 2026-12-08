package _05_Stack.PracticeProblems;

import java.util.Stack;

public class SortStack {

    // Pop the top, sort the rest, then insert the popped element in the right place
    static void sortStack(Stack<Integer> s) {
        if (s.isEmpty()) return;               // base case

        int top = s.pop();
        sortStack(s);
        insertSorted(s, top);
    }

    // Insert x so that the stack stays sorted (largest on top)
    static void insertSorted(Stack<Integer> s, int x) {
        if (s.isEmpty() || s.peek() <= x) {    // base case
            s.push(x);
            return;
        }
        int temp = s.pop();
        insertSorted(s, x);
        s.push(temp);
    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(30);
        s.push(-5);
        s.push(18);
        s.push(14);
        s.push(-3);

        System.out.println("Before: " + s);
        sortStack(s);
        System.out.println("After : " + s);   // [-5, -3, 14, 18, 30]
    }
}