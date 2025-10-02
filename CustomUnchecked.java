package com.exceptionhandling;

class IncorrectTimeException extends RuntimeException{  //-> unchecked 
	public IncorrectTimeException() {
		// TODO Auto-generated constructor stub
	}
	public IncorrectTimeException(String message) {
		super(message); //-> go to run time exception
	}
	
}

class time{
	private int hr,min;
	
	public time() {
		// TODO Auto-generated constructor stub
	}
	
	public void setHr(int hr) {
		if(hr<=0 || hr>23)
			throw new IncorrectTimeException("Hours are in between 0 to 23"); //-> create pram ctor
		this.hr=hr;
	}

	public void setMin(int min) { //-> no need of throws
		if(min<=0 || min>59)
			throw new IncorrectTimeException("oop");
		this.min = min;
	}

	@Override
	public String toString() {
		return "time [hr=" + hr + ", min=" + min + "]";
	}

}

public class CustomUnchecked {

	public static void main(String[] args) {
	
		time t = new time();
		try {
		t.setHr(1); // -> no need of try catch cuz of unchecked but write if you want to execute whole code
		t.setMin(-0);
		}
		catch(IncorrectTimeException e)
		{
			e.printStackTrace();
		}
		System.out.println(t);
	}

}
