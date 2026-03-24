import java.time.LocalDate;

public class Product {
	protected String id, name;
	protected double startPrice, currentMaxPrice;
	protected LocalDate startTime, endTime;

	public Product(String id, String name, double startPrice, LocalDate startTime, LocalDate endTime) {
		this.id = id;
		this.name = name;
		this.startPrice = startPrice;

		LocalDate tmp = LocalDate.of(startTime.getYear(), startTime.getMonthValue(), startTime.getDayOfMonth());
		this.startTime = tmp;
		tmp = LocalDate.of(endTime.getYear(), endTime.getMonthValue(), endTime.getDayOfMonth());
		this.endTime = tmp;
	}

	public void display() {
		System.out.println(id + " - " + name + " - " + startPrice);
		System.out.println(startTime);
		System.out.println(endTime);
	}
}