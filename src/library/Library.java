package library;

public class Library {

    public Book[] books;
    private int size;

    public Library(int capacity) {
        books = new Book[capacity];
        size = 0;
    }
    public void addBook(Book book){

        if(size<books.length){
            books[size] = book;
            size++;
            System.out.println(book+" added the library");
        }
        else{
            System.out.println("library.Library is full of with books");
        }
    }
    public void showAviableBooks(){
        System.out.println("Available Books: ");
        boolean found = false;

        for(int i=0;i<size;i++){
            if(books[i].isAvailable()){
                System.out.println("- "+books[i]);
                found = true;

            }
        }

        if(!found){
            System.out.println("No books available");
        }

    }

}
