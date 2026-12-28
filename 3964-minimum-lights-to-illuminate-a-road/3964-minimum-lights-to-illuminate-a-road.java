
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

        // Mark existing bulb coverage
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int count = 0;
        int active = 0;
        int i = 0;

        while (i < n) {
            active += diff[i];

            if (active > 0) {
                i++;
            } else {
                count++;

                // Install additional bulb at i + 1
                int pos = Math.min(i + 1, n - 1);

                // Its coverage ends at pos + 1
                int right = Math.min(pos + 1, n - 1);

                // Update difference array for the new bulb
                diff[pos]++;
                diff[right + 1]--;

                // Move to the next position
                i++;
            }
        }

        return count;
    }
}
