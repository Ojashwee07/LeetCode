import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sumMin = 0;
        long sumMax = 0;

        Deque<Integer> minStack = new ArrayDeque<>();
        for (int i = 0; i <= n; i++) {
            while (!minStack.isEmpty() && (i == n || nums[minStack.peek()] >= nums[i])) {
                int mid = minStack.pop();
                int left = minStack.isEmpty() ? -1 : minStack.peek();
                int right = i;
                sumMin += (long) nums[mid] * (mid - left) * (right - mid);
            }
            minStack.push(i);
        }

        Deque<Integer> maxStack = new ArrayDeque<>();
        for (int i = 0; i <= n; i++) {
            while (!maxStack.isEmpty() && (i == n || nums[maxStack.peek()] <= nums[i])) {
                int mid = maxStack.pop();
                int left = maxStack.isEmpty() ? -1 : maxStack.peek();
                int right = i;
                sumMax += (long) nums[mid] * (mid - left) * (right - mid);
            }
            maxStack.push(i);
        }

        return sumMax - sumMin;
    }
}