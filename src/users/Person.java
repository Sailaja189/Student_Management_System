package users;

//Abstraction
public abstract class Person {
	
	protected String usname;
	
	public Person(String usname) {
		this.usname = usname;
		
	}
	
	//Abstraction method
	public abstract void role();
	

}
