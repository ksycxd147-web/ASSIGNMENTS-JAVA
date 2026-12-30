package Assignment2;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class QueueTasks {

    // Question 3: Write a function to reverse the order of elements in a queue.
    public static void reverseQueue(Queue<Integer> queue) {
        Stack<Integer> stack = new Stack<>();
        while (!queue.isEmpty()) {
            stack.push(queue.poll());
        }
        while (!stack.isEmpty()) {
            queue.offer(stack.pop());
        }
    }

    // Question 5: Write a function to merge two sorted queues into a single sorted queue.
    public static Queue<Integer> mergeSortedQueues(Queue<Integer> q1, Queue<Integer> q2) {
        Queue<Integer> merged = new LinkedList<>();

        while (!q1.isEmpty() && !q2.isEmpty()) {
            if (q1.peek() <= q2.peek()) {
                merged.offer(q1.poll());
            } else {
                merged.offer(q2.poll());
            }
        }

        while (!q1.isEmpty()) {
            merged.offer(q1.poll());
        }
        while (!q2.isEmpty()) {
            merged.offer(q2.poll());
        }

        return merged;
    }

    public static void main(String[] args) {
        // Q3
        Queue<Integer> q = new LinkedList<>();
        q.offer(10);
        q.offer(20);
        q.offer(30);
        q.offer(40);
        reverseQueue(q);
        System.out.println("Q3 Reversed Queue: " + q);

        // Q5
        Queue<Integer> q1 = new LinkedList<>();
        q1.offer(1);
        q1.offer(4);
        q1.offer(7);

        Queue<Integer> q2 = new LinkedList<>();
        q2.offer(2);
        q2.offer(3);
        q2.offer(8);
        q2.offer(10);

        System.out.println("Q5 Merged Sorted Queue: " + mergeSortedQueues(q1, q2));
    }
}