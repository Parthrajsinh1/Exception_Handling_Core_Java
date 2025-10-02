package com.exceptionhandling;

class date {
	private int day,month,year;
	
	date(){
		
	}

	public void setDay(int day) {
		if(day<=0 || day>31)
			throw new RuntimeException("Enter Day between 1 to 31"); // -> generate unchecked exception using "throw" new.
		this.day = day;
	}

	public void setMonth(int month) {
		if(month<=0 || month>12)
			throw new RuntimeException(); // -> generate an unchecked exception.
		this.month = month;
	}

	public void setYear(int year) {
		if(year<=1900 || year>2100)
			throw new RuntimeException(); // -> generate an unchecked exception.
		this.year = year;
	}

	@Override
	public String toString() {
		return "date [day=" + day + ", month=" + month + ", year=" + year + "]";
	}
	
	
}

public class Throw {

	public static void main(String[] args) {
		date d = new date();
		d.setDay(-1);
		d.setMonth(11);
		d.setYear(2011);
		System.out.println(d);
	}

}
