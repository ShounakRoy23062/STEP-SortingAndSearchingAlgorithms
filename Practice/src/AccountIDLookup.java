import java.util.Arrays;

public class AccountIDLookup {

    public static int linearFirst(String[] arr, String target) {
        int comparisons = 0;
        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i].equals(target)) {
                System.out.println("Linear first index: " + i + " (" + comparisons + " comparisons)");
                return i;
            }
        }
        System.out.println("Linear first index: -1 (" + comparisons + " comparisons)");
        return -1;
    }

    public static int linearLast(String[] arr, String target) {
        int comparisons = 0;
        for (int i = arr.length - 1; i >= 0; i--) {
            comparisons++;
            if (arr[i].equals(target)) {
                System.out.println("Linear last index: " + i + " (" + comparisons + " comparisons)");
                return i;
            }
        }
        System.out.println("Linear last index: -1 (" + comparisons + " comparisons)");
        return -1;
    }

    public static int binarySearch(String[] arr, String target) {
        int low = 0, high = arr.length - 1;
        int comparisons = 0;

        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;
            int cmp = arr[mid].compareTo(target);

            if (cmp == 0) {
                System.out.println("Binary index: " + mid + " (" + comparisons + " comparisons)");
                return mid;
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Binary index: -1 (" + comparisons + " comparisons)");
        return -1;
    }

    public static int countOccurrences(String[] arr, String target) {
        int count = 0;
        for (String s : arr) {
            if (s.equals(target)) count++;
        }
        return count;
    }

    public static void main(String[] args) {
        String[] logs = {"accB", "accA", "accB", "accC"};

        linearFirst(logs, "accB");
        linearLast(logs, "accB");

        Arrays.sort(logs);

        System.out.println("Sorted logs: " + Arrays.toString(logs));

        int idx = binarySearch(logs, "accB");
        int count = countOccurrences(logs, "accB");

        System.out.println("Count of accB: " + count);
    }
}