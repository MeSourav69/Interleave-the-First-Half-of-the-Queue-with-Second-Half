class Solution {
    public void rearrangeQueue(Queue<Integer> q) {
        int n = q.size();
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n / 2; i++) {
            st.push(q.poll());
        }

        while (!st.isEmpty()) {
            q.add(st.pop());
        }

        for (int i = 0; i < n / 2; i++) {
            q.add(q.poll());
        }

        for (int i = 0; i < n / 2; i++) {
            st.push(q.poll());
        }

        while (!st.isEmpty()) {
            q.add(st.pop());
            q.add(q.poll());
        }
    }
}
