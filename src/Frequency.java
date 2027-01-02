
import java.util.HashMap;

public class Frequency {

    // Find element with maximum frequency
    static int getMode(int arr[]) {

        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        int maxFreq = Integer.MIN_VALUE;
        int maxFreqWaliKey = -1;

        for (int key : freq.keySet()) {

            int currentFrequency = freq.get(key);

            if (currentFrequency > maxFreq) {
                maxFreq = currentFrequency;
                maxFreqWaliKey = key;
            }
        }

        return maxFreqWaliKey;
    }

    // Find highest and lowest frequency elements
    static int[] getHighestLowestElement(int arr[]) {

        HashMap<Integer, Integer> freq = new HashMap<>();

        // Step 1: Count frequency
        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        // Step 2: Find highest frequency
        int highestFreq = Integer.MIN_VALUE;
        int highestNum = -1;

        int lowestFreq = Integer.MAX_VALUE;
        int lowestNum = -1;

        // Step 3: Traverse HashMap
        for (int key : freq.keySet()) {

            int currentFrequency = freq.get(key);

            if (currentFrequency > highestFreq) {
                highestFreq = currentFrequency;
                highestNum = key;
            }

            if (currentFrequency < lowestFreq) {
                lowestFreq = currentFrequency;
                lowestNum = key;
            }
        }

        return new int[]{highestNum, lowestNum};
    }

    public static void main(String[] args) {

        int arr[] = {1, 2, 2, 3, 3, 3, 4, 4, 5, 5, 5, 5, 5};

        int ans[] = getHighestLowestElement(arr);

        System.out.println("Highest frequency element: " + ans[0]);
        System.out.println("Lowest frequency element: " + ans[1]);

        int mode = getMode(arr);

        System.out.println("Mode: " + mode);
    }
}
