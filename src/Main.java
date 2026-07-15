import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static long[] get(long x, long a, long b, long c, int n) {
        final long[] arr = new long[n];
        arr[0] = x;

        for(int i=1; i<n; i++) {
            arr[i] = ((a * arr[i - 1]) + b) % c;
        }

        return arr;
    }

    public static void main(String[] args) throws IOException {
        final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        final String[] str = br.readLine().split(" ");

        final int n = Integer.parseInt(str[0]);
        final int k = Integer.parseInt(str[1]);

        final String[] input = br.readLine().split(" ");

        final long x = Long.parseLong(input[0]);
        final long a = Long.parseLong(input[1]);
        final long b = Long.parseLong(input[2]);
        final long c = Long.parseLong(input[3]);

        final long ans = findXorOr(x, a, b, c, n, k);
        System.out.println(ans);
    }

    private static long findXorOr(long x, long a, long b, long c, int n, int k) {

        int[] bitcount = new int[32];
        long[] window = new long[k];

        long xor = 0;
        long or = 0;

        // first window
        for (int i = 0; i < k; i++) {
            long val = x;
            window[i] = val;

            long temp = val;
            while (temp != 0) {
                int bit = Long.numberOfTrailingZeros(temp);
                if (++bitcount[bit] == 1) {
                    or |= (1L << bit);
                }
                temp &= (temp - 1);
            }

            x = (a * x + b) % c;
        }

        // sliding
        for (int i = k; i < n; i++) {
            xor ^= or;

            long out = window[i % k];
            long in = x;

            // remove
            long tempOut = out;
            while (tempOut != 0) {
                int bit = Long.numberOfTrailingZeros(tempOut);
                if (--bitcount[bit] == 0) {
                    or &= ~(1L << bit);
                }
                tempOut &= (tempOut - 1);
            }

            // add
            long tempIn = in;
            while (tempIn != 0) {
                int bit = Long.numberOfTrailingZeros(tempIn);
                if (++bitcount[bit] == 1) {
                    or |= (1L << bit);
                }
                tempIn &= (tempIn - 1);
            }

            window[i % k] = in;
            x = (a * x + b) % c;
        }

        xor ^= or;
        return xor;
    }

}