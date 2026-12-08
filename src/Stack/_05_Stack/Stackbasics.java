package _05_Stack;

import java.util.Stack;

public class Stackbasics {

    public static void main(String[] args) {

        Stack<Integer> s = new Stack<>();

        s.push(10);
        s.push(20);

        int n = 5;

        for (int i : s) {
            System.out.println(i);

        }
    }
}