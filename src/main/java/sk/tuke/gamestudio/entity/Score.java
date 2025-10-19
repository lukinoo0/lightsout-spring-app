package sk.tuke.gamestudio.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import java.util.Date;

@Entity
@NamedQuery( name = "Score.getTopScores", query = "SELECT s FROM Score s WHERE s.game=:game ORDER BY s.points DESC")
@NamedQuery( name = "Score.resetScores", query = "DELETE FROM Score")
public class Score{
    @Id
    @GeneratedValue
    private int ident; //identifikator
    private String game;

    private String player;

    private int points;

    private Date playedOn;

    private String boardsize;

    public Score(){

    }
    public Score(String game, String player, int points, Date playedOn, String boardSize) {
        this.game = game;
        this.player = player;
        this.points = points;
        this.playedOn = playedOn;
        this.boardsize = boardSize;
    }

    public String getGame() {
        return game;
    }

    public void setGame(String game) {
        this.game = game;
    }

    public String getPlayer() {
        return player;
    }

    public void setPlayer(String player) {
        this.player = player;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public Date getPlayedOn() {
        return playedOn;
    }

    public void setPlayedOn(Date playedOn) {
        this.playedOn = playedOn;
    }

    @Override
    public String toString() {
        return "Score{" +
                "game='" + game + '\'' +
                ", player='" + player + '\'' +
                ", points=" + points +
                ", playedOn=" + playedOn +
                ", player='" + boardsize + '\'' +
                '}';
    }

    public String getBoardsize() {
        return boardsize;
    }

    public int getIdent() {
        return ident;
    }

    public void setIdent(int ident) {
        this.ident = ident;
    }
}
