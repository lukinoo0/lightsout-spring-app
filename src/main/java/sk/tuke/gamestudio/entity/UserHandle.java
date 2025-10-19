package sk.tuke.gamestudio.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQuery;


@Entity
@NamedQuery(name = "User.GetUsernames", query = "SELECT username FROM UserHandle")
@NamedQuery(name = "User.GetPasswords", query = "SELECT password FROM UserHandle WHERE username = :username")
public class UserHandle {
    @Id
    @GeneratedValue
    private int ident; //identifikator
    private String username;
    private String password;

    public UserHandle(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public UserHandle() {

    }


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getIdent() {
        return ident;
    }

    public void setIdent(int ident) {
        this.ident = ident;
    }
}
