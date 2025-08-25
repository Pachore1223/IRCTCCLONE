public class User {


    private  String userName;

    private  String password;

    private  String fullname;

    private  String contact;

    public User(String contact, String fullname, String password, String userName) {
        this.contact = contact;
        this.fullname = fullname;
        this.password = password;
        this.userName = userName;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }


    @Override
    public String toString() {
        return fullname + " ("+userName+")";
    }

}
