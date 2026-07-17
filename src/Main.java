import java.util.*;
public class Main {
    public static void main(String[] args) {
        BookManagement bm = new BookManagement();
        MemberManagement mm = new MemberManagement();

        Book b1 = new Book(1, "Harry Potter", "Fictional");
        Book b2 = new Book(2, "One Piece", "Manga");

        Member m1 = new Member(1, "Eren", "7723936267");
        Member m2 = new Member(2, "Armin", "1234567890");

        bm.addBook(b1);
        bm.addBook(b2);

        mm.addMember(m1);
        mm.addMember(m2);

        mm.displayMemberList();
        bm.displayBookList();

        LibraryOperations lbo = new LibraryOperations(bm, mm);
        lbo.issueBook(b1, m2);

        mm.displayIssuedBooks(m2);
    }
}