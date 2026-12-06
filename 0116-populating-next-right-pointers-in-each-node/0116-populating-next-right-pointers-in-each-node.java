class Solution {
    public Node connect(Node root) {

        if (root == null) return null;

        Queue<Node> q = new LinkedList<>();
        q.offer(root);

        while (!q.isEmpty()) {

            int size = q.size();
            List<Node> l = new ArrayList<>();

            for (int i = 0; i < size; i++) {

                Node curr = q.poll();
                l.add(curr);

                if (curr.left != null) {
                    q.offer(curr.left);
                }

                if (curr.right != null) {
                    q.offer(curr.right);
                }
            }

           
            for (int i = 0; i < l.size() - 1; i++) {
                l.get(i).next = l.get(i + 1);
            }

            l.get(l.size() - 1).next = null;
        }

        return root;
    }
}
