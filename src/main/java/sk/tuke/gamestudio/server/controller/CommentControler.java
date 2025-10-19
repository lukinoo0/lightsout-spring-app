package sk.tuke.gamestudio.server.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.entity.UserHandle;
import sk.tuke.gamestudio.service.CommentService;

import javax.servlet.http.HttpSession;
import java.util.Date;
import java.util.List;

@Controller
public class CommentControler {

    @Autowired
    CommentService commentService;

    @GetMapping("/comments/endless")
    public String showTopScoresEndless(Model model) {
        List<Comment> comments = commentService.getComments("Endless");
        model.addAttribute("comments", comments);
        System.out.println(comments);
        return "comments";
    }

    @GetMapping("/comments/progressive")
    public String showTopScoresProgressive(Model model) {
        List<Comment> comments = commentService.getComments("Progressive");
        model.addAttribute("comments", comments);
        return "comments";
    }

    @PostMapping("/comments")
    public String addCommentEndless(@RequestParam("commentary") String comment, @RequestParam("posting-mode") int postingMode, Model model, HttpSession session) {
        UserHandle userHandle = (UserHandle) session.getAttribute("userHandle");
        if(userHandle == null){
            return "nonsigned";
        }
        if(postingMode == 1){
            commentService.addComment(new Comment(userHandle.getUsername(),comment, "Progressive", new Date()));
            return "redirect:/comments/progressive";
        } else if (postingMode == 0){
            commentService.addComment(new Comment(userHandle.getUsername(),comment, "Endless", new Date()));
            return "redirect:/comments/endless";
        }

        return "redirect:/comments";
    }
}
