import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class PasswordManager {
    private Map<String, String> emailPasswordMap;



    public PasswordManager() {
        emailPasswordMap = new HashMap<>();
    }

    public void addPassword(String email , String password  ) {
        if (validatePassword(email , password)) {
            emailPasswordMap.put(email, password);
        } else {
            System.out.println("The password is invalid.");
        }
    }

    public boolean validatePassword(String email , String password) {
        if (emailPasswordMap.containsKey(email)) {
            return emailPasswordMap.get(email).equals(password);
        }
        return false;

    }

}


