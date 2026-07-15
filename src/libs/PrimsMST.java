package libs;

import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class PrimsMST {

    public int spanningTree(int V, List<List<List<Integer>>> adj) {
        final boolean[] visited = new boolean[V];
        final PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparing(p -> p[1]));
        int mstSum = 0;
        pq.offer(new int[]{0, 0}); // node, weight;
        while(!pq.isEmpty()) {
            int[] p = pq.poll();
            int u = p[0];
            int w = p[1];
            if(visited[u]) continue;
            visited[u] = true;
            mstSum += w;
            for(List<Integer> adjv: adj.get(u)) {
                int v = adjv.get(0);
                int wv = adjv.get(1);
                if(!visited[v]) pq.offer(new int[]{v, wv});
            }
        }
        return mstSum;
    }
}
