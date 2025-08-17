package Utils;
//enum is a collection of variables and Methods
public enum ApiResources {
	
	viewusersAPI("/api/users");
	
	private String resource;
	
	ApiResources(String val) {
		// TODO Auto-generated constructor stub
		this.resource = val;
	}
	
	public String getResource() {
		return resource;
	}


}
