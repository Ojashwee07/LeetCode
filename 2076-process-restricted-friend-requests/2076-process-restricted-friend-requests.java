class Solution {
    private int[] parent;
    private int[] rank;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int ru = find(requests[i][0]);
            int rv = find(requests[i][1]);
            boolean allowed = true;

            if (ru != rv) {
                for (int[] res : restrictions) {
                    int rx = find(res[0]);
                    int ry = find(res[1]);
                    if ((rx == ru && ry == rv) || (rx == rv && ry == ru)) {
                        allowed = false;
                        break;
                    }
                }
            }

            if (allowed) {
                if (ru != rv) {
                    union(ru, rv);
                }
                ans[i] = true;
            }
        }

        return ans;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int a, int b) {
        int ra = find(a);
        int rb = find(b);
        if (ra == rb) {
            return;
        }
        if (rank[ra] < rank[rb]) {
            parent[ra] = rb;
        } else if (rank[ra] > rank[rb]) {
            parent[rb] = ra;
        } else {
            parent[rb] = ra;
            rank[ra]++;
        }
    }
}
