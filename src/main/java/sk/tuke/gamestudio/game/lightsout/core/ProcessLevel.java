package sk.tuke.gamestudio.game.lightsout.core;

import sk.tuke.gamestudio.entity.Level;
import sk.tuke.gamestudio.service.CommentException;
import sk.tuke.gamestudio.service.LevelService;
import sk.tuke.gamestudio.service.LevelServiceJDBC;

import java.util.List;

public class ProcessLevel {
    LevelService levelService = new LevelServiceJDBC();
    private int levelNumber;
    private int processedRows;
    private int ProcessedColumns;
    private boolean[][] processedField;
    public void getLevelData(int level) throws CommentException {
        List<Level> levels = levelService.loadLevels(level);
        for (Level l : levels) {
            processedRows = Integer.parseInt(l.getFieldSize().split("x")[0]);
            ProcessedColumns = Integer.parseInt(l.getFieldSize().split("x")[1]);
            levelNumber = l.getLevel();
            processedField = l.getField();
        }
    }

    public void printLevels(){
        try {
            List<Level> levels = levelService.loadLevels(3);
            for (Level level : levels) {
                System.out.println("Level " + level.getLevel() + " with field size " + level.getFieldSize() + ":");
                boolean[][] field = level.getField();
                for (int i = 0; i < field.length; i++) {
                    for (int j = 0; j < field[i].length; j++) {
                        System.out.print(field[i][j] ? "1" : "0");
                    }
                    System.out.println();
                }
                System.out.println();
            }
        } catch (CommentException e) {
            System.err.println("Error loading levels: " + e.getMessage());
        }
    }

    public int getProcessedRows() {
        return processedRows;
    }
    public int getGetProcessedColumns() {
        return ProcessedColumns;
    }

    public boolean[][] getProcessedField() {
        return processedField;
    }
}
