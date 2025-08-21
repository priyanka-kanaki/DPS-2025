import java.util.*;

public class ZeroSumSubarrays {

    public static List<int[]> findZeroSumSubarrays(int[] arr) {
        List<int[]> result = new ArrayList<>();
        Map<Integer, List<Integer>> map = new HashMap<>();

        int sum = 0;
        map.put(0, new ArrayList<>(Arrays.asList(-1))); // handle subarrays from start

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            // if this sum is seen before, all those indices form zero-sum subarrays
            if (map.containsKey(sum)) {
                for (int start : map.get(sum)) {
                    result.add(new int[]{start + 1, i});
                }
            }

            // store this index for the current sum
            map.computeIfAbsent(sum, k -> new ArrayList<>()).add(i);
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        List<int[]> subarrays = findZeroSumSubarrays(arr);

        // print result
        System.out.print("(");
        for (int[] pair : subarrays) {
            System.out.print(Arrays.toString(pair));
        }
        System.out.print(")");
    }
}
