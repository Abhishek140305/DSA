class Solution {
    public double new21Game(int n, int k, int maxPts) {// muse answer
        if (k == 0 || n >= k + maxPts - 1) return 1.0;
        double[] f = new double[k + maxPts];
        for (int s = k; s <= n; s++) {
            f[s] = 1.0;
        }
        double window = 0;
        for (int s = k; s < k + maxPts; s++) {
            window += f[s];
        }
        for (int s = k - 1; s >= 0; s--) {
            f[s] = window / maxPts;
            window += f[s] - f[s + maxPts];
        }
        return f[0];
    }
}