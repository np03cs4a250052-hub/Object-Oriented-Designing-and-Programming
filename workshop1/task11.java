package workshop1;

public class task11 {
	String title;
	String author;
	int year;
	
	public task11 (String title, String author, int year) {
		this.title=title;
		this.author = author;
		this.year = year;
	}
	@Override
	public String toString() {
		return "Title: " + title + ", Author: " + author + ", Year: " + year;
	}
	public static void main(String[] args) {
		task11 b1 = new task11 ("harry potter", "J.K Rowling", 1997);
		System.out.println(b1);
	}

}
