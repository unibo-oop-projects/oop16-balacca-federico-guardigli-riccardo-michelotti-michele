package model;

public class Login {
	
	private static final String adminUsr = "admin";
	private static final String adminPwd = "password";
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
		if(this.adminUsr==usr && this.adminPwd==pwd) {
			return true;
		}
		return false;
	}

}
