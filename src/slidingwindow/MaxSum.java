package slidingwindow;

import java.util.Deque;
import java.util.LinkedList;

public class MaxSum {

    /*static class Tuple {
        int eIndx; // element index
        int dIndx; // death index

        public Tuple(int eIndx, int dIndx) {
            this.eIndx = eIndx;
            this.dIndx = dIndx;
        }
    }*/

    // FIND XOR OF MAX ___
    /*public static long findXorOfMax(long[] arr, long  window) {
        int n = arr.length;
        int left = 0, right = 0;

        long sum = 0, xor = 0;

        while(right < n) {
            sum += arr[right];

            if(right - left + 1 == window) {
                xor ^= sum;
            } else if(right - left + 1 > window) {
                while(right - left + 1 > window) {
                    sum -= arr[left++];
                }

                if(right - left + 1 == window) {
                    xor ^= sum;
                }
            }

            right++;
        }

        return xor;
    }*/

    public static long findXorOfMin(long[] arr, int k) {
        final int n = arr.length;
        final Deque<Integer> q = new LinkedList<>();

        int r = 0; long xor = 0;

        while(r < n) {
            if(!q.isEmpty() && q.peek() <= k - r) q.pollFirst();

            while(!q.isEmpty() && arr[q.peekLast()] >= arr[r]) q.pollLast();
            q.addLast(r);

            if(r > k - 1) xor ^= arr[q.peekFirst()];
            r++;
        }

        return xor;
    }
}
