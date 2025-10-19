package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.Level;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LevelServiceJDBC implements LevelService{
    public static final String URL = "jdbc:postgresql://localhost:5432/gamestudio";
    public static final String USER = "postgres";
    public static final String PASSWORD = "admin4256";

    private static final String SELECT_BY_LEVEL = "SELECT * FROM levels WHERE level = ?";


    public List<Level> loadLevels(int level) throws CommentException {
        List<Level> levels = new ArrayList<>();
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement statement = connection.prepareStatement(SELECT_BY_LEVEL);
        ) {
            statement.setInt(1, level);
            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    String fieldSizeString = rs.getString("fieldsize");
                    String[] fieldSizeArray = fieldSizeString.split("x");
                    int rows = Integer.parseInt(fieldSizeArray[0]);
                    int columns = Integer.parseInt(fieldSizeArray[1]);

                    String fieldString = rs.getString("field");
                    boolean[][] field = new boolean[rows][columns];
                    for (int i = 0; i < rows; i++) {
                        for (int j = 0; j < columns; j++) {
                            field[i][j] = (fieldString.charAt(i * columns + j) == '1');
                        }
                    }

                    levels.add(new Level(fieldSizeString, rs.getInt("level"), field));
                }
                return levels;
            }
        } catch (SQLException e) {
            throw new CommentException("Problem selecting comments", e);
        }
    }


    /*public List<Level> loadLevels() throws CommentException {
        List<Level> levels = new ArrayList<>();
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement statement = connection.prepareStatement(SELECT);
        ) {
            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    levels.add(new Level(rs.getString("fieldsize"), rs.getInt("level"), rs.getString("field")));
                }
                return levels;
            }
        } catch (SQLException e) {
            throw new CommentException("Problem selecting comments", e);
        }
    }*/

}
