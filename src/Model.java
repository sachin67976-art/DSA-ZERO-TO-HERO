
import java.util.HashMap;

public class Model {

    static int getMode(int arr[]) {

        HashMap<Integer, Integer> freq = new HashMap<>();

        // Count frequency of each element
        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        int maxFreq = -1;
        int maxFreqWaliKey = -1;

        // Find the element with maximum frequency
        for (int key : freq.keySet()) {

            int currentKey = key;
            int currentFrequency = freq.get(key);

            if (currentFrequency > maxFreq) {

                maxFreq = currentFrequency;
                maxFreqWaliKey = currentKey;
            }
        }

        return maxFreqWaliKey;
    }

    public static void main(String[] args) {

        int arr[] = {1, 2, 2, 3, 3, 3, 4, 4, 5, 5, 5, 5, 5};

        int ans = getMode(arr);

        System.out.println("Maximum frequency element: " + ans);
    }
}
