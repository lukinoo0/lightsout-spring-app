package sk.tuke.gamestudio.entity;

import javax.persistence.GeneratedValue;
import javax.persistence.Id;

public class Level {
    @Id
    @GeneratedValue
    private int ident; //identifikator
    private String fieldSize;
    private int level;
    private boolean[][] field;

    public Level(){};
    public Level(String fieldSize, int level, boolean[][] field) {
        this.fieldSize = fieldSize;
        this.level = level;
        this.field = field;
    }

    public String getFieldSize() {
        return fieldSize;
    }

    public int getLevel() {
        return level;
    }

    public boolean[][] getField() {
        return field;
    }

    public int getIdent() {
        return ident;
    }

    public void setIdent(int ident) {
        this.ident = ident;
    }
}

