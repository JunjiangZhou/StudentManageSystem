public class User {
    private String id;
    private String password;
    private String IDCardNum;
    private String phoneNum;

    public User() {
    }

    public User(String id, String password, String IDCardNum, String phoneNum) {
        this.id = id;
        this.password = password;
        this.IDCardNum = IDCardNum;
        this.phoneNum = phoneNum;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getIDCardNum() {
        return IDCardNum;
    }

    public void setIDCardNum(String IDCardNum) {
        this.IDCardNum = IDCardNum;
    }

    public String getPhoneNum() {
        return phoneNum;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }
}
