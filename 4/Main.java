class DecisionNode {
    String question;
    String decision;
    DecisionNode left; 
    DecisionNode right;  

    DecisionNode(String question) {
        this.question = question;
        this.decision = null;
        this.left = null;
        this.right = null;
    }

    DecisionNode(String question, String decision) {
        this.question = question;
        this.decision = decision;
        this.left = null;
        this.right = null;
    }

    boolean isLeaf() {
        return decision != null;
    }
}

class DecisionTree {
    DecisionNode root;

    public DecisionTree() {
        root = new DecisionNode("Apakah mendung?");
        root.left = new DecisionNode("Apakah hujan?", null); 
        root.right = new DecisionNode("Tidak perlu payung", "Keputusan");

        root.left.left = new DecisionNode("Bawa payung", "Keputusan");
        root.left.right = new DecisionNode("Tidak perlu payung", "Keputusan");
    }
    public void makeDecision(boolean mendung, boolean hujan) {
        DecisionNode current = root;

        if (!mendung) {
            System.out.println("Keputusan: " + root.right.question);
        } else {
            if (hujan) {
                System.out.println("Keputusan: " + root.left.left.question);
            } else {
                System.out.println("Keputusan: " + root.left.right.question);
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        DecisionTree tree = new DecisionTree();

        System.out.println("Kasus 1: Mendung = true, Hujan = true");
        tree.makeDecision(true, true);

        System.out.println("\nKasus 2: Mendung = true, Hujan = false");
        tree.makeDecision(true, false);

        System.out.println("\nKasus 3: Mendung = false, Hujan = false");
        tree.makeDecision(false, false);
    }
}
