package api.endpoints;

/*
base_url	https://petstore.swagger.io/v2

Create User(post)	 https://petstore.swagger.io/v2/user
Get User (get)		https://petstore.swagger.io/v2user/{username}
Update User(put)	https://petstore.swagger.io/v2user/{username}
Delete User (delete)	https://petstore.swagger.io/v2user/{username}

*/

public class Routes {
	
	public static String base_url= "https://petstore.swagger.io/v2";
	
	//User Module
	
	public static String post_user = base_url+"/user";
			
	public static String get_user = base_url+"/user/{username}";
	
	public static String update_user = base_url+"/user/{username}";
	
	public static String delete_user = base_url+"/user/{username}";
	
	//Store Module
	
	
	//Pet Module

}
