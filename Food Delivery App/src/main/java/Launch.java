import com.gov.daoimpl.UserDAOImpl;
import com.gov.model.User;

public class Launch {
	public static void main(String[] args) {
		
		String email="govardhan.apms@gmail.com";
		UserDAOImpl userDAOImpl = new UserDAOImpl();
		
		User user = userDAOImpl.getUser(email);
		
		System.out.println(user);
		
	}

}
