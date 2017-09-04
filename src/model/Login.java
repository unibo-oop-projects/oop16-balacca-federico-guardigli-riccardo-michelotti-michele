package model;

import java.util.Map;

public interface Login {
	
	public void addNewUsr();
	
	public void removeUsr(String user, String password);
	
	public void setPath();
	
	public void serializeMapUsr();
	 
	public Map<String,String> getLoginList();

}
