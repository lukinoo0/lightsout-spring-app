package sk.tuke.gamestudio.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import sk.tuke.gamestudio.game.lightsout.core.Field;
import sk.tuke.gamestudio.game.lightsout.core.Light;
import sk.tuke.gamestudio.game.lightsout.core.Player;
import sk.tuke.gamestudio.service.*;

@SpringBootApplication
@Configuration
@EnableJpaRepositories(basePackages = "sk.tuke.gamestudio")
@EntityScan("sk.tuke.gamestudio.entity")
public class GameStudioServer {
    public static void main(String[] args) {
        SpringApplication.run(GameStudioServer.class, args);
    }

    @Bean
    public ScoreService scoreService() {
        return new ScoreServiceJPA();
    }

    @Bean
    public RatingService ratingService() { return new RatingServiceJPA(); }

    @Bean
    public CommentService commentService() { return new CommentServiceJPA(); }

    @Bean
    public UserHandleService userHandleService() { return new UserHandleServiceJPA(); }
    @Bean
    public Light light() {
        return new Light();
    }

    @Bean
    public Field field() {
        return new Field();
    }

    @Bean
    public Player player() {
        return new Player();
    }
}