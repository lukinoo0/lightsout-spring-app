package service;

import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.service.CommentService;
import sk.tuke.gamestudio.service.CommentServiceJDBC;
import org.junit.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CommentServiceTest {
    private CommentService commentService = new CommentServiceJDBC();

    @Test
    public void reset() {
        commentService.reset();
        assertEquals(0, commentService.getComments("Endless record beater").size());
    }
    @Test
    public void addComment() {
        commentService.reset();
        var date = new Date();

        commentService.addComment(new Comment("test","Service testing","Endless record beater", date));
        var comments = commentService.getComments("Endless record beater");
        assertEquals("test", comments.get(0).getPlayer());
        assertEquals("Endless record beater", comments.get(0).getGame());
        assertEquals("Service testing", comments.get(0).getCommentary());
        assertEquals(date, comments.get(0).getCommentedon());
    }
    @Test
    public void getComments() {
        commentService.reset();
        var date = new Date();

        commentService.addComment(new Comment("test","Service testing","Endless record beater", date));
        commentService.addComment(new Comment("test1","Service testing1","Endless record beater", date));
        commentService.addComment(new Comment("test2","Service testing2","Endless record beater", date));
        commentService.addComment(new Comment("test3","Service testing3","Endless record beater", date));

        var comments = commentService.getComments("Endless record beater");

        assertEquals(4, comments.size());

        assertEquals("Endless record beater", comments.get(0).getGame());
        assertEquals("test", comments.get(0).getPlayer());
        assertEquals("Service testing", comments.get(0).getCommentary());
        assertEquals(date, comments.get(0).getCommentedon());

        assertEquals("Endless record beater", comments.get(1).getGame());
        assertEquals("test1", comments.get(1).getPlayer());
        assertEquals("Service testing1", comments.get(1).getCommentary());
        assertEquals(date, comments.get(1).getCommentedon());

        assertEquals("Endless record beater", comments.get(2).getGame());
        assertEquals("test2", comments.get(2).getPlayer());
        assertEquals("Service testing2", comments.get(2).getCommentary());
        assertEquals(date, comments.get(2).getCommentedon());
    }

}
