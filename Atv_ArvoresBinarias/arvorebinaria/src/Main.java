public class Main {
    public static void main(String[] args) {
        int[] elem = {1, 2, 3, 10, 4, 5, 9, 7, 8, 6};

        System.out.println("BST");
        ArbB bst = new ArbB();
        for (int e : elem) bst.insr(e);
        bst.emOr();
        System.out.println("\nAlt: " + bst.altu());

        System.out.println("\n\nAVL");
        ArbA avl = new ArbA();
        for (int e : elem) avl.insr(e);
        avl.emOr();
        System.out.println("\nAlt: " + avl.altu());
    }
}