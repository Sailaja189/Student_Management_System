package users;

public class NUser extends Person {
	
	public NUser(String usname) {
		super(usname);
	}
	
	@Override
	public void role() {
		System.out.println("Welcome User: "+usname);
	}

}
