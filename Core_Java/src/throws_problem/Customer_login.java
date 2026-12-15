package throws_problem;

class LoginException extends Exception {
    String msg;

    LoginException(String msg) {
        this.msg = msg;
    }

    public String getMsg() {
        return msg;
    }
}

class Login {
    static void checkPassword(String password)
            throws LoginException {
        if (password.equals("Java123")) {
            System.out.println("Login Successful");
        } else {
            throw new LoginException("Invalid Password");
        }
    }
}

public class Customer_login {
    public static void main(String[] args) {
        try {
            Login.checkPassword("Java456");
        } catch (LoginException l) {
            System.out.println(l.getMsg());
        }
    }
}
