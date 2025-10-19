package sk.tuke.gamestudio.server.webservice;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sk.tuke.gamestudio.entity.UserHandle;
import sk.tuke.gamestudio.service.UserHandleException;
import sk.tuke.gamestudio.service.UserHandleService;

@RestController
@RequestMapping("/api/user")
public class UserServiceRest {
    @Autowired
    private UserHandleService userService;

    @PostMapping("/register")
    public void register(@RequestBody UserHandle user) throws UserHandleException {
        userService.registerUser(user);
    }

    @PostMapping("/login")
    public UserHandle login(@RequestBody UserHandle user) throws UserHandleException {
        return userService.login(user.getUsername(), user.getPassword());
    }
}
