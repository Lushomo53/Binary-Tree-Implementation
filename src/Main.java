public class Main {
    public static void main(String[] args) throws InterruptedException {
        BinarySearchTree bst = new BinarySearchTree();

        System.out.println("=== Binary Search Tree Implementation ===\n");

        // === Insert nodes ===
        System.out.println("Inserting values: 50, 30, 70, 20, 40, 60, 80");
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);
        pauseWithLoading();

        // Display tree structure
        System.out.println("\nDisplaying tree:");
        bst.displayTree();
        pauseWithLoading();

        // === Traversals ===
        System.out.println("\nPerforming traversals:");
        bst.inOrderTraversal();
        bst.preOrderTraversal();
        bst.postOrderTraversal();
        System.out.println("\nTree height: " + bst.getHeight());
        pauseWithLoading();

        // === Search operations ===
        System.out.println("\nSearch operations:");
        System.out.println("Search for 40: " + (bst.search(40) ? "Found" : "Not found"));
        System.out.println("Search for 90: " + (bst.search(90) ? "Found" : "Not found"));
        System.out.println("Search for 30: " + (bst.search(30) ? "Found" : "Not found"));
        pauseWithLoading();

        // === Delete operations ===
        System.out.println("\nDelete operations:");
        System.out.println("Deleting 20 (leaf node)...");
        bst.delete(20);
        System.out.println("Deleting 30 (node with one child)...");
        bst.delete(30);
        System.out.println("Deleting 50 (node with two children - root)...");
        bst.delete(50);
        bst.displayTree();
        bst.inOrderTraversal();
        System.out.println("\nFinal tree height: " + bst.getHeight());
        pauseWithLoading();

        // === Additional test cases ===
        System.out.println("\n=== Additional Test Cases ===");

        BinarySearchTree bst2 = new BinarySearchTree();
        System.out.println("\nTesting with empty tree:");
        System.out.println("Is tree empty? " + bst2.isEmpty());
        bst2.displayTree();
        pauseWithLoading();

        System.out.println("\nInserting single node (100):");
        bst2.insert(100);
        bst2.displayTree();
        bst2.inOrderTraversal();
        pauseWithLoading();

        System.out.println("\nDeleting the only node:");
        bst2.delete(100);
        bst2.displayTree();
        pauseWithLoading();

        System.out.println("\nTesting with duplicate values:");
        BinarySearchTree bst3 = new BinarySearchTree();
        bst3.insert(10);
        bst3.insert(10); // Duplicate, should not be inserted
        bst3.insert(5);
        bst3.insert(15);
        bst3.displayTree();
        System.out.println("Tree contains 10: " + bst3.search(10));
        bst3.inOrderTraversal();
        pauseWithLoading();

        System.out.println("\n=== All operations completed ===");
    }

    // Pause with loading animation
    private static void pauseWithLoading() throws InterruptedException {
        System.out.print("Processing");
        for (int i = 0; i < 7; i++) {
            System.out.print(".");
            Thread.sleep(1000); // 1 sec per dot
        }
        System.out.println(" Done!");
    }
}
