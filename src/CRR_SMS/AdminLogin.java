package CRR_SMS;

public class AdminLogin implements Login{
	private final String AdminUsername="VDSDK";
     private final String AdminPassword="25781";
    
	public boolean authenticate(String username, String password) {
        return username.equals(AdminUsername) && password.equals(AdminPassword);
    }

	@Override
	public void display() {
		
		
		
	}
	
}
