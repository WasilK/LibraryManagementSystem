import java.util.*;
class LibraryOperations {
    BookManagement bm;
    MemberManagement mm;
    public LibraryOperations(){

    }

    public LibraryOperations(BookManagement bm, MemberManagement mm) {
        this.bm = bm;
        this.mm = mm;
    }

    public void issueBook(Book b, Member m){
        if(b.isIssuedStatus()){
            System.out.println("Book has already been issued");
        }else{
            b.setIssuedStatus(true);
            b.setIssuedBy(m);
            m.getBooksIssued().add(b);
        }
    }
    public void returnBook(Book b, Member m){
        if(!b.isIssuedStatus()){
            System.out.println("Book has not been issued");
        }else{
            if(m.getBooksIssued().contains(b)){
                b.setIssuedStatus(false);
                b.setIssuedBy(null);
                m.getBooksIssued().remove(b);
            }else {
                System.out.println("This is not his book");
            }
        }
    }
    public List<Book> issuedBooks(){
        return bm.getBookList().stream().filter(b -> b.isIssuedStatus() == true).toList();
    }
}
