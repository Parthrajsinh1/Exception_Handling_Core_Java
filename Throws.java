package com.exceptionhandling;

class date1 {
	private int day, month, year;

	date1() {

	}

	public void setDay(int day) throws Exception {
		if (day <= 0 || day > 31)
			throw new Exception(); // -> generate checked exception and navigate to caller method
		this.day = day;
	}

	public void setMonth(int month) throws Exception {
		if (month <= 0 || month > 12)
			throw new Exception("Enter Months between 1 to 12"); // -> generate an checked exception.
		this.month = month;
	}

	public void setYear(int year) throws Exception {
		if (year <= 1900 || year > 2100)
			throw new Exception(); // -> generate an checked exception.
		this.year = year;
	}

	@Override
	public String toString() {
		return "date [day=" + day + ", month=" + month + ", year=" + year + "]";
	}

}

public class Throws {

	public static void main(String[] args) {
		date1 d = new date1();
		try {
			d.setDay(1);
			d.setMonth(111);
			d.setYear(2011);
		} catch (Exception e) {

			e.printStackTrace();
		}
		System.out.println(d);
	}

}
