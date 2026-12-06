package io.github.christyjohn.dsa.arrays.fundamentals.implementation;

import java.util.Arrays;

/**
 * A fast dynamic array implementation for primitive ints, avoiding the boxing overhead of
 * ArrayList&lt;Integer&gt;.
 *
 * @author Christy John, christyjohn.crz@gmail.com
 */
public class DynamicIntArray {

    // default size is 8. instead of writing '8', bitwise operator is used to
    // suggest it is a power of 2 (2 raised to power 3)
    private static final int DEFAULT_CAP =  1 << 3;

    private int[] arr;
    private int len = 0;
    private int capacity = 0;

    // Initialize the array with a default capacity
    public DynamicIntArray() {
        this(DEFAULT_CAP);
    }

    // Initialize the array with a certain capacity
    public DynamicIntArray(int capacity) {
        if (capacity < 0)
            throw new IllegalArgumentException("Illegal capcity: " + capacity);

        this.capacity = capacity;
        arr = new int[capacity];
    }

    // Returns the size of the array
    public int size() {
        return len;
    }

    // Returns true/false on whether the array is empty
    public boolean isEmpty() {
        return len == 0;
    }

    // Return the item at index
    public int get(int index) {
        if(index < 0 || index >= len) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }
        return arr[index];
    }

    // Set the value at the index
    public void set(int index, int value) {
        if (index < 0 || index >= len) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }
        arr[index] = value;
    }

    // Add an element to this dynamic array
    public void add(int value) {
        if (len == capacity) {
            if (capacity == 0) {
                capacity = 1;
            } else {
                capacity *= 2;
            }
        }
        arr = Arrays.copyOf(arr, capacity);
        arr[len++] = value;
    }

    // Removes the element at the specified index in this list.
    // If possible, avoid calling this method as it takes O(n) time
    // to remove an element (since you have to shift elements).
    public void removeAt(int rm_index) {
        if (rm_index < 0 || rm_index >= len) {
            throw new IndexOutOfBoundsException("Index: " + rm_index);
        }

        for(int i =  rm_index; i < len - 1; i++) {
            arr[i] = arr[i + 1];
        }
        --len;
    }

    // Search and remove an element if it is found in the array
    // If possible, avoid calling this method as it takes O(n) time
    public boolean remove(int value) {
        for(int i = 0; i <= len; i++) {
            if (arr[i] == value) {
                removeAt(i);
                return true;
            }
        }
        return false;
    }


    // Print the array
    @Override
    public String toString() {
        if (len == 0) {
            return "[]";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("[");

        for (int i = 0; i < len-1; i++) {
            sb.append(arr[i]).append(", ");
        }

        sb.append(arr[len-1]).append("]");

        return sb.toString();
    }

    // Reverse the contents of this array
    public void reverse() {
        for (int i = 0; i < len / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[len - (i + 1)];
            arr[len - (i + 1)] = temp;
        }
    }

    public static void main(String[] args) {
        DynamicIntArray arr = new DynamicIntArray(3);

        System.out.println("Capacity of the initial array: " + arr.capacity);
        System.out.println("Length of the initial array: " + arr.len);

        System.out.println("Adding values [3, 7, 6, -2, 3, -13] to the array");
        arr.add(3);
        arr.add(7);
        arr.add(6);
        arr.add(-2);
        arr.add(3);
        arr.add(13);
        arr.add(45);

        System.out.println("The resulting array: " +arr);
        System.out.println("Capacity of the resulting array: " + arr.capacity);
        System.out.println("Length of the resulting array: " + arr.len);

        System.out.println("Setting 24 at index 1");
        arr.set(1,24);
        System.out.println("The resulting array: " + arr);

        System.out.println("Removing value at index 2");
        arr.removeAt(2);
        System.out.println("The resulting array: " + arr);
        System.out.println("Length of the current array: " + arr.len);

        int elem = -2;
        System.out.println("Removing value -2");
        boolean removed = arr.remove(elem);
        System.out.print(elem + " is removed? " + removed + ", ");
        System.out.println("The array: " + arr);
        System.out.println("Length of the array: " + arr.len);

        arr.reverse();
        System.out.println("The reversed array: " + arr);
    }
}


