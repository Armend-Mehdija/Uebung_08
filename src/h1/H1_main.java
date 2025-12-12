package h1;

public class H1_main {
	public static void main(String[] args) {
		Bruch a = new Bruch(25, 5);
		Bruch b = new Bruch(8, 12);
		Bruch c = new Bruch(4, 3);
		Bruch d = new Bruch(5,3);
		Bruch e = new Bruch(15,9);
		System.out.println("a" + a.zaehler + "/" + a.nenner);
		a.shorten();
		System.out.println("a:" + a.zaehler + "/" + a.nenner);
		System.out.println("b:" + b.zaehler + "/" + b.nenner);
		b.shorten();
		System.out.println("b:" + b.zaehler + "/" + b.nenner);
		System.out.println("c:" + c.zaehler + "/" + c.nenner);
		c.shorten();
		System.out.println("c:" + c.zaehler + "/" + c.nenner);
		
		System.out.println(d.hasSameValueAs(e));
		;
	}
}
