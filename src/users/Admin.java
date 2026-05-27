package users;

public class Admin extends Person {
	public Admin(String usname) {
		super(usname);
	}
	
	@Override
	public void role() {
		System.out.println("Welcome to Admin:"+usname);
	}

}
