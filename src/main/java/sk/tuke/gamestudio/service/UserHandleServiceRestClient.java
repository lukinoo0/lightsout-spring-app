package sk.tuke.gamestudio.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.client.RestTemplate;
import sk.tuke.gamestudio.entity.UserHandle;

public class UserHandleServiceRestClient implements UserHandleService {
    private final String url = "http://localhost:8080/api/user";
    @Autowired
    //private RestTemplate restTemplate;
    private RestTemplate restTemplate = new RestTemplate();
    @Override
    public void registerUser(UserHandle user) throws UserHandleException {
        restTemplate.postForEntity(url, user, UserHandle.class);
    }

    @Override
    public UserHandle login(String username, String password) throws UserHandleException {
        return null;
    }
}
