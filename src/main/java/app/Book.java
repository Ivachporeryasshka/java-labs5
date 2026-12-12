package app;

public class Book {
    private String name;
    private String author;
    private int publishingYear;
    private String isbn;
    private String publisher;

    public Book() {}

    public Book(String name, String author, int publishingYear, String isbn, String publisher) {
        this.name = name;
        this.author = author;
        this.publishingYear = publishingYear;
        this.isbn = isbn;
        this.publisher = publisher;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public int getPublishingYear() { return publishingYear; }
    public void setPublishingYear(int publishingYear) { this.publishingYear = publishingYear; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book b)) return false;
        return publishingYear == b.publishingYear &&
                java.util.Objects.equals(name, b.name) &&
                java.util.Objects.equals(author, b.author) &&
                java.util.Objects.equals(isbn, b.isbn) &&
                java.util.Objects.equals(publisher, b.publisher);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(name, author, publishingYear, isbn, publisher);
    }

    @Override
    public String toString() {
        return "Book{name='" + name + "', author='" + author + "', year=" + publishingYear + "}";
    }
}