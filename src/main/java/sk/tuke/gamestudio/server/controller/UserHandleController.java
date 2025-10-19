package sk.tuke.gamestudio.server.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import sk.tuke.gamestudio.entity.UserHandle;
import sk.tuke.gamestudio.service.UserHandleException;
import sk.tuke.gamestudio.service.UserHandleService;

import javax.servlet.http.HttpSession;

@Controller
public class UserHandleController {

    @Autowired
    private UserHandleService userHandleService;

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("userHandle", new UserHandle());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute("userHandle") UserHandle userHandle, BindingResult result) {
        if (result.hasErrors()) {
            return "register";
        }

        try {
            userHandleService.registerUser(userHandle);
        } catch (UserHandleException e) {
            result.rejectValue("username", "error.userHandle", e.getMessage());
            return "register";
        }

        return "redirect:/login";
    }

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam("username") String username,
                            @RequestParam("password") String password,
                            HttpSession session,
                            Model model) {
        try {
            UserHandle userHandle = userHandleService.login(username, password);
            session.setAttribute("userHandle", userHandle);
            return "main";
        } catch (UserHandleException e) {
            model.addAttribute("error", e.getMessage());
            return "login";
        }
    }




    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.removeAttribute("userHandle");
        return "redirect:/login";
    }

    @GetMapping("/main")
    public String main() {
        return "main";
    }

    @PostMapping("/main")
    public String main1() {
        return "main";
    }
}

