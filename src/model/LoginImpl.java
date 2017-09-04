package model;

import java.io.IOException;
import java.util.Map;

public class LoginImpl implements Login {
	
	private String usr;
	private String pwd;
	private Map<String,String> usrMap;
	private String loginPath;

	public LoginImpl(String user, String password) {
		this.usr=user;
		this.pwd=password;
	}
	
	public void addNewUsr() {
		usrMap.put(usr, pwd);
	}
	
	public void removeUsr(String user, String password) {
		usrMap.remove(user, password);
	}
	
	public void setPath() {
		// TODO Auto-generated method stub
		this.loginPath=System.getProperty("user.home")+"/ShopAssistant";
	}
	
	public void serializeMapUsr() {
		// TODO Auto-generated method stub
		try {
			SerializationUtil.serialize(usrMap,loginPath) ;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public Map<String,String> getLoginList() {
			try {
				usrMap.putAll((Map<? extends String, ? extends String>) SerializationUtil.deserialize(loginPath));
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return this.usrMap;
		}

}

