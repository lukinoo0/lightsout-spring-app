package sk.tuke.gamestudio.server.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.entity.Rating;
import sk.tuke.gamestudio.entity.UserHandle;
import sk.tuke.gamestudio.service.RatingException;
import sk.tuke.gamestudio.service.RatingService;

import javax.servlet.http.HttpSession;
import java.util.Date;

@Controller
public class RatingController {

    @Autowired
    RatingService ratingService;

    @PostMapping("/rating/endless")
    public String addRatingForEndless(@RequestParam("rating") int rating, Model model, HttpSession session) {
        UserHandle userHandle = (UserHandle) session.getAttribute("userHandle");
        if(userHandle != null){
            ratingService.setRating(new Rating(userHandle.getUsername(), rating, new Date(), "Endless"));
        }
        if(userHandle == null){
            return "nonsigned";
        }
        return "endless";
    }

    @PostMapping("/rating/progressive")
    public String addRatingForProgressive(@RequestParam("rating") int rating, Model model, HttpSession session) {
        UserHandle userHandle = (UserHandle) session.getAttribute("userHandle");
        if(userHandle != null){
            ratingService.setRating(new Rating(userHandle.getUsername(), rating, new Date(), "Progressive"));
        }
        if(userHandle == null){
            return "nonsigned";
        }
        return "main";
    }

    @GetMapping("/rating")
    public String showRatings(Model model, HttpSession session) {
        int endlessRating = ratingService.getAverageRating("Endless");
        int progressiveRating = ratingService.getAverageRating("Progressive");
        model.addAttribute("endlessRating",endlessRating);
        model.addAttribute("progressiveRating",progressiveRating);
        return "rating";
    }

    @PostMapping("/rating/findrating")
    public String findRating(@RequestParam("name") String name, @RequestParam("posting-mode") int postingMode, Model model, HttpSession session) {
        try {
            int ratingByPlayer = 0;
            if (postingMode == 1) {
                ratingByPlayer = ratingService.getRating("Progressive", name);
            } else if (postingMode == 0) {
                ratingByPlayer = ratingService.getRating("Endless", name);
            }
            model.addAttribute("name", name);
            model.addAttribute("ratingByPlayer", ratingByPlayer);
            return "ratingbyplayer";
        } catch (RatingException ex) {
            // Handle case where no record is found using JPA
            model.addAttribute("errorMessage", "No record found for the given name and posting mode");
            return "errorpage";
        } catch (Exception ex) {
            // Handle any other exceptions that may occur
            model.addAttribute("errorMessage", "An error occurred while processing your request");
            return "errorpage";
        }
    }

    @PostMapping("/rating/goback")
    public String goBack(Model model, HttpSession session) {
        return "rating";
    }

}
