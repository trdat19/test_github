import java.time.LocalDate;

public class Main {
	public static void main(String[] args) {
		LocalDate st = LocalDate.parse("2026-01-01");
		LocalDate en = LocalDate.parse("2026-12-31");

		Product p1 = new Product("P01", "Laptop", 100, st, en);

		p1.display();
	}
}