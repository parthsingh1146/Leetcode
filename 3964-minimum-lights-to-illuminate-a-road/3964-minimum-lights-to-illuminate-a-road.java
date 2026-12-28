class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        boolean[] visible = new boolean[n];
        int maxRight = -1;
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                maxRight = Math.max(maxRight, i + lights[i]);
            }
            if (i <= maxRight) {
                visible[i] = true;
            }
        }
        int minLeft = n;
        for (int i = n - 1; i >= 0; i--) {
            if (lights[i] > 0) {
                minLeft = Math.min(minLeft, i - lights[i]);
            }
            if (i >= minLeft) {
                visible[i] = true;
            }
        }
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (!visible[i]) {
                count++;
                i += 2;
            }
        }
        return count;
    }
}