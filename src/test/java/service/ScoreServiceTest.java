package service;

import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.service.ScoreService;
import sk.tuke.gamestudio.service.ScoreServiceJDBC;
import org.junit.jupiter.api.Test;


import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ScoreServiceTest {
    private ScoreService scoreService = new ScoreServiceJDBC();

    @Test
    public void reset() {
        scoreService.reset();
        assertEquals(0, scoreService.getTopScores("Endless record beater").size());
    }

    @Test
    public void addScore() {
        scoreService.reset();
        var date = new Date();

        scoreService.addScore(new Score("Endless record beater","test",5000, date, "2x2"));

        var scores = scoreService.getTopScores("Endless record beater");
        assertEquals("Endless record beater", scores.get(0).getGame());
        assertEquals("test", scores.get(0).getPlayer());
        assertEquals(5000, scores.get(0).getPoints());
        assertEquals(date, scores.get(0).getPlayedOn());
    }

    @Test
    public void getTopScores() {
        scoreService.reset();
        var date = new Date();
        scoreService.addScore(new Score("Endless record beater","test1",8000, date, "2x2"));
        scoreService.addScore(new Score("Endless record beater","test2",7000, date, "3x3"));
        scoreService.addScore(new Score("Endless record beater","test3",6000, date, "4x4"));
        scoreService.addScore(new Score("Endless record beater","test4",5000, date, "5x5"));

        var scores = scoreService.getTopScores("Endless record beater");

        assertEquals(4, scores.size());

        assertEquals("Endless record beater", scores.get(0).getGame());
        assertEquals("test1", scores.get(0).getPlayer());
        assertEquals(8000, scores.get(0).getPoints());
        assertEquals(date, scores.get(0).getPlayedOn());

        assertEquals("Endless record beater", scores.get(1).getGame());
        assertEquals("test2", scores.get(1).getPlayer());
        assertEquals(7000, scores.get(1).getPoints());
        assertEquals(date, scores.get(1).getPlayedOn());

        assertEquals("Endless record beater", scores.get(2).getGame());
        assertEquals("test3", scores.get(2).getPlayer());
        assertEquals(6000, scores.get(2).getPoints());
        assertEquals(date, scores.get(2).getPlayedOn());
    }
}
