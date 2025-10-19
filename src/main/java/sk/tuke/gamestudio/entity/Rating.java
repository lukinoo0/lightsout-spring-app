package sk.tuke.gamestudio.entity;


import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import java.util.Date;
@Entity
@NamedQuery( name = "Rating.getAverageRating", query = "SELECT s FROM Score s WHERE s.game=:game ORDER BY s.points DESC")
@NamedQuery( name = "Rating.resetRatings", query = "DELETE FROM Rating ")
public class Rating {
    @Id
    @GeneratedValue
    private int ident; //identifikator
    private int rating=0;

    private String player="";

    private Date ratedon;
    private String game;

    public String getGame() {
        return game;
    }

    public void setGame(String game) {
        this.game = game;
    }

    public Rating(){}
    public Rating(String player, int rating, Date ratedon, String game) {
        this.player = player;
        this.rating = rating;
        this.ratedon = ratedon;
        this.game = game;
    }

    public int getRating() {
        return rating;
    }

    public String getPlayer() {
        return player;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public void setPlayer(String player) {
        this.player = player;
    }

    public Date getRatedon() {
        return ratedon;
    }

    public void setRatedon(Date ratedOn) {
        this.ratedon = ratedOn;
    }

    public int getIdent() {
        return ident;
    }

    public void setIdent(int ident) {
        this.ident = ident;
    }
}
