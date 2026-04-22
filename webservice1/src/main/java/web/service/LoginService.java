package web.service;

public class LoginService {

    public static boolean login(String username, String password, String dob) {

        if (username == null || password == null || dob == null) {
            return false;
        }

        if (username.trim().isEmpty() || password.trim().isEmpty() || dob.trim().isEmpty()) {
            return false;
        }

        if (username.equals("ahsan") && password.equals("ahsan_pass") && dob.equals("2000-01-01")) {
            return true;
        }

        return false;
    }
}