package sk.tuke.gamestudio.server.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.service.ScoreService;

import java.util.List;

@Controller
public class ScoreController {
    @Autowired
    private ScoreService scoreService;

    @GetMapping("/scores/endless")
    public String showTopScoresEndless(Model model) {
        List<Score> topScores = scoreService.getTopScores("Endless");
        model.addAttribute("topScores", topScores);
        System.out.println(topScores);
        return "scores";
    }

    @GetMapping("/scores/progressive")
    public String showTopScoresProgressive(Model model) {
        List<Score> topScores = scoreService.getTopScores("Progressive");
        model.addAttribute("topScores", topScores);
        System.out.println(topScores);
        return "scores";
    }
}
