package workshop2;
interface Readable{
	void read();
}
interface Writeable{
	void write();
}
class Book implements Writeable, Readable{
	@Override
	public void read() {
		System.out.println("Can read");
	}
	@Override
	public void write() {
		System.out.println("Can write");
	}
	
}
public class Task11 {
	public static void main(String[] args) {
		Book b = new Book();
		b.read();
		b.write();
	}

}
