import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookManagement bm = new BookManagement();
        MemberManagement mm = new MemberManagement();
        LibraryOperations lo = new LibraryOperations(bm, mm);
        while (true) {
            System.out.println("\n========== Library Management System ==========");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. View Available Books");
            System.out.println("6. View Issued Books");
            System.out.println("7. View All Books");
            System.out.println("8. View All Members");
            System.out.println("9. Search Book By ID");
            System.out.println("10. Search Book By Title");
            System.out.println("11. Search Member By ID");
            System.out.println("12. Update Book");
            System.out.println("13. Update Member");
            System.out.println("14. Delete Book");
            System.out.println("15. Delete Member");
            System.out.println("0. Exit");
            System.out.print("\nEnter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Book Category: ");
                    String category = sc.nextLine();

                    bm.addBook(title, category);
                    break;

                case 2:
                    System.out.print("Enter Member Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Mobile Number: ");
                    String mobile = sc.nextLine();

                    mm.addMember(name, mobile);
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt();

                    System.out.print("Enter Member ID: ");
                    int memberId = sc.nextInt();
                    sc.nextLine();

                    lo.issueBook(
                            bm.getBookById(bookId),
                            mm.getMemberById(memberId)
                    );
                    break;

                case 4:
                    System.out.print("Enter Book ID: ");
                    bookId = sc.nextInt();

                    System.out.print("Enter Member ID: ");
                    memberId = sc.nextInt();
                    sc.nextLine();

                    lo.returnBook(
                            bm.getBookById(bookId),
                            mm.getMemberById(memberId)
                    );
                    break;

                case 5:
                    bm.displayAvailableBooks();
                    break;

                case 6:
                    bm.displayIssuedBooks();
                    break;

                case 7:
                    bm.displayBookList();
                    break;

                case 8:
                    mm.displayMemberList();
                    break;

                case 9:
                    System.out.print("Enter Book ID: ");
                    bookId = sc.nextInt();
                    sc.nextLine();

                    System.out.println(bm.getBookById(bookId));
                    break;

                case 10:
                    System.out.print("Enter Book Title: ");
                    title = sc.nextLine();

                    System.out.println(bm.getBookByTitle(title));
                    break;

                case 11:
                    System.out.print("Enter Member ID: ");
                    memberId = sc.nextInt();
                    sc.nextLine();

                    System.out.println(mm.getMemberById(memberId));
                    break;

                case 12:
                    System.out.print("Enter Book ID: ");
                    bookId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Title: ");
                    title = sc.nextLine();

                    System.out.print("Enter New Category: ");
                    category = sc.nextLine();

                    bm.updateBook(bookId, title, category);
                    break;

                case 13:
                    System.out.print("Enter Member ID: ");
                    memberId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    name = sc.nextLine();

                    System.out.print("Enter New Mobile: ");
                    mobile = sc.nextLine();

                    mm.updateMember(memberId, name, mobile);
                    break;

                case 14:
                    System.out.print("Enter Book ID: ");
                    bookId = sc.nextInt();
                    sc.nextLine();

                    bm.deleteBook(bookId);
                    break;

                case 15:
                    System.out.print("Enter Member ID: ");
                    memberId = sc.nextInt();
                    sc.nextLine();

                    mm.deleteMember(memberId);
                    break;

                case 0:
                    System.out.println("Thank you for using Library Management System.");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}