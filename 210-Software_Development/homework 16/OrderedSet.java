import java.util.ArrayList;

/**
 * This collection class maintains a set of values in their natural order as
 * defined by compareTo. The only type that can be stored in this collection
 * must implement interface Comparable<T>
 *
 * Several methods (at the beginning) are given, another 11 methods must be
 * implemented. The JUnit test completely tests everything. Run code coverage at
 * the end to ensure 100% coverage and all assertions pass in 42 unit tests.
 *
 * To see a summary of TODOs, enter the following in Eclipse:
 *
 * ... Window > Show View > Tasks
 *
 * @author Rick Mercer and Arsha Wissinger
 *
 * @param <Type> The type argument when constructed can be any type that
 *               implements Comparable.
 */
public class OrderedSet<Type extends Comparable<Type>> {
	// A private class that stores one node in a Binary Search Tree
	private class TreeNode {
		private TreeNode right;
		private Type data;
		private TreeNode left;

		public TreeNode(Type element) {
			left = null;
			data = element;
			right = null;
		}
	} // end class TreeNode

	private TreeNode root;

	// Create an empty OrderedSet
	public OrderedSet() {
		root = null;
	}

	// Given: Insert element into this OrderedSet and return true keeping this an
	// OrderedSet. If element exists, do not change this OrderedSet and return
	// false. A set must have unique elements. Insert element into the correct
	// location to maintain a BinarySearchTree. This algorithm runs O(log n).
	//
	public boolean insert(Type element) {
		if (this.contains(element))
			return false;
		else {
			root = add(root, element);
			return true;
		}
	}

	// Given: A private helper method for insert. Runs O(log)
	private TreeNode add(TreeNode t, Type el) {
		if (t == null)
			t = new TreeNode(el);
		else if (el.compareTo(t.data) < 0)
			t.left = add(t.left, el);
		else if (el.compareTo(t.data) > 0)
			t.right = add(t.right, el);
		return t;
	}

	/*- This different comment beginning keeps leading spaces in comments
	  Given: Return one string that concatenates all elements in this
	 OrderedSet as they are visited in order. Elements are are separated
	 by spaces as in "1 4 9". No space is at the end thanks to trim().
	    4
	   / \
	  1   9
	   
	 */
	@Override
	public String toString() {
		return getAll(root).trim(); // No leading or trailing whitespace
	}

	private String getAll(TreeNode t) {
		if (t == null)
			return "";
		else
			return getAll(t.left) + (t.data + " ") + getAll(t.right);
	}

	// 1) The number of elements in this OrderedSet, which should be 0 when
	// first constructed. This may run O(n) or O(1)--your choice.
	public int size() {
		if (root == null) {
			return 0;
		} else {
			return sizeHelper(root);
		}
	}

	private int sizeHelper(TreeNode node) {
		if (node == null) {
			return 0;
		} else {
			return (sizeHelper(node.left) + 1 + sizeHelper(node.right));
		}
	}

	//////////////////////////////////////////////////////////////////////////
	// 2) Return true if search equals an element in this OrderedSet.
	// If search is not found, return false.
	//
	public boolean contains(Type search) {
		if (root == null) {
			return false;
		} else {
			return containsHelper(search, root);
		}
	}

	private boolean containsHelper(Type search, TreeNode node) {
		if (node == null) {
			return false;
		}
		if (node.data.compareTo(search) == 0) {
			return true;
		} else {
			return containsHelper(search, node.left) || containsHelper(search, node.right);
		}
	}

	//////////////////////////////////////////////////////////////////////////
	// 3) Return the element in this OrderedSet that is greater than all other
	// elements If this BST is empty, return null.
	//
	public Type max() {
		if (root == null) {
			return null;
		} else {
			return maxHelper(root);
		}
	}

	private Type maxHelper(TreeNode node) {
		while (node.right != null) {
			node = node.right;
		}
		return node.data;
	}

	//////////////////////////////////////////////////////////////////////////
	// 4) Return the element in this OrderedSet that is less than all other
	// elements. If this BST is empty, return null.
	//
	public Type min() {
		if (root == null) {
			return null;
		} else {
			return minHelper(root);
		}
	}

	private Type minHelper(TreeNode node) {
		while (node.left != null) {
			node = node.left;
		}
		return node.data;
	}

	//////////////////////////////////////////////////////////////////////////
	/*-   
	 *
	5) Return how many nodes are at the given level. If level > the height of the
	tree, return 0. Remember that an empty tree has a height of -1 (page 252).
	     4      There is 1 node on level 0
	   / \
	 3    7    There are 2 nodes on level 1
	/ \    \
	  1   5    9  There are 3 nodes in level 2.
	 
	There are 0 nodes at any levels >= 3
	*
	*/
	public int nodesAtLevel(int level) {
		if (root == null) {
			return 0;
		}
		if (this.height() < level) {
			return 0;
		} else {
			return nodeAtLevelHelper(level, root, 0, 0);
		}
	}

	private int nodeAtLevelHelper(int level, TreeNode node, int height, int total) {
		if (node == null) {
			return 0;
		}
		if (height == level) {
			total++;
			return total;
		}
		return nodeAtLevelHelper(level, node.left, height + 1, total)
				+ nodeAtLevelHelper(level, node.right, height + 1, total);

	}

	//////////////////////////////////////////////////////////////////////////
	// 6) Return the height of the tree.
	//
	public int height() {
		if (root == null) {
			return -1;
		} else {
			return heightHelper(root);
		}
	}

	private int heightHelper(TreeNode node) {
		if (node == null) {
			return -1;
		}
		int leftHeight = heightHelper(node.left);
		int rightHeight = heightHelper(node.right);
		if (leftHeight > rightHeight) {
			return leftHeight + 1;
		} else {
			return rightHeight + 1;
		}
	}

	//////////////////////////////////////////////////////////////////////////
	// 7) Return the intersection of this OrderedSet and the other OrderedSet
	// as a new OrderedSet. Do not modify this OrderedSet or the other
	// OrderedSet that is passed as an argument to this method. The intersection
	// of two sets is the set of elements that are in both sets. For example,
	// the intersection of {2, 4, 5, 6, 88} and {2, 5, 6, 9} is {2, 5, 6}.
	// One or both OrderedSets may be empty.
	//
	public OrderedSet<Type> intersection(OrderedSet<Type> other) {
		OrderedSet<Type> set = new OrderedSet<Type>();
		if (root == null) {
			return set;
		} else if (other.root == null) {
			return set;
		} else {
			ArrayList<Type> temp1 = new ArrayList<Type>();
			ArrayList<Type> temp2 = new ArrayList<Type>();
			ArrayList<Type> thisList = intersectionHelper(this.root, temp1);
			ArrayList<Type> otherList = intersectionHelper(other.root, temp2);
			ArrayList<Type> intersectionList = new ArrayList<Type>();
			for (int i = 0; i < thisList.size(); i++) {
				if (otherList.contains(thisList.get(i))) {
					intersectionList.add(thisList.get(i));
				}
			}
			for (int i = 0; i < intersectionList.size(); i++) {
				set.insert(intersectionList.get(i));
			}
			return set;
		}

	}

	private ArrayList<Type> intersectionHelper(TreeNode node, ArrayList<Type> data) {
		if (node == null) {
			return null;
		} else {
			data.add(node.data);
			intersectionHelper(node.left, data);
			intersectionHelper(node.right, data);
			return data;
		}
	}

	//////////////////////////////////////////////////////////////////////////
	// 8) Return the union of this OrderedSet and the other OrderedSet as
	// a new OrderedSet. Do not modify this OrderedSet or the other OrderedSet.
	// The union of two sets is the set all distinct elements in the collection.
	// The union of {2, 4, 6} and {2, 5, 9} is {2, 4, 5, 6, 9}
	//
	public OrderedSet<Type> union(OrderedSet<Type> other) {
		OrderedSet<Type> set = new OrderedSet<Type>();
		if (root == null) {
			return other;
		} else if (other.root == null) {
			return this;
		} else {
			ArrayList<Type> temp1 = new ArrayList<Type>();
			ArrayList<Type> temp2 = new ArrayList<Type>();
			ArrayList<Type> unionList = unionHelper(this.root, temp1);
			ArrayList<Type> otherList = unionHelper(other.root, temp2);
			unionList.addAll(otherList);
			for (int i = 0; i < unionList.size(); i++) {
				set.insert(unionList.get(i));
			}
			return set;
		}
	}

	private ArrayList<Type> unionHelper(TreeNode node, ArrayList<Type> data) {
		if (node == null) {
			return null;
		} else {
			data.add(node.data);
			unionHelper(node.left, data);
			unionHelper(node.right, data);
			return data;
		}
	}

	//////////////////////////////////////////////////////////////////////////
	// 9) Return an OrderedSet that contains all elements that are greater
	// than or equal to the first parameter inclusive and strictly less than
	// the second parameter exclusive.
	//
	public OrderedSet<Type> subset(Type inclusive, Type exclusive) {
		OrderedSet<Type> set = new OrderedSet<Type>();
		if (root == null) {
			return set;
		} else {
			ArrayList<Type> temp = new ArrayList<Type>();
			ArrayList<Type> subsetList = subsetHelper(this.root, temp, inclusive, exclusive);
			// System.out.println(subsetList);

			for (int i = 0; i < subsetList.size(); i++) {
				set.insert(subsetList.get(i));
			}
			return set;
		}
	}

	private ArrayList<Type> subsetHelper(TreeNode node, ArrayList<Type> data, Type lowerInclusive,
			Type upperExclusive) {
		if (node == null) {
			return null;
		} else {
			if (node.data.compareTo(lowerInclusive) >= 0 && node.data.compareTo(upperExclusive) < 0) {
				data.add(node.data);
			}
			subsetHelper(node.left, data, lowerInclusive, upperExclusive);
			subsetHelper(node.right, data, lowerInclusive, upperExclusive);
			return data;
		}
	}

	//////////////////////////////////////////////////////////////////////////
	// 10) Return the number of leaves in this OrderedSet.
	// Reminder: leaves are the nodes on the last level of the tree.
	//
	public int leaves() {
		if (root == null) {
			return 0;
		} else {
			return leavesHelper(root);
		}
	}

	private int leavesHelper(TreeNode node) {
		if (node == null) {
			return 0;
		} else if (node.left == null && node.right == null) {
			return 1;
		} else {
			return leavesHelper(node.left) + leavesHelper(node.right);
		}
	}

	//////////////////////////////////////////////////////////////////////////
	// 11) If element equals an element in this OrderedSet, remove it and
	// return true. Return false whenever an element is not found. In all cases,
	// this OrderedSet must retain its ordering property. Use the recommended
	// algorithm that was presented during a recent lecture.
	//
	// Warning: This is a challenging problem, especially when the node to
	// remove has two children.
	//
	public boolean remove(Type element) {
		OrderedSet<Type> set = new OrderedSet<Type>();
		if (root == null) {
			return false;
		} else {
			ArrayList<Type> temp = new ArrayList<Type>();
			ArrayList<Type> thisList = removeHelper(this.root, temp);
			if (thisList.contains(element)) {
				thisList.remove(element);
			} else {
				return false;
			}
			for (int i = 0; i < thisList.size(); i++) {
				set.insert(thisList.get(i));
			}
			root = set.root;
			return true;
		}
	}

	private ArrayList<Type> removeHelper(TreeNode node, ArrayList<Type> data) {
		if (node == null) {
			return null;
		} else {
			data.add(node.data);
			removeHelper(node.left, data);
			removeHelper(node.right, data);
			return data;
		}
	}

}
