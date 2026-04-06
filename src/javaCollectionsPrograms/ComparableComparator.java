package javaCollectionsPrograms;
import java.util.*;
 class Book implements Comparable<Book> {
	String Bookname;
	int pages;
	public Book(String Bookname,int pages) {
		this.Bookname = Bookname;
		this.pages = pages;
	}
	@Override
    public int compareTo(Book otherBook) {
        return this.Bookname.compareTo(otherBook.Bookname);
    }
	@Override
	public  String toString()
	{
		return "Book {Bookname =" + Bookname + ", pages =" + pages + "}";
	}
 }
 public class ComparableComparator{
	public static void main(String[] args) {
		List <Book> bookList = new ArrayList<>();
		bookList.add(new Book("Java",253));
		bookList.add(new Book("C++",325)); 
		bookList.add(new Book("Sql",185));
		bookList.add(new Book("Android",153));
		bookList.add(new Book("Php",170));

        System.out.println("Original List: " + bookList);

        Collections.sort(bookList);
        System.out.println("After Comparable sort (by name): " + bookList);
        Collections.sort(bookList, new Comparator<Book>() {
            @Override
            public int compare(Book b1, Book b2) {
                return b1.pages - b2.pages;
            }
        });
        System.out.println("After Comparator sort (by pages): " + bookList);
        bookList.sort((b1, b2) -> b2.pages - b1.pages);
        System.out.println("After Comparator lambda sort (descending pages): " + bookList);
    }
}
		 