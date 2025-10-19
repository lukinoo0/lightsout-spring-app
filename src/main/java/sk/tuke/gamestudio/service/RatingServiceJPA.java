package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.entity.Rating;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.swing.text.html.parser.Entity;
import javax.transaction.Transactional;

@Transactional
public class RatingServiceJPA implements RatingService{

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void setRating(Rating rating) throws RatingException {
        var existingRating = entityManager.createQuery("select r from Rating r where r.game = :game and r.player = :player", Rating.class)
                .setParameter("game", rating.getGame())
                .setParameter("player", rating.getPlayer())
                .getResultList()
                .stream()
                .findFirst();

        if (existingRating.isPresent()) {
            var foundRating = existingRating.get();
            foundRating.setRating(rating.getRating());
            foundRating.setRatedon(rating.getRatedon());
            entityManager.merge(foundRating);
        } else {
            entityManager.persist(rating);
        }
    }

    public int getAverageRating(String game) throws RatingException {
        TypedQuery<Double> query = entityManager.createQuery(
                        "SELECT AVG(r.rating) FROM Rating r WHERE r.game = :game", Double.class)
                .setParameter("game", game);
        Double average = query.getSingleResult();
        return average != null ? average.intValue() : 0;
    }

    @Override
    public int getRating(String game, String player) throws RatingException {
        TypedQuery<Integer> query = entityManager.createQuery(
                "SELECT r.rating FROM Rating r WHERE r.game = :game AND r.player = :player", Integer.class);
                        query.setParameter("game", game);
                        query.setParameter("player", player);
        try {
            int rating = query.getSingleResult();
            return rating;
        } catch (RatingException ex) {
            throw new RatingException("No rating found for game " + game + " and player" + player);
        }
    }

    @Override
    public void reset() throws RatingException {
        entityManager.createNativeQuery("DELETE FROM rating").executeUpdate();
    }
}
