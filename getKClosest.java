class Solution {
    public ArrayList<Integer> getKClosest(Node root, int target, int k) {
        // code here
        ArrayList<Integer> inorderList = new ArrayList<>();
        inorder(root, inorderList);
        
        // Sort based on absolute difference, and then by smaller value if tie
        Collections.sort(inorderList, (a, b) -> {
            int diffA = Math.abs(a - target);
            int diffB = Math.abs(b - target);
            if (diffA == diffB) return a - b;
            return diffA - diffB;
        });
        
        ArrayList<Integer> ans = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            ans.add(inorderList.get(i));
        }
        return ans;
    }

    private void inorder(Node root, ArrayList<Integer> list) {
        if (root == null) return;
        inorder(root.left, list);
        list.add(root.data);
        inorder(root.right, list);
    }
}
