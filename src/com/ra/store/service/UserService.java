package com.ra.store.service;

import com.ra.store.DAO.UserDAO;
import com.ra.store.model.User;
import com.ra.store.util.PasswordUtil;

public class UserService {
    private final UserDAO userDAO=new UserDAO();

    /*
    Dky tk moi
        -ktra email trung
        -ma hoa mk
        -gan role Customer
     */
    public boolean register(User user) {
        User existedUser= userDAO.findByEmail(user.getEmail());
        if(existedUser!=null){
            System.out.println("Email đã tồn tại");
            return false;
        }

        // ma hoa mk trc luuw
        String hashedPassword= PasswordUtil.hashPassword(user.getPassword());
        user.setPassword(hashedPassword);

        // mac dinh dky la customer
        user.setRole("CUSTOMER");

        return userDAO.insert(user);
    }

    /*
    Dnhap he thong
        -tim user theo email
        -ktra passwod
     */
    public User login(String email, String password) {
        User user=userDAO.findByEmail(email);
        if(user==null){
            return null;
        }

        boolean isMatch= PasswordUtil.checkPassword(password, user.getPassword());
        if(isMatch){
            return user;
        }
        return null;
    }

    // dung de ktra trung email khi register() ben AuthManagement
    public User findByEmail(String email) {
        return userDAO.findByEmail(email);
    }
}
