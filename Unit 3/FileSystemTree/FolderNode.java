import java.util.ArrayList;
import java.util.List;

/**
 * Represents a directory in the file system tree.
 * A directory can contain other directories and files as children.
 */
public class FolderNode extends FileSystemNode {

    private List<FileSystemNode> children;

    public FolderNode(String name, FolderNode parent) {
        super(name, parent);
        this.children = new ArrayList<>();
    }

    @Override
    public boolean isFolder() {
        return true;
    }

    /**
     * Returns a list view of the children contained directly inside this directory.
     * Modifying the returned list is not required to be supported.
     */
    public List<FileSystemNode> getChildren() {
        return children;
    }

    /**
     * Searches the children of this directory for a node whose name matches the
     * input.
     * Only direct children are considered, not deeper descendants.
     */
    public FileSystemNode getChildByName(String childName) {
        for (FileSystemNode file : children) {
            if (file.getName().equals(childName)) {
                return file;
            }
        }
        return null;
    }

    /**
     * Creates a new file directly inside this directory with the given name and
     * size.
     * If a child with the same name already exists, no file is created and false is
     * returned.
     * Otherwise the new file is added and true is returned.
     */
    public boolean addFile(String fileName, int size) {
        if (containsNameRecursive(fileName)) {
            return false;
        }
        FileSystemNode file = new FileNode(this, fileName, size);
        children.add(file);
        return true;
    }

    /**
     * Creates a new subdirectory directly inside this directory with the given
     * name.
     * If a child with the same name already exists, no folder is created and false
     * is returned.
     * Otherwise the new folder is added and true is returned.
     */
    public boolean addFolder(String folderName) {
        if (containsNameRecursive(folderName)) {
            return false;
        }
        FolderNode folder = new FolderNode(folderName, this);
        children.add(folder);
        return true;
    }

    /**
     * Searches this directory and all of its descendants for nodes whose name
     * matches the input.
     * When a match is found, its full path can be printed by the caller using
     * toString().
     */
    public boolean containsNameRecursive(String searchName) {
        // TODO: check this directory and all descendants for the given name
        if (getChildByName(searchName) == null) {
            return false;
        }
        for (FileSystemNode node : children) {
            if (node.isFolder()) {
                FolderNode folder1 = (FolderNode) node;
                if (folder1.containsNameRecursive(searchName)) {
                    System.out.println(folder1.getChildByName(searchName).toString());
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public int getHeight() {
        // TODO: compute the maximum height among children; empty folders have value 0
        if (!isFolder() || children.isEmpty()) {
            return 0;
        }
        int height = 0;
        for (int i = 0; i < children.size() - 1; i++) {
            if (children.get(i).getHeight() > children.get(i + 1).getHeight()) {
                height = children.get(i).getHeight();
            }
        }
        return height + 1;
    }

    @Override
    public int getSize() {
        // TODO: sum the sizes of all files contained in this directory and its
        // descendants
        int size = 0;
        for (FileSystemNode file : children) {
            size += file.getSize();
        }
        return size;
    }

    @Override
    public int getTotalNodeCount() {
        // TODO: count this directory plus all descendant files and folders
        if (!isFolder() || children.isEmpty()) {
            return 1;
        }
        int total = 0;
        for (FileSystemNode file : children) {
            total += file.getTotalNodeCount();
        }
        return total;
    }
}
