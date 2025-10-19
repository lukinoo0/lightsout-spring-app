package sk.tuke.gamestudio.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import java.io.Serializable;
import java.util.Date;
@Entity
@NamedQuery( name = "Comment.getComments", query = "SELECT s FROM Comment s WHERE s.game=:game ORDER BY s.commentedon DESC")
@NamedQuery( name = "Comment", query = "DELETE FROM Comment")
public class Comment implements Serializable {
    @Id
    @GeneratedValue
    private int ident; //identifikator
    private String player;
    private String commentary;
    private String game;
    private Date commentedon;
    public Comment(){}
    public Comment(String player, String commentary, String game, Date commentedon){
        this.player = player;
        this.commentary = commentary;
        this.game = game;
        this.commentedon= commentedon;
    }

    public String getPlayer() {
        return player;
    }

    public void setPlayer(String player) {
        this.player = player;
    }

    public String getCommentary() {
        return commentary;
    }

    public void setCommentary(String commentary) {
        this.commentary = commentary;
    }

    public String getGame() {
        return game;
    }

    public void setGame(String game) {
        this.game = game;
    }

    public Date getCommentedon() {
        return commentedon;
    }

    public void setCommentedon(Date commentedon) {
        this.commentedon = commentedon;
    }

    public int getIdent() {
        return ident;
    }

    public void setIdent(int ident) {
        this.ident = ident;
    }
}
