package fundamentals;
public class Book {
  int id;
  float price;
  String name;
  public void main() {
	  System.out.println("demo method");
  }
  public static void main(String[] args) {
  	Book b1 = new Book();
    b1.main();
    Book b2 = new Book();
    b2.main();
  }
}
