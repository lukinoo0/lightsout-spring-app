package service;

import sk.tuke.gamestudio.entity.Rating;
import sk.tuke.gamestudio.service.RatingService;
import sk.tuke.gamestudio.service.RatingServiceJDBC;
import org.junit.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RatingServiceTest {

    private RatingService ratingService = new RatingServiceJDBC();

    @Test
    public void reset() {
        ratingService.reset();
        assertEquals(0, ratingService.getAverageRating("Endless record beater"));
    }

    @Test
    public void addRating() {
        var date = new Date();
        ratingService.reset();

        ratingService.setRating(new Rating("test",2, date , "Endless record beater"));
        int rating = ratingService.getRating("Endless record beater", "test");
        assertEquals(2, rating);
    }
    @Test
    public void showAverageRating() {
        var date = new Date();
        ratingService.reset();

        ratingService.setRating(new Rating("test",2, date , "Endless record beater"));
        ratingService.setRating(new Rating("test1",5, date , "Endless record beater"));
        ratingService.setRating(new Rating("test2",2, date , "Endless record beater"));

        int rating = ratingService.getAverageRating("Endless record beater");
        assertEquals(3, rating);
    }
}
