package sk.tuke.gamestudio.server.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.entity.UserHandle;
import sk.tuke.gamestudio.game.lightsout.core.*;
import sk.tuke.gamestudio.service.ScoreService;
import sk.tuke.gamestudio.service.UserHandleService;

import javax.servlet.http.HttpSession;
import java.util.Date;

@Controller
public class LightsOutController {

    private Field field;

    private Light light;
    @Autowired
    private ScoreService scoreService;
    @Autowired
    private Player player;

    int level = 0;
    int progressiveRow = 1, progressiveColumn = 1;
    boolean progressive= false;

    int steps = 0;

    @Autowired
    private UserHandleService userHandleService;

    public LightsOutController() {
        field = new Field();
        light = new Light();
    }

    @GetMapping("/lightsout")
    public String lightsOut(Model model, HttpSession session) {

        field.setState(GameState.IN_PROGRESS);
        model.addAttribute("field", field);
        model.addAttribute("steps", steps);
        return "lightsout";
    }


    //main game cycle
    @PostMapping("/lightsout")
    public String handleMove(Model model, @RequestParam int row, @RequestParam int column, HttpSession session) {
        UserHandle userHandle = (UserHandle) session.getAttribute("userHandle");
        steps++;
        field.isSolved(field.getLights(), field.getRows(), field.getColumns());
        field.isLost(steps, field.getColumns(), field.getRows());
        if(field.getState()!=GameState.WON){
            light.changeState(field.getLights(), row, column, field.getRows()-1, field.getColumns()-1);
            model.addAttribute("field", field);
            model.addAttribute("steps", steps);
        }
        field.isSolved(field.getLights(), field.getRows(), field.getColumns());

        if(progressive == true && field.getState() == GameState.WON){
            level++;
            progressiveRow++;
            progressiveColumn++;
            player.setStepsCount(steps);
            if(userHandle != null){
                scoreService.addScore(new Score("Progressive", userHandle.getUsername(), player.getScore(), new Date(), player.getBoardSize(field.getRows(), field.getColumns())));
            }
            createProgressiveModeGame(model, session);
            return "lightsout";
        }

        if(progressive == false && field.getState() == GameState.WON){
            player.setStepsCount(steps);
            if (userHandle != null) {
                scoreService.addScore(new Score("Endless", userHandle.getUsername(), player.getScore(), new Date(), player.getBoardSize(field.getRows(), field.getColumns())));
            }
            model.addAttribute("score", player.getScore());
            model.addAttribute("steps", steps);
            player.resetStats();
            field.setState(GameState.IN_PROGRESS);
            steps = 0;
            return "win";
        }
        field.isLost(steps, field.getColumns(), field.getRows());
        if(progressive == false && field.getState() == GameState.LOST){
            player.setStepsCount(steps);
            player.resetStats();
            field.setState(GameState.IN_PROGRESS);
            steps = 0;
            return "lost";
        }

        if(progressive == true && field.getState() == GameState.LOST){
            player.setStepsCount(steps);
            player.resetStats();
            field.setState(GameState.IN_PROGRESS);
            steps = 0;
            level = 0;
            return "lost2";
        }


        field.getLights();
        return "lightsout";
    }


    @GetMapping("/lightsout/endless")
    public String endless(Model model, HttpSession session) {
        session.setAttribute("customField", field);
        steps=0;
        return "endless";
    }

    @PostMapping("/lightsout/endless")
    public String createEndlessModeGame(Model model, @RequestParam int rows, HttpSession session) {
        progressive=false;
        field.generate(rows, rows);
        field.setRows(rows);
        field.setColumns(rows);
        player.setLightsCount(field.getLightsCount());
        player.setRows(field.getRows());
        player.setColumns(field.getColumns());
        player.setStepsCount(steps);
        session.setAttribute("customField", field);

        return "redirect:/lightsout";
    }

    @GetMapping("/lightsout/progressive")
    public String createProgressiveModeGame(Model model, HttpSession session) {
        steps=0;
        progressive = true;
        player.resetStats();
        field.generate(level,progressiveRow+1, progressiveColumn+1);
        field.setRows(progressiveRow+1);
        field.setColumns(progressiveColumn+1);
        player.setRows(field.getRows());
        player.setColumns(field.getColumns());
        player.setLightsCount(field.getLightsCount());
        player.setStepsCount(steps);
        session.setAttribute("customField", field);

        return "redirect:/lightsout";
    }








}
