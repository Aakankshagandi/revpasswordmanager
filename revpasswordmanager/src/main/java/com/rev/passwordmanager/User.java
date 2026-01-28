package com.rev.passwordmanager;

public class User {
    private int id;
    private String username;
    private String email;
    private String masterPassword;
    private String securityQuestion;
    private String securityAnswer;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) {
        if (username == null || username.trim().isEmpty()){
            throw new IllegalArgumentException("Username cannot be empty or null");
        }
        else{
            this.username = username; }}

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMasterPassword() { return masterPassword; }
    public void setMasterPassword(String masterPassword) {
        this.masterPassword = masterPassword;
    }

    public String getSecurityQuestion() { return securityQuestion; }
    public void setSecurityQuestion(String securityQuestion) { this.securityQuestion = securityQuestion; }

    public String getSecurityAnswer() { return securityAnswer; }
    public void setSecurityAnswer(String securityAnswer) { this.securityAnswer = securityAnswer; }
}
