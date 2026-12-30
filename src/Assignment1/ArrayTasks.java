package Assignment1;

import java.util.Arrays;

public class ArrayTasks {

    // Question 1: Write a program to clone an array
    public static int[] cloneArray(int[] arr) {
        int[] clone = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            clone[i] = arr[i];
        }
        return clone;
    }

    // Question 3: Write a program in Java to remove a specific element from an array
    public static int[] removeElement(int[] arr, int target) {
        int index = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                index = i;
                break;
            }
        }
        if (index == -1) return arr;

        int[] newArr = new int[arr.length - 1];
        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i != index) {
                newArr[j++] = arr[i];
            }
        }
        return newArr;
    }

    public static void main(String[] args) {
        int[] original = {10, 20, 30, 40};

        // Q1
        System.out.println("Q1 Cloned Array: " + Arrays.toString(cloneArray(original)));

        // Q3
        System.out.println("Q3 Remove 30: " + Arrays.toString(removeElement(original, 30)));
    }
}