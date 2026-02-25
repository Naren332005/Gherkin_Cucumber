package support;

public class LoginResponse {
 private final String status;
 private final String message;
  public  LoginResponse(String status,String message) {
	  this.status=status;
	  this.message=message;
	  
	  
  }
  public String getMessage() {
	  return status;
	  
  }
  public String toString() {
	  return message;
}
}
