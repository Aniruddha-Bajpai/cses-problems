package libs;

import java.util.Arrays;

public class DisjointSet {
    private int[] ranks;
    private int[] parents;
    private int[] size;

    public DisjointSet(int n) {
        this.ranks = new int[n];
        this.parents = new int[n];
        this.size = new int[n];
        Arrays.fill(size, 1);
        for(int i=0; i<n; i++) parents[i] = i;
    }

    private int compression(int u) {
       if(parents[u] == u) return u;
       return parents[u] = compression(parents[u]);
    }

    private boolean find(int u, int v) {
        int ulp_u = compression(u);
        int ulp_v = compression(v);
        return ulp_v == ulp_u;
    }

    private void unionbyrank(int u, int v) {
        int ulp_u = compression(u);
        int ulp_v = compression(v);
        if(ulp_u == ulp_v) return;

        if(ranks[ulp_u] < ranks[ulp_v]) {
            parents[ulp_u] = ulp_v;
        } else if(ranks[ulp_u] > ranks[ulp_v]) {
            parents[ulp_v] = ulp_u;
        } else {
            parents[ulp_u] = ulp_v;
            ranks[ulp_v]++;
        }
    }

    private void unionbysize(int u, int v) {
        int ulp_u = compression(u);
        int ulp_v = compression(v);
        if(ulp_u == ulp_v) return;
        if(size[ulp_u] < size[ulp_v]) {
            parents[ulp_u] = ulp_v;
            size[ulp_v] += size[ulp_u];
        } else if(size[ulp_u] >= size[ulp_v]) {
            parents[ulp_v] = ulp_u;
            size[ulp_u] += size[ulp_v];
        }
    }
}
