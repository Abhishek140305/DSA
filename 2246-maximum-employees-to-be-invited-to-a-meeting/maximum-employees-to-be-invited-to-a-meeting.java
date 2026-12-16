class Solution {
    private List<Integer>[] rev;

    private int depth(int u, int skip) {
        int best = 0;
        for (int v : rev[u])
            if (v != skip) best = Math.max(best, depth(v, skip));
        return best + 1;
    }

    public int maximumInvitations(int[] favorite) {
        int n = favorite.length;
        rev = new ArrayList[n];
        for (int i = 0; i < n; i++) rev[i] = new ArrayList<>();
        for (int i = 0; i < n; i++) rev[favorite[i]].add(i);

        // Pass 1: finishing order
        int[] order = new int[n];
        boolean[] seen = new boolean[n];
        int size = 0;
        for (int i = 0; i < n; i++) {
            List<Integer> path = new ArrayList<>();
            for (int u = i; !seen[u]; u = favorite[u]) {
                seen[u] = true;
                path.add(u);
            }
            for (int j = path.size() - 1; j >= 0; j--)
                order[size++] = path.get(j);
        }

        // Pass 2: collect SCCs on the reversed graph
        boolean[] done = new boolean[n];
        int longestCycle = 0, pairTotal = 0;
        for (int i = n - 1; i >= 0; i--) {
            int s = order[i];
            if (done[s]) continue;

            List<Integer> comp = new ArrayList<>();
            Deque<Integer> st = new ArrayDeque<>();
            st.push(s);
            done[s] = true;
            while (!st.isEmpty()) {
                int u = st.pop();
                comp.add(u);
                for (int v : rev[u])
                    if (!done[v]) {
                        done[v] = true;
                        st.push(v);
                    }
            }

            if (comp.size() == 2) {
                int a = comp.get(0), b = comp.get(1);
                pairTotal += depth(a, b) + depth(b, a);
            } else if (comp.size() > 2) {
                longestCycle = Math.max(longestCycle, comp.size());
            }
        }
        return Math.max(longestCycle, pairTotal);
    }
}