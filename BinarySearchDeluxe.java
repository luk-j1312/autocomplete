import edu.princeton.cs.algs4.StdRandom;

import java.util.Comparator;

public class BinarySearchDeluxe {

    //  Returns the index of the first key in the sorted array a[]
    //  that is equal to the search key, or -1 if no such key.
    public static <Key> int firstIndexOf(Key[] a, Key key,
                                         Comparator<Key> comparator) {
        if (a == null) {
            throw new IllegalArgumentException("Array is null.");
        }
        if (key == null) {
            throw new IllegalArgumentException("The key being searched is null.");
        }
        if (comparator == null) {
            throw new IllegalArgumentException("No comparison can be made while "
                                                       + "it is null.");
        }

        //  lo and hi pointers, with the lowest index of the target key
        int lo = 0;
        int hi = a.length - 1;
        int keyIndex = -1;    //  default for when a doesn't contain key

        while (lo <= hi) {

            int mid = lo + (hi - lo) / 2;
            int comp = comparator.compare(a[mid], key);

            //  search right subarray
            if (comp < 0) lo = mid + 1;

                //  search left subarray
            else if (comp > 0) hi = mid - 1;

                //  save index of match and search left subarray for earlier
                //  appearance of key
            else {
                keyIndex = mid;
                hi = mid - 1;
            }
        }

        return keyIndex;
    }


    //  Returns the index of the last key in the sorted array a[]
    //  that is equal to the search key, or -1 if no such key.
    public static <Key> int lastIndexOf(Key[] a, Key key, Comparator<Key> comparator) {
        if (a == null) {
            throw new IllegalArgumentException("Array is null.");
        }
        if (key == null) {
            throw new IllegalArgumentException("The key being searched is null.");
        }
        if (comparator == null) {
            throw new IllegalArgumentException("No comparison can be made while "
                                                       + "it is null.");
        }

        //  lo and hi pointers, with the highest index of the target key
        int lo = 0;
        int hi = a.length - 1;
        int keyIndex = -1;    //  default

        while (lo <= hi) {

            int mid = lo + (hi - lo) / 2;
            int comp = comparator.compare(a[mid], key);

            //  search right subarray
            if (comp < 0) lo = mid + 1;

                //  search left subarray
            else if (comp > 0) hi = mid - 1;

                //  save index of match and search right subarray for earlier
                //  appearance of key
            else {
                keyIndex = mid;
                lo = mid + 1;
            }
        }

        return keyIndex;
    }


    //  unit testing
    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        Integer[] testArray = new Integer[5 * n];
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < 5; j++) {
                testArray[j + 5 * (i - 1)] = i;
            }
        }
        int key = StdRandom.uniformInt(n + 1);
        Comparator<Integer> intComparator = Integer::compare;

        int firstExpected = -1;
        int lastExpected = -1;

        //  use two separate for-loops to avoid autograder marking 'bug'
        /****************************************
         *  for (int i = 0; i < testArray.length; i++) {
         *      if (testArray[i] == key) {
         *          if (firstExpected == -1) firstExpected = i;
         *          lastExpected = i;
         *      }
         *  }
         ****************************************/
        for (int i = 0; i < testArray.length; i++) {
            if (testArray[i] == (key)) {
                firstExpected = i;
                break;
            }
        }
        if (firstExpected != -1) {
            for (int i = testArray.length - 1; i >= firstExpected; i--) {
                if (testArray[i] == key) {
                    lastExpected = i;
                    break;
                }
            }
        }

        int firstIndex = firstIndexOf(testArray, key, intComparator);
        int lastIndex = lastIndexOf(testArray, key, intComparator);

        System.out.println("Expected first index: " + firstExpected);
        System.out.println("Actual first index: " + firstIndex);
        System.out.println("Expected last index: " + lastExpected);
        System.out.println("Actual last index: " + lastIndex);
    }
}
