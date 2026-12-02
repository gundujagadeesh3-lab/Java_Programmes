package fundamentals;

public class BookDriver {
    public static void main(String[] args) {
      Book1 b1 = new Book1();
      b1.setId(1);
      b1.setName("Java");
      System.out.println(b1.getId());
      System.out.println(b1.getName());
    }
}
