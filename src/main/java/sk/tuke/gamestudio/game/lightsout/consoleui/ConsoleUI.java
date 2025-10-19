package sk.tuke.gamestudio.game.lightsout.consoleui;
import org.springframework.beans.factory.annotation.Autowired;
import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.entity.Rating;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.game.lightsout.core.*;
 import sk.tuke.gamestudio.service.*;

import java.util.Date;
import java.util.Scanner;
public class ConsoleUI {
    Field field = new Field();
    Player player = new Player();
    Light light = new Light();
    Timer timer = new Timer();

    ProcessLevel processLevel = new ProcessLevel();
    ConsoleOutputs consoleOutputs = new ConsoleOutputs();

    @Autowired
    private ScoreService scoreService;
    @Autowired
    private RatingService ratingService;
    @Autowired
    private CommentService commentService;

    private int gameplay;
    private final Scanner scanner = new Scanner(System.in);
    private final String red = "\u001B[31m";
    private final String reset = "\033[97m";
    private final String yellow = "\033[93m";
    private int levelInt = 1;
    private int size=2;

    private boolean loaded=false;
    public void play() {
        GameSetup();
        if (gameplay == 1) {
            endlessGameplay();
        }else if (gameplay == 2) {
            progressiveGameplay();
        }else if (gameplay==3) {
            classicGameplay();
        }
    }

    public void GameSetup() {
        if (field.getState() != GameState.REPLAYING_GAME) {
            consoleOutputs.welcomeMessage();
            player.setName(handleInputName());
            consoleOutputs.clear();
            consoleOutputs.printGameName();
            field.setState(GameState.IN_PROGRESS);
        }
        if(loaded==false) consoleOutputs.loading(4);
        loaded=true;
        field.setState(GameState.IN_PROGRESS);
        consoleOutputs.printGameHeader();
        consoleOutputs.printOptions();
        gameplay = handleInput(0,10)+1;
        player.setGameplay(gameplay);
        consoleOutputs.printGameHeader();
        handleOptions(gameplay);
    }

    private void handleOptions(int gameplay){
        if (gameplay == 1) {
            field.setState(GameState.SETUP);
            endlessModeSetup();
        }else if (gameplay == 2) {
            field.setState(GameState.IN_PROGRESS);
            field.generate(levelInt, 2, 2);
            renderField(field.getLights(), 2, 2);
        }else if (gameplay == 3){
            field.setState(GameState.IN_PROGRESS);
            processLevel.getLevelData(levelInt);
            renderField(processLevel.getProcessedField(), processLevel.getProcessedRows(), processLevel.getGetProcessedColumns());
        }else if (gameplay == 4) {
            printScores();
        }else if (gameplay == 5) {
            addRating();
        }else if (gameplay == 6) {
            int mode = handleGamemodeSelection("rating");
            player.setGameplay(mode);
            consoleOutputs.printRating(mode,ratingService.getAverageRating(player.getGameplay()));
            handleReplaying();
        }else if (gameplay == 7) {
            playerRating();
        }else if (gameplay == 8) {
            printComments();
        }else if (gameplay == 9){
            addComment();
        }else if (gameplay == 10){
            consoleOutputs.closeGame();
        }
    }


    private void endlessGameplay(){
        boolean repeat = true;
        player.resetStats();
        consoleOutputs.clear();
        field.setState(GameState.IN_PROGRESS);
        field.generate(field.getRows(), field.getColumns());
        renderField(field.getLights(), field.getRows(), field.getColumns());
        while (repeat) {
            timer.startTimer();
            while (field.getState() == GameState.IN_PROGRESS) {
                field.isSolved(field.getLights(), field.getColumns(), field.getRows());
                if (field.getState() == GameState.WON) {
                    gameWon();
                    break;
                }
                field.isLost(player.getStepsCount(), field.getColumns(), field.getRows());
                if (field.getState() == GameState.LOST) {
                    gameLost();
                    break;
                }
                handleGameplayCore();
            }
            if (repeat) {
                resetGameplay("Endless");
            }
        }
    }

    private void endlessModeSetup(){
        System.out.println(red + player.getName() + yellow + " ,please choose size of the field."+reset);
        System.out.println("  -for example '2' stands for 2x2 game etc..");
        int size=(handleInput(1,9));
        field.setColumns(size); field.setRows(size);
        consoleOutputs.clear();
        field.setState(GameState.IN_PROGRESS);
        field.generate(field.getColumns(), field.getRows());
        renderField(field.getLights(), field.getRows(), field.getColumns());
    }

    private void progressiveGameplay() {
        int level = 0;
        boolean repeat = true;
        player.resetStats();
        consoleOutputs.clear();
        field.setState(GameState.IN_PROGRESS);
        field.generate(size, size);
        renderField(field.getLights(), size, size);
        while (repeat) {
            field.setRowsColumns(size,size);
            timer.startTimer();
            while (field.getState() == GameState.IN_PROGRESS) {
                field.isSolved(field.getLights(), size, size);
                if (field.getState() == GameState.WON) {
                    gameWon();
                    level++;
                    if (level % 2 == 0) {
                        size++;
                    }
                    break;
                }
                field.isLost(player.getStepsCount(), size, size);
                if (field.getState() == GameState.LOST) {
                    gameLost();
                    break;
                }
                handleGameplayCore();
            }
            if (repeat) {
                resetGameplay("Progressive");
                field.generate(size, size);
                renderField(field.getLights(), size, size);
            }
        }
    }
    private void classicGameplay(){
        levelInt=1;
        boolean repeat = true;
        while (repeat) {
            if(levelInt>5){
                gameWon();
                break;
            }
            field.setLights(processLevel.getProcessedField());
            field.setRowsColumns(processLevel.getProcessedRows(), processLevel.getGetProcessedColumns());
            timer.startTimer();
            while (field.getState() == GameState.IN_PROGRESS) {
                field.isSolved(field.getLights(), field.getColumns(), field.getRows());
                if (field.getState() == GameState.WON) {
                    gameWon();
                    levelInt++;
                    processNewLevel();
                    break;
                }
                field.isLost(player.getStepsCount(), field.getColumns(), field.getRows());
                if (field.getState() == GameState.LOST) {
                    repeat = false;
                    break;
                }
                handleGameplayCore();
            }
            if (repeat) {
                resetGameplay("Classic");
            }
        }
    }
    private void processNewLevel(){
        processLevel.getLevelData(levelInt);
    }

    private void handleGameplayCore(){
        int row; int column;
        System.out.println(yellow+"Enter number of row "+reset+"(Type 'e' or 'exit' to end):");
        row = handleInput(1, field.getRows());
        System.out.println(yellow+"Enter number of column "+reset+"(Type 'e' or 'exit' to end):");
        column = handleInput(1, field.getColumns());
        light.changeState(field.getLights(), row, column, field.getRows() - 1, field.getColumns() - 1);
        consoleOutputs.clear();
        player.increaseStepsCount();
        if(gameplay!=3) renderField(field.getLights(), field.getRows(), field.getColumns());
        if(gameplay==3) renderField(field.getLights(), field.getRows(), field.getColumns());
    }

    private void resetGameplay(String gameMode){
        player.resetStats();
        consoleOutputs.clear();
        field.setState(GameState.IN_PROGRESS);
        if(gameMode.equals("Endless")){
            field.generate(field.getRows(), field.getColumns());
            renderField(field.getLights(), field.getRows(), field.getColumns());
        }else if(gameMode.equals("Progressive")){
            field.generate(levelInt, size, size);
            renderField(field.getLights(), size, size);
        }else if(gameMode.equals("Classic")){
            processLevel.getLevelData(levelInt);
            renderField(processLevel.getProcessedField(), processLevel.getProcessedRows(), processLevel.getGetProcessedColumns());
        }
    }

    private void gameWon() {
        consoleOutputs.printGameHeader();
        timer.stopTimer();
        player.setPlayerInfo(timer.time(), field.getColumns(), field.getRows(), field.getLightsCount(), levelInt+1);
        consoleOutputs.printTable(gameplay, player.getName(), player.getStepsCount(), player.getTime(), player.getScore(), player.getLevel());
        saveScore();
        player.resetStats();
    }

    private void gameLost() {
        field.setState(GameState.LOST);
        consoleOutputs.printGameHeader();
        System.out.println(yellow + "You Lost " + red + player.getName() + yellow + " unfortunately, u ran out of steps." + reset);
        handleReplaying();
    }

    private void handleReplaying(){
        gameplay=0;
        scanner.nextLine();
        while (true) {
            consoleOutputs.printGameHeader();
            System.out.println(red + "Do u want to enter the menu? (type yes/y to enter the menu, \n   no/n to exit)");
            String input = scanner.nextLine().toLowerCase();
            if (input.equals("yes") || input.equals("y")) {
                if(player.getName()==null) player.setName("admin");
                field.setState(GameState.REPLAYING_GAME);
                player.resetStats();
                play();
                break;
            } else if (input.equals("no") || input.equals("n")) {
                consoleOutputs.closeGame();
                break;
            }else {
                System.out.println(yellow + "Invalid input. Please try again." + reset);
            }
        }
    }

    public void renderField(boolean[][] renderLightsField, int rowCount, int columnCount) {
        consoleOutputs.printGameHeader();
        System.out.print("   ");
        for (int x = 0; x < columnCount; x++) {
            String columnLabel = red + (x + 1) + " ";
            System.out.print(columnLabel);
        }
        System.out.print("\n");
        for (int i = 0; i < rowCount; i++) {
            System.out.print(red + (i + 1) + " " + reset + "|");
            for (int j = 0; j < columnCount; j++) {
                String symbol = renderLightsField[i][j] ? yellow + "●" : reset + "●";
                System.out.print(symbol + reset + "|");
            }
            System.out.println();
        }
        System.out.println(red + "  Steps: " + player.getStepsCount()+reset+"");
        consoleOutputs.printGameplayName(gameplay);
    }
    private int handleInput(int minInput, int maxInput) {
        int inputInt;
        while (true) {
            String input = scanner.nextLine();
            if (input.equals("e") || input.equals("exit")) {
                handleReplaying();
            } else if (!input.equals("e") || !input.equals("exit")) {
                try {
                    inputInt = Integer.parseInt(input);
                    if (inputInt >= minInput && inputInt <= maxInput) {
                        if(field.getState() == GameState.IN_PROGRESS) return inputInt-1;
                        else return inputInt;
                    }else System.out.println("Wrong input! Please enter a number between "+minInput+" and " + maxInput + ".");
                } catch (NumberFormatException e) {

                }
            }
        }
    }

    private String handleInputName() {
        String input = scanner.nextLine();
        String inputName = input.replaceAll("[^a-zA-Z0-9 ]", "");
        if (inputName.length() == 0) {
            inputName = "Player";
        }
        if (inputName.equals("admin")) {
            handleAdminInterface();
        }
        return inputName;
    }

    public void handleAdminInterface(){
        int adminCount=0;
        System.out.println(red+"Enter password:");
        if (handleInputName().equals("admin4256")){
            while(adminCount < 3){
                adminCount++;
                consoleOutputs.adminInterface();
                handleAdminChoice(handleInput(0,3));
            }
            handleReplaying();
        }else{
            consoleOutputs.printGameHeader();
            System.out.println(red+"\nunauthorized entry is prohibited, closing the game.");
            System.exit(1);
        }
    }

    public void handleAdminChoice(int choice){
        if(choice == 1){
            commentService.reset();
        }else if (choice == 2){
            scoreService.reset();
        }else if (choice == 3){
            ratingService.reset();
        }consoleOutputs.printAdminOutput(choice);
        System.out.println(red+"\nPress 'Enter to continue'");
        scanner.nextLine();
    }

    private String handleInputComment(){
        String commentInput = scanner.nextLine();
        if (commentInput.length() > 245) {
            commentInput = commentInput.substring(0, 245);
        }
        return commentInput;
    }

    private int handleGamemodeSelection(String Option){
        consoleOutputs.printGameplayOptions(Option);
        int input = handleInput(0,3) + 1;
        consoleOutputs.printGameHeader();
        return input;
    }

    private void saveScore() {
        if (gameplay == 1) {
            scoreService.addScore(
                    new Score(player.getGameplay(), player.getName(), player.getScore(), new Date(), player.getBoardsize()));
        } else if (gameplay == 2) {
            scoreService.addScore(
                    new Score(player.getGameplay(), player.getName(), player.getLevel(), new Date(), player.getBoardsize()));
        } else if (gameplay == 3) {
            scoreService.addScore(
                    new Score(player.getGameplay(), player.getName(), player.getLevel(), new Date(), player.getBoardsize()));
        }
    }

    private void playerRating(){
        int gamemode_rating = handleGamemodeSelection("player_rating");
        player.setGameplay(gamemode_rating);
        System.out.println("Type the name:");
        String name = handleInputName();
        consoleOutputs.printGameHeader();
        try{
            System.out.println(red+name+reset+" rated "+player.getGameplay()+" mode with "+red+ratingService.getRating(player.getGameplay(),
                    name)+reset+" stars out of 5.");
        }catch (Exception e){
            System.out.println(red+"Rating by this player does not exist.");
        }
        handleReplaying();
    }

    private void addRating() {
        consoleOutputs.clear();
        player.setGameplay(handleGamemodeSelection("add_rating"));
        System.out.println("Please enter ur rating 0-5: ");
        int rating = handleInput(0,5);
        ratingService.setRating(
                new Rating(player.getName(), rating + 1, new Date(), player.getGameplay()));
        consoleOutputs.printFeedbackMessage();
        handleReplaying();
    }

    private void addComment() {
        player.setGameplay(handleGamemodeSelection("comment_add"));
        consoleOutputs.printGameHeader();
        System.out.println(yellow+"please write your comments or your impressions of the game, " +
                "\n   as well as errors that occurred during the game:"+reset);
        //scanner.nextLine();
        String comment=handleInputComment();
        commentService.addComment(
                new Comment(player.getName(), comment, player.getGameplay(), new Date()));
        consoleOutputs.printFeedbackMessage();
        handleReplaying();

    }
    private void printScores() {
        int scoreChooser = handleGamemodeSelection("score_table");
        player.setGameplay(scoreChooser);
        var scores = scoreService.getTopScores(player.getGameplay());
        int nameColumnLength = Math.max("Name".length(), scores.stream().mapToInt(s -> s.getPlayer().length()).max().orElse(0));
        int scoreColumnLength = Math.max((scoreChooser == 2 ? "Level" : "Score").length(), String.valueOf(scores.stream().mapToInt(Score::getPoints).max().orElse(0)).length());
        int sizeColumnLength = Math.max("Size of the board".length(), scores.stream().mapToInt(s -> s.getBoardsize().length()).max().orElse(0));
        System.out.format("+%s+%s+%s+\n", "-".repeat(nameColumnLength + 2), "-".repeat(scoreColumnLength + 2), "-".repeat(sizeColumnLength + 2));
        System.out.format(yellow + "| %-" + nameColumnLength + "s | %-" + scoreColumnLength + "s | %-" + sizeColumnLength + "s |\n", "Name", (scoreChooser == 2 ? "Level" : "Score"), "Size of the board");
        System.out.format(reset + "+%s+%s+%s+\n", "-".repeat(nameColumnLength + 2), "-".repeat(scoreColumnLength + 2), "-".repeat(sizeColumnLength + 2));
        for (Score score : scores) {
            System.out.format("| %-" + nameColumnLength + "s | %-" + scoreColumnLength + "d | %-" + sizeColumnLength + "s |\n", score.getPlayer(), score.getPoints(), score.getBoardsize());
        }
        System.out.format("+%s+%s+%s+\n", "-".repeat(nameColumnLength + 2), "-".repeat(scoreColumnLength + 2), "-".repeat(sizeColumnLength + 2));
        handleReplaying();
    }

    private void printComments() {
        player.setGameplay(handleGamemodeSelection("commentary_section"));
        consoleOutputs.printGameHeader();
        var comments = commentService.getComments(player.getGameplay());
        System.out.println(yellow+"Comment section:");
        System.out.println(reset+"--------------------------------------------------------------------------");
        for (int i = 0; i < comments.size(); i++) {
            var comment = comments.get(i);
            System.out.printf("%d."+red+"%s"+reset+ " said:\n\n"+reset, i + 1, comment.getPlayer());
            String commentary = comment.getCommentary();
            while (commentary.length() > 70) {
                String firstLine = commentary.substring(0, 70);
                commentary = commentary.substring(70);
                System.out.println("  " + firstLine);
            }
            System.out.println("  " + commentary);
            System.out.println(reset+"--------------------------------------------------------------------------");
        }
        handleReplaying();
    }
}
