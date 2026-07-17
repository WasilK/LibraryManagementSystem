class Book {
    private int id;
    private String title;
    private boolean issuedStatus;
    private String category;

    private Member issuedBy;


    public Book(int id, String title, String category) {
        this.id = id;
        this.title = title;
        this.category = category;
    }

    public boolean isIssuedStatus() {
        return issuedStatus;
    }
    public void setIssuedStatus(boolean issuedStatus) {
        this.issuedStatus = issuedStatus;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Member getIssuedBy() {
        return issuedBy;
    }

    public void setIssuedBy(Member issuedBy) {
        this.issuedBy = issuedBy;
    }
}
