package com.rev.passwordmanager;

import java.util.List;

public class PasswordService {
    private PasswordDAO dao = new PasswordDAO();

    public void add(PasswordEntry p) throws Exception {
        p.setAccountPassword(HashUtil.hash(p.getAccountPassword()));
        dao.save(p);
    }

    public List<PasswordEntry> list(int userId) throws Exception {
        return dao.findAll(userId);
    }

    public PasswordEntry get(int userId, String acc) throws Exception {
        return dao.findByAccount(userId, acc);
    }

    public void update(int id, String newPass) throws Exception {
        dao.update(id, HashUtil.hash(newPass));
    }

    public void delete(int id) throws Exception {
        dao.delete(id);
    }
}

