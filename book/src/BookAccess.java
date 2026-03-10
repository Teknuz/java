
public class BookAccess {
    
        private static void comparePrices(Book book1, Book book2) {
            float book1Price = book1.getPrice();
            float book2Price = book2.getPrice();
            String priceCmp = "";
            if (book1Price < book2Price){
                priceCmp = book1.getTitle() + "cost less than" + book2.getTitle();
            } else if (book1Price == book2Price){
                priceCmp = book1.getTitle()+ "cost as much as" + book2.getTitle();
            } else {
                priceCmp = book1.getTitle()+ "costs more than" + book2.getTitle();
            }
        System.out.println(priceCmp);
        }
        public static void main(String s[]){
        Book book1 = new Book();
            book1.setTitle("Atomic Habits");
            book1.setAuthor("Jose Gomez");
            book1.setPrice(150.000f);


        Book book2 = new Book();
            book2.setTitle("Sapines");
            book2.setAuthor("Yuval Noah Harari");
            book2.setPrice(20.00f);
        System.out.println("The first book object is: ");
        System.out.println(book1);
        System.out.println("The second book is: ");
        System.out.println(book2);
    }
 }
