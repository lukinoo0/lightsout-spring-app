package sk.tuke.gamestudio.game.lightsout.core;

public class Field {

    private int columns;
    private int rows;
    private boolean[][] lights;

    public void setLights(boolean[][] lights) {
        this.lights = lights;
    }

    private GameState state = GameState.GAMEPLAYSETUP;
    public int getColumns() {
        return columns;
    }

    public void setColumns(int columns) {
        this.columns = columns;
    }

    public void setRows(int rows) {
        this.rows = rows;
    }

    public int getRows() {
        return rows;
    }

    public boolean[][] getLights() {
        return lights;
    }

    public void generate(int rows, int columns) {
        lights = new boolean[columns][rows];
            int trueCount;
            int falseCount;
            do {
                trueCount = 0;
                falseCount = 0;
                for (int i = 0; i < columns; i++) {
                    for (int j = 0; j < rows; j++) {
                        lights[i][j] = Math.random() < 0.5;
                        if (lights[i][j]) {
                            trueCount++;
                        } else {
                            falseCount++;
                        }
                    }
                }
            } while (trueCount == 0 || falseCount == 0);
            NumberOfLightsOn(lights, rows, columns);
    }

    public void generate(int level, int rows, int columns) {
        lights = new boolean[columns][rows];
        int numLights = rows * columns;
        int trueCount;
        int falseCount;
        double p = getOnProbability(level, numLights);
        do {
            trueCount = 0;
            falseCount = 0;
            for (int i = 0; i < columns; i++) {
                for (int j = 0; j < rows; j++) {
                    lights[i][j] = Math.random() < p;
                    if (lights[i][j]) {
                        trueCount++;
                    } else {
                        falseCount++;
                    }
                }
            }
        } while (trueCount == 0 || falseCount == 0);
        NumberOfLightsOn(lights, rows, columns);
    }


    private double getOnProbability(int level, int numLights) {
        double x = level / (double) numLights;
        return 1 / (1 + Math.exp(-10 * (x - 0.5)));
    }


    public void isSolved(boolean[][] lights,int columns, int rows){
        int lightsCount=columns*rows;
        int count=0;
        if(state==GameState.IN_PROGRESS){
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    if(!lights[i][j]){
                        count++;
                    }
                }
            }
        }
        if(count==lightsCount){
            state=GameState.WON;
        }else state=GameState.IN_PROGRESS;

    }
    public GameState getState() {
        return state;
    }

    public void setState(GameState state) {
        this.state = state;
    }
    private int LightsCount;
    private void NumberOfLightsOn(boolean[][] lights, int rows, int columns){
        for (int i = 0; i < columns; i++) {
            for (int j = 0; j < rows; j++) {
                if(lights[i][j]){
                    LightsCount++;
                }
            }
        }
    }
    public int getLightsCount() {
        return LightsCount;
    }

    public void isLost(int steps,int columns, int rows){
        if(maxSteps(columns,rows)==steps){
            state=GameState.LOST;
        }else if(steps<maxSteps(columns,rows)) state=GameState.IN_PROGRESS;
    }

    private int maxSteps(int columns, int rows){
        return (int) (Math.pow(2, rows + columns - 1) - 1);
    }

    public void setRowsColumns(int rows, int columns){
        this.rows = rows;
        this.columns = columns;
    }
}
