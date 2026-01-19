// Binary Search Tree class
class BinarySearchTree {
    private TreeNode root;

    public BinarySearchTree() {
        this.root = null;
    }

    // Insert a node into the BST
    public void insert(int data) {
        root = insertRecursive(root, data);
    }

    private TreeNode insertRecursive(TreeNode current, int data) {
        // If the current node is null, create a new node
        if (current == null) {
            return new TreeNode(data);
        }

        // Otherwise, recur down the tree
        if (data < current.data) {
            current.left = insertRecursive(current.left, data);
        } else if (data > current.data) {
            current.right = insertRecursive(current.right, data);
        }

        // If data == current.data, we don't insert duplicates
        return current;
    }

    // Search for a node in the BST
    public boolean search(int data) {
        return searchRecursive(root, data);
    }

    private boolean searchRecursive(TreeNode current, int data) {
        // Base case: node is null or data is found
        if (current == null) {
            return false;
        }

        if (current.data == data) {
            return true;
        }

        // Recur down the tree
        if (data < current.data) {
            return searchRecursive(current.left, data);
        } else {
            return searchRecursive(current.right, data);
        }
    }

    // Delete a node from the BST
    public void delete(int data) {
        root = deleteRecursive(root, data);
    }

    private TreeNode deleteRecursive(TreeNode current, int data) {
        // Base case: tree is empty
        if (current == null) {
            return null;
        }

        // Recur down the tree
        if (data < current.data) {
            current.left = deleteRecursive(current.left, data);
        } else if (data > current.data) {
            current.right = deleteRecursive(current.right, data);
        } else {
            // Node to delete found

            // Case 1: Node has no children (leaf node)
            if (current.left == null && current.right == null) {
                return null;
            }

            // Case 2: Node has one child
            if (current.left == null) {
                return current.right;
            } else if (current.right == null) {
                return current.left;
            }

            // Case 3: Node has two children
            // Find the inorder successor (smallest in the right subtree)
            current.data = findMinValue(current.right);

            // Delete the inorder successor
            current.right = deleteRecursive(current.right, current.data);
        }

        return current;
    }

    // Helper method to find the minimum value in a subtree
    private int findMinValue(TreeNode node) {
        int minValue = node.data;
        while (node.left != null) {
            minValue = node.left.data;
            node = node.left;
        }
        return minValue;
    }

    // In-order traversal (left, root, right)
    public void inOrderTraversal() {
        System.out.print("In-order traversal: ");
        inOrderRecursive(root);
        System.out.println();
    }

    private void inOrderRecursive(TreeNode node) {
        if (node != null) {
            inOrderRecursive(node.left);
            System.out.print(node.data + " ");
            inOrderRecursive(node.right);
        }
    }

    // Pre-order traversal (root, left, right)
    public void preOrderTraversal() {
        System.out.print("Pre-order traversal: ");
        preOrderRecursive(root);
        System.out.println();
    }

    private void preOrderRecursive(TreeNode node) {
        if (node != null) {
            System.out.print(node.data + " ");
            preOrderRecursive(node.left);
            preOrderRecursive(node.right);
        }
    }

    // Post-order traversal (left, right, root)
    public void postOrderTraversal() {
        System.out.print("Post-order traversal: ");
        postOrderRecursive(root);
        System.out.println();
    }

    private void postOrderRecursive(TreeNode node) {
        if (node != null) {
            postOrderRecursive(node.left);
            postOrderRecursive(node.right);
            System.out.print(node.data + " ");
        }
    }

    // Get the height of the tree
    public int getHeight() {
        return calculateHeight(root);
    }

    private int calculateHeight(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int leftHeight = calculateHeight(node.left);
        int rightHeight = calculateHeight(node.right);
        return Math.max(leftHeight, rightHeight) + 1;
    }

    // Check if tree is empty
    public boolean isEmpty() {
        return root == null;
    }

    // Display the tree structure
    public void displayTree() {
        if (isEmpty()) {
            System.out.println("Tree is empty!");
            return;
        }

        System.out.println("BST Structure:");
        displayTreeRecursive(root, "", true);
    }

    private void displayTreeRecursive(TreeNode node, String prefix, boolean isLeft) {
        if (node != null) {
            System.out.println(prefix + (isLeft ? "├── " : "└── ") + node.data);
            displayTreeRecursive(node.left, prefix + (isLeft ? "│   " : "    "), true);
            displayTreeRecursive(node.right, prefix + (isLeft ? "│   " : "    "), false);
        }
    }
}


