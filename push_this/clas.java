public class clas {
    static class TreeNode {
        int value;
        TreeNode left;
        TreeNode right;

        TreeNode(int value) {
            this.value = value;
            this.left = null;
            this.right = null;
        }
    }
    static class graph {
        int vertices;
        int edges;

        graph(int vertices, int edges) {
            this.vertices = vertices;
            this.edges = edges;
        }
    }   
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        TreeNode node = new TreeNode(10);
        System.out.println("TreeNode value: " + node.value);
    }
}