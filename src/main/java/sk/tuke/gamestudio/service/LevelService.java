package sk.tuke.gamestudio.service;


import sk.tuke.gamestudio.entity.Level;

import java.util.List;

public interface LevelService {
    List<Level> loadLevels(int level) throws CommentException;
}
