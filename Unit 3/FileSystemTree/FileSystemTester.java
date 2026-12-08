import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.PrintStream;

/**
 * Small manual tester for the solution file-system implementation.
 *
 * This does NOT use JUnit. It just runs a few operations and prints out
 * what it's doing plus the observed behavior.or
 *
 * And also assumes (based on our design):
 * - FileSystemTree#getRoot() returns a non-null FolderNode
 * - FolderNode has addFolder(String) and addFile(String, int) that return
 * boolean
 * - FileSystemNode has getDepth(), getHeight(), getSize(), getTotalNodeCount()
 * - Navigator has processUserInputString(String) which prints results to
 * System.out
 */
public class FileSystemTester {

    public static void main(String[] args) throws FileNotFoundException {

        // // 1. Construct a tree and check root
        FileSystemTree tree = new FileSystemTree();

        Navigator nvg = new Navigator(tree);
        nvg.run("commands.txt");

        // if (root == null) {
        // System.out.println("[FAIL] Root is null. FileSystemTree.getRoot() must return
        // a non-null root folder.");
        // return;
        // } else {
        // System.out.println("[PASS] Root is non-null.");
        // }

        // System.out.println("Root toString(): " + root.toString());
        // System.out.println("Expected at root: '/' (or equivalent)");

        // // 2. Build a small structure under root
        // System.out.println("\n=== Building tree structure under root ===");
        // boolean addedDocs = root.addFolder("docs");
        // boolean addedSrc = root.addFolder("src");
        // boolean addedMainJava = root.addFile("main.java", 120);
        // boolean addedReadme = root.addFile("README.md", 80);

        // int depthRoot = root.getDepth();
        // int heightRoot = root.getHeight();
        // int sizeRoot = root.getSize();
        // int totalNodesRoot = root.getTotalNodeCount();

        // FileSystemTree tree = new FileSystemTree();
        // (tree.getRoot()).addFolder("folder 1");
        // ((FolderNode) (tree.getRoot()).getChildByName("folder 1")).addFolder("folder
        // 2");
        // FolderNode n = (FolderNode) tree.getRoot().getChildByName("folder 1");
        // ((FolderNode) n.getChildByName("folder 2")).addFile("file", 20);
        // System.out.println(n.getChildByName("folder 2").toString());
    }
}