package hw8;

import java.util.Objects;

//	for Ans2, Ans3, Ans4
public class Train implements Comparable<Train> {

	private int number;
	private String type, start, dest;
	private double price;

	public Train() {
	}

	public Train(int number, String type, String start, String dest, double price) {
		setNumber(number);
		setType(type);
		setStart(start);
		setDest(dest);
		setPrice(price);
	}

//==================================================================
	public int getNumber() {
		return number;
	}

	public void setNumber(int number) {
		this.number = number;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getStart() {
		return start;
	}

	public void setStart(String start) {
		this.start = start;
	}

	public String getDest() {
		return dest;
	}

	public void setDest(String dest) {
		this.dest = dest;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

//==================================================================

	@Override
	public int compareTo(Train aTrain) {

		if (this.number == aTrain.number) {
			if (this.equals(aTrain)) {
				return 0;
			}
		}

		if (this.number > aTrain.number)
			return -1;
		else
			return 1;

	}

	@Override
	public int hashCode() {
		return Objects.hash(dest, Integer.valueOf(number), Double.valueOf(price), start, type);
	}

	@Override
	public boolean equals(Object obj) {

		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Train other = (Train) obj;
		return Objects.equals(dest, other.dest) && number == other.number
				&& Double.doubleToLongBits(price) == Double.doubleToLongBits(other.price)
				&& Objects.equals(start, other.start) && Objects.equals(type, other.type);

	}

//==================================================================

	public void showInfo() {

		System.out.print("班次為");
		System.out.print(this.getNumber());
		System.out.print("的");
		System.out.print(this.getType());
		System.out.print("列車，從");
		System.out.print(this.getStart());
		System.out.print("出發，終點站為");
		System.out.print(this.getDest());
		System.out.print("，票價共");
		System.out.print(this.getPrice());
		System.out.print("元\n");

	}

}
