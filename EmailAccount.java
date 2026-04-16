class EmailAccount {

    private int userId;
    private String userName;
    private String email;
    private String password;
    private String recoveryEmail;
    private long phone;

    public EmailAccount() {

    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getUserId() {
        return this.userId;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return this.email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return this.password;
    }

    public void setRecoveryEmail(String recoveryEmail) {
        this.recoveryEmail = recoveryEmail;
    }

    public String getRecoveryEmail() {
        return this.recoveryEmail;
    }

    public void setPhone(long phone) {
        this.phone = phone;
    }

    public long getPhone() {
        return this.phone;
    }
}