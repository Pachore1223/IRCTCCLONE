import javax.security.auth.login.LoginContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {

    private Map<String, User> userMap = new HashMap<>();
    private User CurrentUser = null;


    public boolean registerUser(String userName, String password, String fullName, String contact) {
        if (userMap.containsKey(userName.equalsIgnoreCase(userName) &&
                userMap.containsKey(password.equalsIgnoreCase(password)))) {
            System.out.println("user is Already exist Try Another one");
            return false;

        }
        User user = new User(userName, password, fullName, contact);
        userMap.put(userName, user);
        System.out.println("User Registration Sucessfully");
        return true;
    }

    public boolean loginUser(String userName, String password) {
        if (!userMap.containsKey(userName)) {
            System.out.println("User not Found this name ");
            return false;
        }
        User user = userMap.get(userName);
        if (!user.getPassword().equals(password)) {
            System.out.println("Incorect password ");
            return false;
        }
        CurrentUser = user;
        System.out.println("welcome to " + CurrentUser.getFullname());
        return true;

    }

    public void logoutUser() {
        if (CurrentUser != null) {
            System.out.println("Logout user" + CurrentUser.getFullname());
        }
        CurrentUser = null;

    }

    public User getCurrentUser() {
        return CurrentUser;
    }

    public boolean islogin() {

        if (CurrentUser != null) {
            System.out.println("User login sucessfully");

        }
        return false;
    }
}
