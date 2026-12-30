package bean;

public class LoginBean {
    private String email;
    private String password;

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public void setEmail(String email){
        if(email == null || email.trim().isEmpty()){
            throw new IllegalArgumentException("Email vuota");
        } else if (!email.trim().matches("^[\\w.-]+@[\\w-]+\\.[a-zA-Z]{2,}$")) {
            throw new IllegalArgumentException("Formato email non valido");
        } else {
            this.email = email.trim();
        }
    }

    public void setPassword(String password){
        if(password == null || password.trim().isEmpty()){
            throw new IllegalArgumentException("Password vuota");
        } else {
            this.password = password;
        }
    }

}
