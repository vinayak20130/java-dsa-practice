public class stringplain {
    class Tree<T> {
        Tree(T x) {
            value = x;
        }

        T value;
        Tree<T> left;
        Tree<T> right;
    }

    public int solution(Tree<Integer> t, int k) {
        int count = 0; // count of elements processed so far
        Tree<Integer> current = t;

        while (current != null) {
            if (current.left == null) {
                // Process the current node
                count++;
                if (count == k) {
                    return current.value;
                }
                current = current.right; // Move to the right child
            } else {
                // Find the inorder predecessor of current
                Tree<Integer> predecessor = current.left;
                while (predecessor.right != null && predecessor.right != current) {
                    predecessor = predecessor.right;
                }

                // If the right child of the predecessor is null, make it point to current
                if (predecessor.right == null) {
                    predecessor.right = current;
                    current = current.left;
                }
                // If the right child is not null, we've traversed the left subtree
                else {
                    predecessor.right = null; // Break the link to restore the tree structure
                    count++;
                    if (count == k) {
                        return current.value;
                    }
                    current = current.right;
                }
            }
        }
        return -1; // This line should never be reached, given the problem's constraints
    }

}
