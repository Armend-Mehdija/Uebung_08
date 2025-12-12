package h2;

public class H2_main {
	public static void main(String[] args) {
		SimpleList myList = new SimpleList();
		myList.append(12);
		myList.append(45);
		myList.append(66);
		myList.append(12);
		myList.append(45);
		myList.append(60);
		
		myList.insertAfter(45, 4);

		Node found = myList.findFirst(45);
		System.out.println("Der Knoten:"+(found != null ? found.value: "null"));
		
		myList.delete(45);
		
		Node zeiger = myList.getFirst();
		System.out.println("Die Liste lautet: ");
		while(zeiger != null) {
			System.out.print(zeiger.value + "");
			zeiger = zeiger.next;
		}
	}
}
