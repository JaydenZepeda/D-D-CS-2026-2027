// Implements a BST with BinaryNode nodes

public class MyBST<E extends Comparable<E>> {

	private BinaryNode<E> root; // holds the root of this BST

	// Constructor: creates an empty BST.
	public MyBST() {
		root = null;
	}

	public BinaryNode<E> getRoot() {
		return root;
	}

	public int getHeight() {
		return root.getHeight();
	}

	// Returns true if this BST contains value; otherwise returns false.
	public boolean contains(E value) {
		return contains(value, root);
	}

	private boolean contains(E value, BinaryNode<E> current) {
		if (value.compareTo(current.getValue()) == 0) {
			return true;
		}
		if (value.compareTo(current.getValue()) > 0) {
			contains(value, current.getRight());
		} else {
			contains(value, current.getLeft());
		}
		return false;
	}

	// Adds value to this BST, unless this tree already holds value.
	// Returns true if value has been added; otherwise returns false.
	public boolean add(E value) {
		if (root == null) {
			root = new BinaryNode<E>(value);
			return true;
		}
		if (contains(value)) {
			return false;
		}
		return add(value, root);
	}

	private boolean add(E value, BinaryNode<E> current) {
		if (value.compareTo(current.getValue()) > 0 && !current.hasRight()) {
			BinaryNode<E> node = new BinaryNode<E>(value);
			current.setRight(node);
			node.setParent(current);
			return true;
		}
		if (value.compareTo(current.getValue()) < 0 && !current.hasLeft()) {
			BinaryNode<E> node = new BinaryNode<E>(value);
			current.setLeft(new BinaryNode<E>(value));
			node.setParent(current);
			return true;
		}
		if (value.compareTo(current.getValue()) > 0) {
			add(value, current.getRight());
		} else {
			add(value, current.getLeft());
		}
		return true;
	}

	// Removes value from this BST. Returns true if value has been
	// found and removed; otherwise returns false.
	// If removing a node with two children: replace it with the
	// largest node in the right subtree
	public boolean remove(E value) {
		return false;
	}

	// Returns the minimum in the tree
	public E min() {
		E min = root.getValue();
		for (BinaryNode<E> node = root; node.hasLeft(); node = node.getLeft()) {
			min = node.getValue();
		}
		return min;
	}

	// Returns the maximum in the tree.
	public E max() {
		E max = root.getValue();
		for (BinaryNode<E> node = root; node.hasRight(); node = node.getRight()) {
			max = node.getValue();
		}
		return max;
	}

	// Returns a bracket-surrounded, comma separated list of the contents of the
	// nodes, in order
	// e.g. [Apple, Cranberry, Durian, Mango]
	public String toString() {

		return "";
	}

	private String toString(BinaryNode<E> current) {
		if (!current.hasLeft() && !current.hasRight()) {
			return current.getValue().toString();
		}
		return toString(current.getLeft()) + toString(current.getRight());
	}

}
