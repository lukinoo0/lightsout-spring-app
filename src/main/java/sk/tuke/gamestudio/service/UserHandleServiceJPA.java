package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.UserHandle;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;
@Transactional
public class UserHandleServiceJPA implements UserHandleService {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void registerUser(UserHandle userHandle) throws UserHandleException {
        List<UserHandle> existingUsers = entityManager.createQuery("SELECT u FROM UserHandle u WHERE u.username = :username", UserHandle.class)
                .setParameter("username", userHandle.getUsername())
                .getResultList();

        if (!existingUsers.isEmpty()) {
            throw new UserHandleException("Username already exists");
        }

        entityManager.persist(userHandle);
    }


    @Override
    public UserHandle login(String username, String password) throws UserHandleException {
        List<String> passwords = entityManager.createNamedQuery("User.GetPasswords", String.class)
                .setParameter("username", username)
                .getResultList();

        if (passwords.isEmpty()) {
            throw new UserHandleException("User not found");
        }

        String storedPassword = passwords.get(0);
        if (!storedPassword.equals(password)) {
            throw new UserHandleException("Invalid password");
        }

        List<UserHandle> users = entityManager.createQuery("SELECT u FROM UserHandle u WHERE u.username = :username", UserHandle.class)
                .setParameter("username", username)
                .getResultList();

        if (users.isEmpty()) {
            throw new UserHandleException("User not found");
        }

        return users.get(0);
    }



}
