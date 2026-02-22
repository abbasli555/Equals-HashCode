package TaskBook;

public class Book {
    private String isbn;
    private String title;
    private String author;

    public Book(String isbn, String title, String author){
        this.isbn = isbn;
        this.title = title;
        this.author = author;
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj){
            return false;
        }
        if (obj == null || getClass() != obj.getClass()){
            return false;
        }
        Book book = (Book) obj;

        return this.isbn == book.isbn;
    }
}

