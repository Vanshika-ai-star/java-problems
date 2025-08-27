class Book{
    String title;
    String author;
    Book(String title, String author){
        this.title=title;
        this.author=author;
        
 

    }
    }
    public class Demo{
        
        
        public static void main(String args[]) {
        // Create an array of 3 Book references
        Book[] books = new Book[3];

        // Initialize each element with a new Book object
        books[0] = new Book("The Alchemist", "Paulo Coelho");
        books[1] = new Book("Clean Code", "Robert C. Martin");
        books[2] = new Book("Thinking in Java", "Bruce Eckel");
       

        // Print out the titles of all books
        System.out.println("Book Titles:");
        for (Book b : books) {
            System.out.println(b.title);

}
    }
    }