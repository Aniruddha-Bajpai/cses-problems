package slidingwindow;

import java.util.ArrayList;
import java.util.List;

public class XorXor {

    public static long findXorXor(long[] arr, int k) {
        final int n = arr.length;
        final List<Long> xors = new ArrayList<>();

        long xor = 0;

        for(int i=0; i<k; i++) {
            xor ^= arr[i];
        }

        xors.add(xor);

        for(int i=k; i<n; i++) {
            xor ^= arr[i - k];
            xor ^= arr[i];
            xors.add(xor);
        }

        xor = 0;
        for(long x: xors) {
            xor ^= x;
        }

        return xor;
    }
}
