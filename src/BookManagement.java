 import java.util.*;
class BookManagement {
    public List<Book> getBookList() {
        return bookList;
    }

    private List<Book> bookList = new ArrayList<>();
     public void addBook(Book b){
         bookList.add(b);
     }

    public void displayBookList() {
        for(Book b : bookList){
            System.out.println(b.getId() + " " + b.getTitle() + " " + b.isIssuedStatus() + " "+ b.getCategory());
        }
    }

    public Book getBookById(int id){
         for(Book b : bookList){
             if(b.getId() == id) return b;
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
 }
