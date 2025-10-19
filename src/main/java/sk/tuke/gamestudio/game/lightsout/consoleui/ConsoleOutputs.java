package sk.tuke.gamestudio.game.lightsout.consoleui;


public class ConsoleOutputs {
    private final String red = "\u001B[31m";
    private final String reset = "\033[97m";
    private final String yellow = "\033[93m";
    private final String asciiImage =
            "█     ▄█    ▄▀    ▄  █     ▄▄▄▄▀ ▄▄▄▄▄        ████▄   ▄       ▄▄▄▄▀ \n" +
                    "█     ██  ▄▀     █   █  ▀▀▀ █   █     ▀▄      █   █    █   ▀▀▀ █    \n" +
                    "█     ██  █ ▀▀▄  ██▀▀█      █ ▄  ▀▀▀▀▄        █   █  █   █     █    \n" +
                    "███▄  ▐█  █   █  █   █     █   ▀▄▄▄▄▀         ▀████  █   █    █     \n" +
                    "    ▀  ▐   ███     █     ▀                          █▄ ▄█    ▀      \n" +
                    "                   ▀                                 ▀▀▀            \n";

    private final char[] imageCharArray = asciiImage.toCharArray();

    public void printGameName() {
        int i;
        for (i = 0; i < imageCharArray.length; i++) {
            char c = imageCharArray[i];
            if (i < imageCharArray.length / 2) {
                System.out.print("\033[97m" + c); // white
            } else {
                System.out.print("\033[93m" + c); // yellow
            }
        }
        System.out.println("\033[97m"); // reset color
        System.out.println("\n");
    }

    public void clear() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    public void printOptions(){
        System.out.println(yellow + "Please choose the gameplay mode:");
        System.out.println(red + "1. Endless record beater");
        System.out.println(reset + "     -Randomly generated levels with random difficulty.");
        System.out.println(red + "2. Progressive mode");
        System.out.println(reset + "     -Randomly generated levels starting with 2x2 field size. " +
                "\n     -The game becomes progressively harder with each level, " +
                "\n     -The gameboard is becoming larger each 2 passed levels");
        System.out.println(red + "3. Classic mode");
        System.out.println(reset + "     -Classic mode where u can choose the level on which " +
                "\n       u will start." +
                "\n     -Levels are pre-generated and the difficulty depends on " +
                "\n       the level that u chose.");
        System.out.println(yellow + "----------------------------------------------------------------");
        System.out.println(red + "4. Show the top 10 players.");
        System.out.println(red + "5. Rate the game.");
        System.out.println(red + "6. Show the gameplay modes ratings.");
        System.out.println(red + "7. Show rating by the player.");
        System.out.println(red + "8. Show the comment section.");
        System.out.println(red + "9. Add the new comment.");
        System.out.println(red + "10. Close the game.");
    }

    public void printGameplayOptions(String Option){
        printGameHeader();
        if(Option.equals("rating")) System.out.println(yellow + "Please choose the gameplay mode of which u would like see \n   the average rating:\n" + red);
        if(Option.equals("player_rating")) System.out.println(yellow + "Please choose the mode in which you want to see the \n   rating from the player:\n" + red);
        if(Option.equals("commentary_section")) System.out.println(yellow + "Please choose the gameplay mode of which u would like see \n   the comments by players:\n" + red);
        if(Option.equals("score_table")) System.out.println(yellow + "Please choose the mode in which you want to see the score table:\n" + red);
        if(Option.equals("add_rating")) System.out.println(yellow+"Please choose the gameplay mode which u would like add rating to:\n"+ red);
        if(Option.equals("comment_add")) System.out.println(yellow+"Please choose the gameplay mode to which u would like to add comment:\n"+ red);
        System.out.println("1. Endless record beater");
        System.out.println("2. Progressive mode");
        System.out.println("3. Classic mode");
    }

    public void welcomeMessage(){
        printGameName();
        System.out.println(yellow + "Welcome to the game LightsOut!" + reset);
        System.out.println(reset+"     -The game Lights Out is played on a grid of lights where\n" +
                                 "       players take turns clicking on lights, which toggles the\n" +
                                 "       light and its adjacent lights on or off.\n" +
                                 "     -The objective is to switch all the lights off."+red);
        System.out.println(yellow + "----------------------------------------------------------------");
        System.out.println(red+"Please enter ur name: "+reset);
    }

    public void printGameHeader(){
        clear();
        printGameName();
    }

    public void printRating(int gameplayMode,int averageRating){
        if(gameplayMode!=3){
            System.out.println((gameplayMode == 1) ?
                    (yellow + "Average rating of the Endless record beater is " + red +
                            averageRating + yellow + " stars out of 5." + reset) :
                    (yellow + "Average rating of the Progressive mode is " + red +
                            averageRating + yellow + " stars out of 5." + reset));
        }else if (gameplayMode==3) System.out.println(yellow+"Average rating of the Endless record beaeter is "+red+
                averageRating + yellow + " stars out of 5." +reset);
    }

    public void loading(int gameplay) {
        if(gameplay==1||gameplay==2){
            String message = (gameplay == 1) ? "Loading the next board: |" : "Loading the next level: |";
            System.out.print(red + "\n\n" + message);
        } else if(gameplay==4){
            printGameHeader();
            System.out.print(yellow+"The game is loading: ");
        }
        for (int i = 0; i < 35; i++) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.print(reset + "-");
        }
        System.out.print(red + "|");
    }

    public void printTable(int gameplay, String name, int steps, double time, int score, int level){
        if (gameplay == 1) {
            System.out.println(yellow + "Congratulation " + red + name + yellow + " , you won the game, now u can check ur stats:\n" + reset);
            System.out.print("U won with " + red + steps + reset + " step" + (steps == 1 ? ", " : "s, "));
            System.out.print("u needed " + red + time + reset + " seconds to finish the level " +
                    "\nand ur final score was " + red + score+".");
            loading(1);
        }
        if (gameplay == 2) {
            System.out.println(yellow + "Congratulation " + red + name + yellow + " , you finished level number " + level + "" + reset);
            System.out.print(red + steps + reset + " step" + (steps == 1 ? ", " : "s, "));
            System.out.print("u needed " + red + time + reset + " seconds to finish the level" +
                    "\nand ur final score was " + red + score+".");
            loading(2);
        }
    }

    public void printFeedbackMessage(){
        printGameHeader();
        System.out.println(yellow+"Thank u for ur feedback, I hope u like the game so far.\n");
    }

    public void closeGame(){
        printGameHeader();
        System.out.println(red + "The game is closing.");
        System.exit(0);
    }

    public void adminInterface(){
        printGameHeader();
        System.out.println(yellow+"Admin interface"+yellow+" choose what u want to do or type 'e'/'exit' to exit:"+red);
        System.out.println(reset+"--------------------------------------------------------------------"+red);
        System.out.println("1. Reset comments database.");
        System.out.println("2. Reset score database.");
        System.out.println("3. Reset rating database.");
    }
    public void printAdminOutput(int choice){
        if(choice == 1){
            printGameHeader();
            System.out.println("Database of comments has been successfully reseted.");
        }else if (choice == 2){
            printGameHeader();
            System.out.println("Database of scores has been successfully reseted.");
        }else if (choice == 3){
            printGameHeader();
            System.out.println("Database of ratings has been successfully reseted.");
        }
    }

    public void printGameplayName(int gameplay){
        if (gameplay==1) System.out.println(reset+"Mode - "+yellow+"Endless record beater.\n");
        if (gameplay==2) System.out.println(reset+"Mode - "+yellow+"Progressive mode.\n");
        if (gameplay==3) System.out.println(reset+"Mode - "+yellow+"Classic mode.\n");
    }

}


