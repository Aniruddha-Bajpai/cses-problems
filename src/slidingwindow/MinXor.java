package slidingwindow;

import java.util.Deque;
import java.util.LinkedList;

public class MinXor {

    public static long findXorOfMin(long[] arr, long k) {
        final int n = arr.length;
        final Deque<Integer> q = new LinkedList<>();

        long xor = 0;

        for(int i=0; i<n; i++) {

            // 1. remove if peek element is outside of window
            if(!q.isEmpty() && q.peekFirst() <= i - k) q.pollFirst();

            // 2. remove last element in q if is greater than current
            while(!q.isEmpty() && arr[q.peekLast()] > arr[i]) q.pollLast();

            // 3. add the current element to peek
            q.addLast(i);

            // 4. check if the window size is reached, then add the peek element to xor_
            if(i >= k - 1) xor ^= arr[q.peekFirst()];
        }

        return xor;
    }
}
