package sk.tuke.gamestudio.game.lightsout.core;

public class Light {
    //Field field = new Field();
    private int numberOfLightsOn;

    public void changeState(boolean[][] lights, int row, int column,int numberOfRows, int numberOfColumns){
        swap(lights,row,column);
        if(row-1>=0){
            swap(lights,row-1,column);
        }
        if(row+1<=numberOfRows){
            swap(lights,row+1,column);
        }
        if(column-1>=0){
            swap(lights,row,column-1);
        }
        if(column+1<=numberOfColumns){
            swap(lights,row,column+1);
        }
    }

    private void swap(boolean[][] lights, int row, int column){
        if(lights[row][column]==true){
            lights[row][column]=false;
        } else if (lights[row][column]==false) {
            lights[row][column]=true;
        }
    }

    public void setNumberOfLightsOn(int numberOfLightsOn) {
        this.numberOfLightsOn = numberOfLightsOn;
    }

    public int getNumberOfLightsOn() {
        return numberOfLightsOn;
    }
}
