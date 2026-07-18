import java.util.*;
class LibraryOperations {
    BookManagement bm;
    MemberManagement mm;
    public LibraryOperations(BookManagement bm, MemberManagement mm) {
        this.bm = bm;
        this.mm = mm;
    }

    public void issueBook(Book b, Member m){
        if (b == null) {
            System.out.println("Book not found.");
            return;
        }

        if (m == null) {
            System.out.println("Member not found.");
            return;
        }

        if (b.isIssuedStatus()) {
            System.out.println("Book has already been issued.");
            return;
        }

        b.setIssuedStatus(true);
        b.setIssuedBy(m);
        m.getBooksIssued().add(b);

        System.out.println("Book issued successfully.");
    }
    public void returnBook(Book b, Member m){
        if (b == null) {
            System.out.println("Book not found.");
            return;
        }

        if (m == null) {
            System.out.println("Member not found.");
            return;
        }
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
}
