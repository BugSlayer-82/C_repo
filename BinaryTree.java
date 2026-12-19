class BinarySearchTree {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public Node buildTree(Node root, int data) {
        Node newNode = new Node(data);
        if (root == null) {
            root = newNode;
            return root;
        }
        Node currRoot = root;
        while (true) {
            if (currRoot.data >= data) {
                if (currRoot.left == null) {
                    currRoot.left = newNode;
                    break;
                }
                currRoot = currRoot.left;
            } else {
                if (currRoot.right == null) {
                    currRoot.right = newNode;
                    break;
                }
                currRoot = currRoot.right;
            }
        }
        return root;
    }

    public void inOrder(Node root) {
        if (root == null) {
            return;
        }
        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }

    public void postOrder(Node root) {
        if (root == null) {
            return;
        }
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data + " ");
    }

    public void preOrder(Node root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }
}

public class BinaryTree {
    public static void main(String[] args) {

        BinarySearchTree bst = new BinarySearchTree();
        BinarySearchTree.Node root = null;
        int[] arr = { 2, 1, 4, 3, 7, 5, 10, 6, 8, 9 };
        for (int n : arr) {
            root = bst.buildTree(root, n);
        }

        bst.inOrder(root);
        System.out.println();
        bst.preOrder(root);
        System.out.println();
        bst.postOrder(root);
        System.out.println();
    }
}
