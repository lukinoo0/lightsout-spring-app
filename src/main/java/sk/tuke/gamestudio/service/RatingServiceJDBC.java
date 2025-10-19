package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.Rating;

import java.sql.*;

public class RatingServiceJDBC implements RatingService {
    public static final String URL = "jdbc:postgresql://localhost:5432/gamestudio";
    public static final String USER = "postgres";
    public static final String PASSWORD = "admin4256";
    public static final String SELECT_RATING = "SELECT rating FROM rating WHERE game = ? AND player = ?";
    public static final String SELECT_AVG_RATING = "SELECT rating FROM rating WHERE game = ?";
    public static final String DELETE = "DELETE FROM rating";
    public static final String INSERT = "INSERT INTO rating (player, rating, ratedon, game) VALUES (?, ?, ?, ?) ON CONFLICT (player,game) DO UPDATE SET rating = EXCLUDED.rating, ratedon = EXCLUDED.ratedon";
    @Override
    public void setRating(Rating rating) throws RatingException {
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement statement = connection.prepareStatement(INSERT)
        ){
            statement.setString(1, rating.getPlayer());
            statement.setInt(2, rating.getRating());
            statement.setTimestamp(3, new Timestamp(rating.getRatedon().getTime()));
            statement.setString(4, rating.getGame());
            statement.executeUpdate();
        }catch (SQLException e) {
            throw new RatingException("Problem inserting rating", e);
        }
    }

    @Override
    public int getAverageRating(String game) throws RatingException {
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement statement = connection.prepareStatement(SELECT_AVG_RATING);
        ) {
            statement.setString(1, game);
            try (ResultSet rs = statement.executeQuery()) {
                int[] ratings = new int[0];
                int count = 0;
                while (rs.next()) {
                    int rating = rs.getInt("rating");
                    int[] newRatings = new int[ratings.length + 1];
                    System.arraycopy(ratings, 0, newRatings, 0, ratings.length);
                    newRatings[ratings.length] = rating;
                    ratings = newRatings;
                    count++;
                }
                if (count == 0) {
                    return 0;
                }
                int sum = 0;
                for (int rating : ratings) {
                    sum += rating;
                }
                return Math.round((float) sum / count);
            }
        } catch (SQLException e) {
            throw new RatingException("Problem selecting rating", e);
        }
    }

    @Override
    public int getRating(String game, String player) throws RatingException {
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement statement = connection.prepareStatement(SELECT_RATING);
        ) {
            statement.setString(1, game);
            statement.setString(2, player);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("rating");
                } else {
                    throw new RatingException("No rating found for game " + game + " and player " + player);
                }
            }
        } catch (SQLException e) {
            throw new RatingException("Problem selecting rating", e);
        }
    }

    @Override
    public void reset() throws RatingException {
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement statement = connection.createStatement();
        ) {
            statement.executeUpdate(DELETE);
        } catch (SQLException e) {
            throw new ScoreException("Problem deleting score", e);
        }
    }
}
