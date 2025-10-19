package sk.tuke.gamestudio.game.lightsout.core;

public class Player {
    private int gameplay=0;
    private String name;
    private int stepsCount=0;
    private double time=0;
    private int maximumLightsOn=0;
    private int score=0;

    private int level=0;

    private int lightsCount =0;

    private String boardsize="";

    public void resetStats(){
        stepsCount=0;
        time=0;
        maximumLightsOn=0;
        lightsCount =0;
        gameplay=0;
    }

    private int rows;
    private int columns;
    public void setMaximumLightsOn(int maximumLightsOn) {
        this.maximumLightsOn = maximumLightsOn;
    }

    public int getScore() {
        score();
        return score;
    }

    public void score(){
        score= (int) (1000*lightsCount*(rows*columns)/(1+stepsCount*2));
    }

    public void setLightsCount(int lightsCount) {
        this.lightsCount = lightsCount;
    }

    public void increaseStepsCount(){
        stepsCount++;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getStepsCount() {
        return stepsCount;
    }

    public void setTime(double time) {
        this.time = time;
    }

    public int getLightsCount() {
        return lightsCount;
    }

    public double getTime() {
        return time;
    }

    public void setRows(int rows) {
        this.rows = rows;
    }

    public void setColumns(int columns) {
        this.columns = columns;
    }

    public void setLevel(int level) {
        this.level = level;
    }
    public int getLevel() {
        return level;
    }

    public String getBoardsize(){
        return columns+" x "+rows;
    }
    public void setGameplay(int gameplay) {
        this.gameplay = gameplay;
    }

    public String getGameplay(){
        if (gameplay == 1) {
            return "EndlessRecordBeater";
        } else if (gameplay == 2) {
            return "ProgressiveMode";
        } else if (gameplay == 3){
            return "ClassicMode";
        } else {
            return "EndlessRecordBeater";
        }
    }

    public void setPlayerInfo(double time, int columns, int rows, int lightsCount, int level) {
        setTime(time);
        setMaximumLightsOn(columns * rows);
        setLightsCount(lightsCount);
        setRows(rows);
        setColumns(columns);
        setLevel(level);
    }

    public String getBoardSize(int row, int column){
        return row+"x"+column;
    }

    public void setStepsCount(int stepsCount) {
        this.stepsCount = stepsCount;
    }
}
