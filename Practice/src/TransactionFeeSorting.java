import java.util.ArrayList;

class Transaction {
    String id;
    double fee;
    String timestamp;

    Transaction(String id, double fee, String timestamp) {
        this.id = id;
        this.fee = fee;
        this.timestamp = timestamp;
    }

    public String toString() {
        return id + ":" + fee + "@" + timestamp;
    }
}

public class TransactionFeeSorting {
    public static void bubbleSort(ArrayList<Transaction> list) {
        int n = list.size();
        int passes = 0, swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            passes++;
            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).fee > list.get(j + 1).fee) {
                    Transaction temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    swaps++;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }

        System.out.println("BubbleSort: " + list);
        System.out.println("Passes: " + passes + ", Swaps: " + swaps);
    }

    public static void insertionSort(ArrayList<Transaction> list) {
        for (int i = 1; i < list.size(); i++) {
            Transaction key = list.get(i);
            int j = i - 1;

            while (j >= 0 && (list.get(j).fee > key.fee ||
                    (list.get(j).fee == key.fee &&
                            list.get(j).timestamp.compareTo(key.timestamp) > 0))) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }

        System.out.println("InsertionSort: " + list);
    }

    public static void findOutliers(ArrayList<Transaction> list) {
        System.out.print("High-fee outliers: ");
        boolean found = false;
        for (Transaction t : list) {
            if (t.fee > 50) {
                System.out.print(t.id + " ");
                found = true;
            }
        }
        if (!found) System.out.print("none");
        System.out.println();
    }

    public static void main(String[] args) {
        ArrayList<Transaction> transactions1 = new ArrayList<>();
        transactions1.add(new Transaction("id1", 10.5, "10:00"));
        transactions1.add(new Transaction("id2", 25.0, "09:30"));
        transactions1.add(new Transaction("id3", 5.0, "10:15"));

        ArrayList<Transaction> transactions2 = new ArrayList<>();
        transactions2.add(new Transaction("id1", 10.5, "10:00"));
        transactions2.add(new Transaction("id2", 25.0, "09:30"));
        transactions2.add(new Transaction("id3", 5.0, "10:15"));

        bubbleSort(transactions1);
        insertionSort(transactions2);
        findOutliers(transactions2);
    }
}