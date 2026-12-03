import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int totalGroups = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        int[] itemInDegree = new int[n];

        List<Set<Integer>> groupGraph = new ArrayList<>(totalGroups);
        for (int g = 0; g < totalGroups; g++) {
            groupGraph.add(new HashSet<>());
        }
        int[] groupInDegree = new int[totalGroups];

        for (int curr = 0; curr < n; curr++) {
            int currGroup = group[curr];
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemInDegree[curr]++;

                int prevGroup = group[prev];
                if (prevGroup != currGroup && groupGraph.get(prevGroup).add(currGroup)) {
                    groupInDegree[currGroup]++;
                }
            }
        }

        List<Integer> sortedItems = topoSort(itemGraph, itemInDegree, n);
        if (sortedItems.size() != n) {
            return new int[0];
        }

        List<List<Integer>> groupAdj = new ArrayList<>(totalGroups);
        for (int g = 0; g < totalGroups; g++) {
            groupAdj.add(new ArrayList<>(groupGraph.get(g)));
        }
        List<Integer> sortedGroups = topoSort(groupAdj, groupInDegree, totalGroups);
        if (sortedGroups.size() != totalGroups) {
            return new int[0];
        }

        List<List<Integer>> itemsInGroup = new ArrayList<>(totalGroups);
        for (int g = 0; g < totalGroups; g++) {
            itemsInGroup.add(new ArrayList<>());
        }
        for (int item : sortedItems) {
            itemsInGroup.get(group[item]).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int gid : sortedGroups) {
            for (int item : itemsInGroup.get(gid)) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] inDegree, int size) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < size; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(size);
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                if (--inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }
}