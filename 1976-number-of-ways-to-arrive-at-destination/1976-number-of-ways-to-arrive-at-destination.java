class Solution {
    public int countPaths(int n, int[][] roads) {
        int MOD = (int)1e9 + 7;

        long[] dist = new long[n];
        int[] ways = new int[n];

        Arrays.fill(dist, Long.MAX_VALUE);
        dist[0] = 0;
        ways[0] = 1;

        List<List<int[]>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int[] r : roads) {
            int u = r[0];
            int v = r[1];
            int time = r[2];

            adj.get(u).add(new int[]{v, time});
            adj.get(v).add(new int[]{u, time});
        }

        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[1], b[1])
        );

        pq.offer(new long[]{0, 0});

        while(!pq.isEmpty()) {
            long[] node = pq.poll();

            int no = (int)node[0];
            long dis = node[1];

            if(dis > dist[no]) continue;

            for(int[] it : adj.get(no)) {
                int next = it[0];
                int t = it[1];

                if(dis + t < dist[next]) {
                    dist[next] = dis + t;
                    ways[next] = ways[no];

                    pq.offer(new long[]{next, dist[next]});
                }
                else if(dis + t == dist[next]) {
                    ways[next] = (int)((ways[next] + (long)ways[no]) % MOD);
                }
            }
        }

        return ways[n-1];
    }
}