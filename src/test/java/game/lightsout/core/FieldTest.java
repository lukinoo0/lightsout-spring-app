package game.lightsout.core;
import sk.tuke.gamestudio.game.lightsout.core.Field;
import sk.tuke.gamestudio.game.lightsout.core.GameState;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FieldTest {
    Field field = new Field();

    @Test
    public void generate() {
        field.generate(5,5);
        assertEquals(5, field.getLights().length);
    }

    @Test
    public void  generateNonPreWinnedField() {
        field.generate(4,4);
        field.isSolved(field.getLights(), 4, 4);
        assertEquals(GameState.IN_PROGRESS,field.getState());
    }

    @Test
    public void generateWithLevel() {
        field.generate(1,2,2);
        assertEquals(2, field.getLights().length);
    }

    @Test
    public void generateLevelNonPreWinnedField() {
        field.generate(1 ,2,2);
        field.isSolved(field.getLights(), 2, 2);
        assertEquals(GameState.IN_PROGRESS,field.getState());
    }
}
