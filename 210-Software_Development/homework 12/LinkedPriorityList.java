// Arsha Wissinger
// PriorityList objects store a collection of elements as an indexed list.

package model;

public class LinkedPriorityList<Type> implements PriorityList<Type> {

	private class Node {
		private Type data;
		private Node next;

		public Node(Type element, Node link) {
			data = element;
			next = link;
		}
	}

	private Node first;
	private int n;

	public LinkedPriorityList() {
		first = null;
		n = 0;
	}

	public int size() {
		return n;
	}

	public boolean isEmpty() {
		if (n == 0) {
			return true;
		} else {
			return false;
		}
	}

	public void insertElementAt(int index, Type el) throws IllegalArgumentException {
		if (index > n || index < 0) {
			throw new IllegalArgumentException("Out of range");
		} else {
			if (index == 0) {
				if (n == 0) {
					Node newNode = new Node(el, null);
					first = newNode;
					n++;
				} else {
					Node newNode = new Node(el, null);
					Node temp = first;
					first = newNode;
					newNode.next = temp;
					n++;
				}
			} else {
				Node newNode = new Node(el, null);
				int i = 0;
				for (Node ref = first; ref != null; ref = ref.next) {
					if (i == index - 1) {
						newNode.next = ref.next;
						ref.next = newNode;
						n++;
						return;
					} else {
						i++;
					}
				}
			}
		}
	}

	public Type getElementAt(int index) throws IllegalArgumentException {
		if (index > n || index < 0 || n == 0) {
			throw new IllegalArgumentException("Out of range");
		} else {
			if (index == 0) {
				return first.data;
			} else {
				Node current = first;
				int i = 0;
				for (Node ref = first; ref != null; ref = ref.next) {
					if (i == index) {
						return ref.data;
					} else {
						i++;
					}
				}
				return current.data;
			}
		}
	}

	public void removeElementAt(int index) throws IllegalArgumentException {
		if (index > n || index < 0 || n == 0) {
			throw new IllegalArgumentException("Out of range");
		} else {
			if (index == 0) {
				if (n == 1) {
					first = null;
					n--;
				} else {
					first = first.next;
					n--;
				}
			} else {
				int i = 0;
				for (Node ref = first; ref != null; ref = ref.next) {
					if (i == index - 1) {
						ref.next = ref.next.next;
						n--;
						return;
					} else {
						i++;
					}
				}
			}
		}
	}

	public void lowerPriorityOf(int index) throws IllegalArgumentException {
		if (index > n || index < 0 || n == 0) {
			throw new IllegalArgumentException("Out of range");
		} else {
			if (index == n - 1) {
				return;
			}
			if (index == 0) {
				Node temp = first;
				temp.next = first.next.next;
				first = first.next;
				first.next = temp;
			} else {
				int i = 0;
				Node toBeLowered = new Node(null, null);
				Node toBeIncreased = new Node(null, null);
				for (Node ref = first; ref != null; ref = ref.next) {
					if (i == index - 1) {
						toBeLowered.next = ref.next.next.next;
						toBeLowered.data = ref.next.data;
						toBeIncreased.next = toBeLowered;
						toBeIncreased.data = ref.next.next.data;
						ref.next = toBeIncreased;
						return;
					} else {
						i++;
					}
				}
			}
		}
	}

	public void raisePriorityOf(int index) throws IllegalArgumentException {
		if (index > n || index < 0 || n == 0) {
			throw new IllegalArgumentException("Out of range");
		} else {
			if (index == 0) {
				return;
			} else {
				if (index == 1) {
					Node temp = new Node(null, null);
					temp.next = first.next.next;
					temp.data = first.data;
					first = first.next;
					first.next = temp;
				} else {
					int i = 0;
					Node toBeLowered = new Node(null, null);
					Node toBeIncreased = new Node(null, null);
					for (Node ref = first; ref != null; ref = ref.next) {
						if (i == index - 2) {
							toBeLowered.data = ref.next.data;
							toBeLowered.next = ref.next.next.next;
							toBeIncreased.next = toBeLowered;
							toBeIncreased.data = ref.next.next.data;
							ref.next = toBeIncreased;
							return;
						} else {
							i++;
						}
					}
				}
			}
		}
	}

	public Object[] toArray() {
		Object[] array = new Object[n];
		int i = 0;
		for (Node ref = first; ref != null; ref = ref.next) {
			array[i] = ref.data;
			i++;
		}
		return array;
	}

	public void moveToLast(int index) throws IllegalArgumentException {
		if (index > n || index < 0 || n == 0) {
			throw new IllegalArgumentException("Out of range");
		} else {
			if (index == n - 1) {
				return;
			}
			if (index == 0) {
				Node primary = new Node(null, null);
				primary.data = first.data;
				first = first.next;
				for (Node ref = first; ref != null; ref = ref.next) {
					if (ref.next == null) {
						ref.next = primary;
						return;
					}
				}
			} else {
				int i = 0;
				Node temp = new Node(null, null);
				for (Node ref = first; ref != null; ref = ref.next) {
					if (ref.next == null) {
						ref.next = temp;
						return;
					}
					if (i == index - 1) {
						temp.data = ref.next.data;
						ref.next = ref.next.next;
						i++;
					} else {
						i++;
					}
				}
			}
		}
	}

	public void moveToTop(int index) throws IllegalArgumentException {
		if (index > n || index < 0 || n == 0) {
			throw new IllegalArgumentException("Out of range");
		} else {
			if (index == 0) {
				return;
			}
			int i = 0;
			Node temp = new Node(null, null);
			for (Node ref = first; ref != null; ref = ref.next) {
				if (i == index - 1) {
					temp = ref.next;
					ref.next = ref.next.next;
					i++;
				} else {
					i++;
				}
			}
			temp.next = first;
			first = temp;
		}
	}
}