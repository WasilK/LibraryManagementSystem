import java.util.*;

class MemberManagement {
    private List<Member> memberList = new ArrayList<>();
    private int nextId = 1;
    public List<Member> getMemberList() {
        return memberList;
    }

    public void addMember(String name, String mobile){
        Member member = getMemberByName(name);
        if(member != null && member.getMobile().equalsIgnoreCase(mobile)){
            System.out.println("Member already exists");
            return;
        }
        Member m = new Member(nextId++, name, mobile);
        memberList.add(m);
    }

    public void displayMemberList() {
        for(Member m : memberList){
            System.out.println(m.getId() + " " + m.getName() + " " + m.getMobile() + " " + m.getBooksIssued());
        }
    }

    public Member getMemberById(int id){
        for(Member m : memberList){
            if(m.getId() == id) return m;
        }
        return null;
    }

    public void updateMember(int id, String name, String mobile){
        Member m = getMemberById(id);
        if(m != null){
            m.setName(name);
            m.setMobile(mobile);
        }else{
            System.out.println("Member not found");
        }
    }

    public void deleteMember(int id){
        Member m = getMemberById(id);
        if(m != null){
            List<Book> books = m.getBooksIssued();
            for(Book b : books){
                b.setIssuedStatus(false);
                b.setIssuedBy(null);
            }
            memberList.remove(m);
        }else{
            System.out.println("Member not found");
        }
    }

    public Member getMemberByName(String name){
        for(Member m : memberList){
            if(m.getName().equalsIgnoreCase(name)){
                return m;
            }
        }
        return null;
    }
    public void displayIssuedBooks(Member m){
        for(Book b : m.getBooksIssued()){
            System.out.println(b.getId() + " " + b.getTitle());
        }
    }
}
