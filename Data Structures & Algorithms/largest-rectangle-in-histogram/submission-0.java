
class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;

        Stack<Integer> left = new Stack<>();
        Stack<Integer> right = new Stack<>();

        int[] l = new int[n];
        int[] r = new int[n];

        for (int i = 0; i < n; i++) {
            while (!left.isEmpty() && heights[left.peek()] >= heights[i]) {
                left.pop();
            }

            l[i] = left.isEmpty() ? -1 : left.peek();
            left.push(i);
        }

        for (int i = n - 1; i >= 0; i--) {
            while (!right.isEmpty() && heights[right.peek()] >= heights[i]) {
                right.pop();
            }

            r[i] = right.isEmpty() ? n : right.peek();
            right.push(i);
        }

        int answer = 0;

        for (int i = 0; i < n; i++) {
            int width = r[i] - l[i] - 1;
            answer = Math.max(answer, heights[i] * width);
        }

        return answer;
    }
}
