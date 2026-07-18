 import java.util.*;
class BookManagement {
    private List<Book> bookList = new ArrayList<>();

    private int nextId = 1;
    public List<Book> getBookList() {
        return bookList;
    }

    public void addBook(String title, String category) {
        Book existingBook = getBookByTitle(title);

        if (existingBook != null &&
                existingBook.getCategory().equalsIgnoreCase(category)) {
            System.out.println("Book already exists");
            return;
        }
        Book b = new Book(nextId++, title, category);
        bookList.add(b);
    }

    public void displayBookList() {
        for(Book b : bookList){
            System.out.println(b.getId() + " " + b.getTitle() + " " + b.isIssuedStatus() + " "+ b.getCategory() + " " + b.getIssuedBy());
        }
    }

    public Book getBookById(int id){
         for(Book b : bookList){
             if(b.getId() == id) return b;
         }
         return null;
    }

    public Book getBookByTitle(String title){
        for(Book b : bookList){
            if(b.getTitle().equalsIgnoreCase(title)){
                return b;
            }
        }
        return null;
    }

    public void updateBook(int id, String title, String category){
         Book b = getBookById(id);
         if(b != null){
             b.setTitle(title);
             b.setCategory(category);
         }else{
             System.out.println("Book not found");
         }
    }

    public void deleteBook(int id){
        Book b = getBookById(id);
        if(b != null){
            bookList.remove(b);
        }else{
            System.out.println("Book not found");
        }
    }
    public List<Book> issuedBooks(){
        return bookList.stream().filter(b -> b.isIssuedStatus()).toList();
    }

    public List<Book> availableBooks(){
        return bookList.stream().filter(b -> !b.isIssuedStatus()).toList();
    }
 }
