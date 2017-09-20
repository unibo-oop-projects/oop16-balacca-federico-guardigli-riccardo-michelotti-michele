package model;

public class Login {
	
	private final String ADMINUSR = "admin";
	private final String ADMINPWD = "password";
	private static Login istance=null;
	
	private Login() {
		
	}
	
	public static Login getIstance() {
        synchronized (ShopImpl.class) {
            if(istance==null){
                    istance = new Login();
            }
        }
        return istance;
    }
	
	public boolean match(String usr, String pwd) {
		if(this.ADMINUSR==usr && this.ADMINPWD==pwd) {
			return true;
		}
		return false;
	}

}
