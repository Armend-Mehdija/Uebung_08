package h2;

public class SimpleList {
	public Node head;
	
	public SimpleList() {
		this.head = new Node(Integer.MIN_VALUE);
	}
	public Node getFirst() {
		if (head.next == null) {
			return null;
		}
		return head.next;
	}
	public Node getLast() {
		if (head.next == null) {
			return null;
		}
		Node zeiger = head.next;
		while(zeiger.next != null) {
			zeiger = zeiger.next;
		}
		return zeiger;
	}
	public void append(int newValue) {
		Node neuerNode = new Node(newValue);
		Node zeiger = head;
		while(zeiger.next != null) {
			zeiger = zeiger.next;
		}
		zeiger.next = neuerNode;
	}
	public Node findFirst(int value) {
		Node zeiger = head.next;
		while(zeiger != null) {
			if (zeiger.value == value) {
				return zeiger;
			}
			zeiger = zeiger.next;
		}
		return null;
	}
	public boolean insertAfter(int preValue, int newValue) {
		Node vorNode = findFirst(preValue);
		if(vorNode == null) {
			return false;
		}
		Node neuerNode = new Node(newValue);
		neuerNode.next = vorNode.next;
		vorNode.next = neuerNode;
		return true;
	}
	
	public boolean delete(int value) {
		Node zeiger = head;
		while(zeiger.next != null) {
			if(zeiger.next.value == value) {
				zeiger.next = zeiger.next.next;
				return true;
			}
			zeiger = zeiger.next;
		}
		return false;
	}
}
