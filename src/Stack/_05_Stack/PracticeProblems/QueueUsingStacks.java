package _05_Stack.PracticeProblems;

import java.util.Stack;

public class QueueUsingStacks {

    private final Stack<Integer> inStack = new Stack<>();   // used for enqueue
    private final Stack<Integer> outStack = new Stack<>();  // used for dequeue

    public void enqueue(int x) {
        inStack.push(x);
    }

    public int dequeue() {
        if (isEmpty()) throw new RuntimeException("Queue Underflow");
        transfer();
        return outStack.pop();
    }

    public int peek() {
        if (isEmpty()) throw new RuntimeException("Queue is empty");
        transfer();
        return outStack.peek();
    }

    // Move elements only when outStack is empty (keeps amortized O(1))
    private void transfer() {
        if (outStack.isEmpty()) {
            while (!inStack.isEmpty()) {
                outStack.push(inStack.pop());
            }
        }
    }

    public boolean isEmpty() {
        return inStack.isEmpty() && outStack.isEmpty();
    }

    public static void main(String[] args) {
        QueueUsingStacks q = new QueueUsingStacks();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println(q.dequeue()); // 10
        System.out.println(q.peek());    // 20
        q.enqueue(40);
        System.out.println(q.dequeue()); // 20
        System.out.println(q.dequeue()); // 30
        System.out.println(q.dequeue()); // 40
    }
}
