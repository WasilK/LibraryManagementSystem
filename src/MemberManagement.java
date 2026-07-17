import java.util.*;

class MemberManagement {
    private List<Member> memberList = new ArrayList<>();

    public List<Member> getMemberList() {
        return memberList;
    }

    public void addMember(Member m){
        memberList.add(m);
    }

    public void displayMemberList() {
        for(Member m : memberList){
            System.out.println(m.getId() + " " + m.getName() + " " + m.getMobile());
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
            memberList.remove(m);
        }else{
            System.out.println("Member not found");
        }
    }
    public void displayIssuedBooks(Member m){
        for(Book b : m.getBooksIssued()){
            System.out.println(b.getId() + " " + b.getTitle());
        }
    }
}
