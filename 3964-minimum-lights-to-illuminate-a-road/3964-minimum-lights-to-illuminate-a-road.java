import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        List<int[]> intervals = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);
                intervals.add(new int[]{l, r});
            }
        }

        intervals.sort(Comparator.comparingInt(a -> a[0]));

        List<int[]> merged = new ArrayList<>();
        for (int[] cur : intervals) {
            if (merged.isEmpty() || cur[0] > merged.get(merged.size() - 1)[1] + 1) {
                merged.add(cur);
            } else {
                int[] last = merged.get(merged.size() - 1);
                last[1] = Math.max(last[1], cur[1]);
            }
        }

        int pos = 0;
        int idx = 0;
        int added = 0;

        while (pos < n) {
            while (idx < merged.size() && merged.get(idx)[1] < pos) {
                idx++;
            }
            if (idx < merged.size() && merged.get(idx)[0] <= pos) {
                pos = merged.get(idx)[1] + 1;
            } else {
                added++;
                pos += 3;
            }
        }

        return added;
    }
}