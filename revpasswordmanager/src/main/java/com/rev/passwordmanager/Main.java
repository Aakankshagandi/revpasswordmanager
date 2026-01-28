package com.rev.passwordmanager;

import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static AuthService auth = new AuthService();
    static PasswordService ps = new PasswordService();
    static User currentUser;

    public static void main(String[] args) throws Exception {

        while (true) {
            System.out.println("\n==== RevPassword Manager ====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Forgot Password");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> register();
                case 2 -> login();
                case 3 -> recover();
                case 4 -> System.exit(0);
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void register() throws Exception {
        User u = new User();
        System.out.print("Username: ");
        u.setUsername(sc.nextLine());
        System.out.print("Email: ");
        u.setEmail(sc.nextLine());
        System.out.println("********\"Create a Password with criteria:  must have 8+ characters, including uppercase, lowercase, and numbers.\"****");
        System.out.print("Master Password: ");
        u.setMasterPassword(sc.nextLine());
        System.out.print("Security Question: ");
        u.setSecurityQuestion(sc.nextLine());
        System.out.print("Security Answer: ");
        u.setSecurityAnswer(sc.nextLine());

        auth.register(u);
        System.out.println("Registration successful!");
    }

    static void login() throws Exception {
        System.out.print("Username: ");
        String user = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();

        currentUser = auth.login(user, pass);
        if (currentUser == null) {
            System.out.println("Invalid credentials!");
            return;
        }

        dashboard();
    }

    static void recover() throws Exception {
        System.out.print("Username: ");
        String user = sc.nextLine();
        System.out.print("Security Answer: ");
        String ans = sc.nextLine();
        System.out.print("New Password: ");
        String newPass = sc.nextLine();

        if (auth.recover(user, ans, newPass))
            System.out.println("Password reset successful!");
        else
            System.out.println("Recovery failed!");
    }

    static void dashboard() throws Exception {
        while (true) {
            System.out.println("\n---- Password Vault ----");
            System.out.println("1. Add passwords");
            System.out.println("2. List Accounts");
            System.out.println("3. View Password");
            System.out.println("4. Update Password");
            System.out.println("5. Delete Password");
            System.out.println("6. Generate Strong Password");
            System.out.println("7. Logout");
            System.out.print("Choose option: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> addPassword();
                case 2 -> listPasswords();
                case 3 -> viewPassword();
                case 4 -> updatePassword();
                case 5 -> deletePassword();
                case 6 -> generatePassword();
                case 7 -> { return; }
                default -> System.out.println("Invalid option!");
            }
        }
    }

    static void addPassword() throws Exception {
        PasswordEntry p = new PasswordEntry();
        p.setUserId(currentUser.getId());
        System.out.print("Account Name: ");
        p.setAccountName(sc.nextLine());
        System.out.print("Account Username: ");
        p.setAccountUsername(sc.nextLine());
        System.out.print("Account Password: ");
        p.setAccountPassword(sc.nextLine());
        ps.add(p);
        System.out.println("Password saved!");
    }

    static void listPasswords() throws Exception {
        System.out.println("List of accounts:");
        List<PasswordEntry> list = ps.list(currentUser.getId());
        for (PasswordEntry p : list)
            System.out.println("- " + p.getAccountName());
    }

    static void viewPassword() throws Exception {
        System.out.print("Account name: ");
        String acc = sc.nextLine();
        System.out.print("Re-enter master password: ");
        String pass = sc.nextLine();

        if (!currentUser.getMasterPassword().equals(HashUtil.hash(pass))) {
            System.out.println("Wrong master password!");
            return;
        }

        PasswordEntry p = ps.get(currentUser.getId(), acc);
        if (p != null) {
            System.out.println("Username: " + p.getAccountUsername());
            System.out.println("Encrypted Password: " + p.getAccountPassword());
        } else {
            System.out.println("Account not found!");
        }
    }

    static void updatePassword() throws Exception {
        System.out.print("Account name: ");
        String acc = sc.nextLine();
        PasswordEntry p = ps.get(currentUser.getId(), acc);
        if (p == null) {
            System.out.println("Account not found!");
            return;
        }

        String otp = OtpService.generate();
        System.out.print("Enter OTP: ");
        String input = sc.nextLine();

        if (!OtpService.verify(input)) {
            System.out.println("Invalid OTP!");
            return;
        }

        System.out.print("New Password: ");
        String newPass = sc.nextLine();
        ps.update(p.getId(), newPass);
        System.out.println("Password updated!");
    }

    static void deletePassword() throws Exception {
        System.out.print("Account name: ");
        String acc = sc.nextLine();
        PasswordEntry p = ps.get(currentUser.getId(), acc);
        if (p != null) {
            ps.delete(p.getId());
            System.out.println("Password deleted!");
        } else {
            System.out.println("Account not found!");
        }
    }

    static void searchPassword() throws Exception {
        System.out.print("Keyword: ");
        String key = sc.nextLine().toLowerCase();
        List<PasswordEntry> list = ps.list(currentUser.getId());
        list.stream()
                .filter(p -> p.getAccountName().toLowerCase().contains(key))
                .forEach(p -> System.out.println("- " + p.getAccountName()));
    }

    static void generatePassword() {
        System.out.print("Length: ");
        int len = sc.nextInt();
        sc.nextLine();
        System.out.print("Include letters (true/false): ");
        boolean l = sc.nextBoolean();
        System.out.print("Include numbers (true/false): ");
        boolean n = sc.nextBoolean();
        System.out.print("Include symbols (true/false): ");
        boolean s = sc.nextBoolean();
        sc.nextLine();

        String pwd = PasswordGenerator.generate(len, l, n, s);
        System.out.println("Generated Password: " + pwd);
    }
}
