class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // mark the range lit by each existing bulb
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                diff[Math.max(0, i - v)]++;
                diff[Math.min(n - 1, i + v) + 1]--;
            }
        }

        // prefix sum: diff[i] = number of bulbs lighting i
        for (int i = 1; i < n; i++) {
            diff[i] += diff[i - 1];
        }

        // greedy: at a dark spot i, place a bulb at i + 1
        int ans = 0;
        int i = 0;
        while (i < n) {
            if (diff[i] > 0) {
                i++;
            } else {
                ans++;
                i += 3;
            }
        }
        return ans;
    }
}