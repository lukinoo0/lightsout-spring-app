package sk.tuke.gamestudio.game.lightsout.core;

public class Timer {

    private long start;
    private long end;
    public void startTimer(){
        start = System.currentTimeMillis();
    }

    public void stopTimer(){
        end = System.currentTimeMillis();
    }
    public double time(){
        long duration = end - start;
        return duration / 1000.0;
    }
}
