package com.exceptionhandling;

class ChairNotFoundException extends Exception{ //->checked 
	public ChairNotFoundException() {
		
	}
	public ChairNotFoundException(String message) {
		super(message);
	
}
}
class house{
	int table,chair;
	
	public house() {
		
	}

	public void setTable(int table) throws Exception {
		if(table>5)
			throw new Exception(); //-> checked exception
		this.table = table;
	}

	public void setChair(int chair)throws Exception {
		if(chair<0)
			throw new ChairNotFoundException("Chair must have somewhere !");
		this.chair = chair;
	}

	@Override
	public String toString() {
		return "house [table=" + table + ", chair=" + chair + "]";
	}
	
}

public class CustomChecked {

	public static void main(String[] args) {
		
		house h = new house();
		try {		//-> must write try catch other wise navigate to main and caught by jvm.
		h.setTable(2);
		h.setChair(-2);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		System.out.println(h);
	}

}
