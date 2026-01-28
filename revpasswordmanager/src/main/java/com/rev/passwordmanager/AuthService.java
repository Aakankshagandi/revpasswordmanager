package com.rev.passwordmanager;

//login,register,authentication logic
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
public class AuthService {
    private static final Logger logger = LogManager.getLogger(AuthService.class);
    private UserDAO dao = new UserDAO();

    public void register(User u) throws Exception {
        u.setMasterPassword(HashUtil.hash(u.getMasterPassword()));
        u.setSecurityAnswer(HashUtil.hash(u.getSecurityAnswer()));
        dao.save(u);
        logger.info("User registered: {}", u.getUsername());
    }

    public User login(String username, String password) throws Exception {
        User u = dao.findByUsername(username);
        if (u != null && u.getMasterPassword().equals(HashUtil.hash(password))) {
            logger.info("Login success: {}", username);
            return u;
        }
        return null;
    }

    public boolean recover(String username, String answer, String newPass) throws Exception {
        User u = dao.findByUsername(username);
        if (u != null && u.getSecurityAnswer().equals(HashUtil.hash(answer))) {
            dao.updatePassword(u.getId(), HashUtil.hash(newPass));
            logger.info("Password recovered: {}", username);
            return true;
        }
        return false;
    }
}