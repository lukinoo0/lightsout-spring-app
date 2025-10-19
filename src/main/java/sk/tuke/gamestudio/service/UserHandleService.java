package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.UserHandle;

public interface UserHandleService {
    void registerUser(UserHandle user) throws UserHandleException;
    UserHandle login(String username, String password) throws UserHandleException;

}
