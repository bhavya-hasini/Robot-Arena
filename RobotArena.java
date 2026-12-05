import java.util.Random;
import java.util.Scanner;

public class RobotArena {
    // Arena size
    static final int ROWS = 7;
    static final int COLS = 7;
    static final int NUM_WALLS = 5;
    static final int NUM_ENEMIES = 2;
    
    static final int ADD_ENEMIES_EVERY_ROUNDS = 5;
    static final int ENEMIES_TO_ADD = 1;
    
    static final int ADD_WALLS_EVERY_ROUNDS = 10;
    static final int WALLS_TO_ADD = 2;
    
    static final int LIST_TOP_PLAYERS = 3;

    // Random number generator for enemy movement and wall placement
    static final Random random = new Random();
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Welcome to Robot Arena! How many players are playing?");
        //1. read number of players
        int numOfPlayers = 0;
        boolean isRunning = true;
        while(isRunning){
            if(scanner.hasNextInt()){
                numOfPlayers = scanner.nextInt();
                if(numOfPlayers <= 0) {
                    System.out.println("Number of players should be greater than 0, retry");
                } else {
                    System.out.println("The amout of players participating are " + numOfPlayers);
                    isRunning = false;
                }
            } else {
                System.out.println("Invalid Input! Only input numbers");
                scanner.nextLine();
            }
        }
        scanner.nextLine();

        //2. create an array of ScoreEntry objects (size = number of players)
        ScoreEntry[] scoreboard = new ScoreEntry[numOfPlayers];
        //3. play rounds for each player using the playRound() method
        for (int i = 0; i < scoreboard.length; i++) {
            System.out.println();
            System.out.println("Player " + (i + 1) + " of " + numOfPlayers);
            //3.1 store the scores in the ScoreEntry objects
            scoreboard[i] = playRound(ROWS, COLS, NUM_WALLS, scanner);
        }  

        //4. print the scores (sorted by score in descending order)
        sortScoresDescending(scoreboard);

        System.out.println("Final Scoreboard:");
        printScoreboard(scoreboard, LIST_TOP_PLAYERS);        

        scanner.close();
    }

    static ScoreEntry playRound(int numRows, int numCols, int numWalls, Scanner sc) {
        //create arena
        char[][] arena = new char[numRows][numCols];
        initArena(arena);

        // --- Create robot ---
        System.out.println("Enter robot name: ");
        String name = sc.nextLine();

        Robot robot = new Robot(name, ROWS/2, COLS/2);

        // --- Create enemies ---
        Enemy[] enemies = createEnemies(NUM_ENEMIES);

        // --- place walls ---
        for(int x=0; x < numWalls; x++) {
            placeWall(arena, robot, enemies);
        }

        int roundsSurvived = 0;
        boolean running = true;

        // --- Game loop ---
        while (running && robot.isAlive()) {
            printArena(arena, robot, enemies);
            System.out.println("Rounds survived: " + roundsSurvived);
            System.out.print("Move (w/a/s/d/q): ");

            String input = sc.nextLine().toLowerCase();

            if (input.length() == 0) {
                System.out.println("Invalid input!");
                continue;
            }

            char command = input.charAt(0);     

            switch (command) {
                case 'q':
                    running = false;
                    break;

                case 'w':
                case 'a':
                case 's':
                case 'd':
                    //movement: use the moveRobot(robot, command, arena) helper function - check for its return value
                    //decide here whether to let the user retry or waste their turn if they moved to a non-free position
                    boolean robotMoved = moveRobot(robot, enemies, command, arena);
                    moveEnemies(enemies, arena);

                    if (checkCollision(robot, enemies)) {
                        robot.setAlive(false);
                    } else {
                        if(robotMoved) {
                            roundsSurvived++;
                            if(roundsSurvived % ADD_ENEMIES_EVERY_ROUNDS == 0) {
                                enemies = addEnemies(enemies, ENEMIES_TO_ADD);
                                System.out.println(ENEMIES_TO_ADD + " more enemy entered into the arena!");
                            }
                            if(roundsSurvived % ADD_WALLS_EVERY_ROUNDS == 0) {
                                for(int x=0; x < WALLS_TO_ADD; x++) {
                                    placeWall(arena, robot, enemies);
                                }                                
                                System.out.println(WALLS_TO_ADD + " more wall(s) added into the arena!");
                            }

                        }
                    }
                    break;

                default:
                    System.out.println("Invalid input! Use w, a, s, d, or q.");
                    break;
            } 
        }

        System.out.println("Game Over");
        System.out.println(name + " survived " + roundsSurvived + " rounds.");
        System.out.println();

        return new ScoreEntry(name, roundsSurvived);
    }

    private static Enemy[] createEnemies(int noOfEnemies) {
        Enemy[] enemies = new Enemy[noOfEnemies];
        for(int i=0; i < enemies.length; i++) {
            enemies[i] = new Enemy(i+1, i+2); // (1,2), (2,3)
        }

        return enemies;
    }

    private static Enemy[] addEnemies(Enemy[] oldEnemies, int numberToAdd) {
        Enemy[] newEnemies = new Enemy[oldEnemies.length + numberToAdd];

        for(int i = 0; i < oldEnemies.length; i++) {
            newEnemies[i] = oldEnemies[i];
        }

        for(int j = oldEnemies.length; j < newEnemies.length; j++) {
            newEnemies[j] = new Enemy(j+1, j+2); //(3,4), (4,5)
        }

        return newEnemies;
    }

    static void initArena(char[][] arena) {
        // Fill arena with '.'
        for(int i = 0; i < arena.length; i++){
            for(int j = 0; j < arena[i].length; j++){
                arena[i][j] = '.';
            }
        }
    }

    // Places one wall in a random free position in the arena
    private static void placeWall(char[][] arena, Robot robot, Enemy[] enemies) {
        boolean validPosition = false;

        while (!validPosition) {
            int row = random.nextInt(arena.length);
            int col = random.nextInt(arena[row].length);

            boolean isRobotPosition = robot.getX() == col && robot.getY() == row;
            boolean isEnemyPosition = isEnemyAt(enemies, col, row);

            if (arena[row][col] == '.' && !isRobotPosition && !isEnemyPosition) {
                arena[row][col] = '#';
                validPosition = true;
            }
        }
    }  

    static boolean isEnemyAt(Enemy[] enemies, int x, int y) {
        for (int i = 0; i < enemies.length; i++) {
            if (enemies[i] != null && enemies[i].getX() == x && enemies[i].getY() == y) {
                return true;
            }
        }

        return false;
    }    

    // Print arena to Show robot and enemies
    static void printArena(char[][] arena, Robot robot, Enemy[] enemies) {
        for(int row = 0; row < arena.length; row++){
            for(int column = 0; column < arena[row].length; column++){
                char toPrint = arena[row][column];
                for(int e = 0; e < enemies.length; e++) {
                    if(enemies[e] != null && enemies[e].getX() == column && enemies[e].getY() == row) {
                        toPrint = 'E';
                        break;
                    }
                }
                if(robot.getX() == column && robot.getY() == row) {
                    toPrint = 'R';                
                } 
                System.out.print(toPrint + " ");
            }
            System.out.println();
        }
    }    

    //returns a random command for enemy movement
    private static char nextEnemyCommand() {
        char[] commands = {'w', 'a', 's', 'd'};
        int index = random.nextInt(4);
        return commands[index];
    }

    //move robot according to command, return true if successful, false if the command collides with a wall or enemy
    static boolean moveRobot(Robot robot, Enemy[] enemies, char command, char[][] arena) {
        // TODO:
        // Calculate new position
        // Prevent wall collision and (later on) implement wrap-around movement
        int newRow = robot.getY(); 
        int newCol = robot.getX();

        switch(command) {
            case 'd' ->  {
                    newCol++;
                    if(newCol > arena[newRow].length -1){
                        newCol = 0;
                    } 
                }
            case 'a' -> {
                    newCol--;
                    if(newCol < 0){
                        newCol = arena[newRow].length -1 ;
                    }
                }
            case 'w' ->  {
                    newRow--;
                    if(newRow < 0 ){
                        newRow = arena[newCol].length -1 ;
                    }
                }
            case 's' -> {
                    newRow++;
                    if(newRow  > arena[newCol].length -1){
                        newRow = 0;                  
                    }
                }
        }

        // Prevent leaving arena
        if (newRow < 0 || newRow >= arena.length || newCol < 0 || newCol >= arena[0].length) {
            return false;
        }

        // Prevent moving into wall
        if (arena[newRow][newCol] == '#') {
            return false;
        }

        // Prevent moving directly into an enemy
        if (isEnemyAt(enemies, newCol, newRow)) {
            robot.setAlive(false);
            return false;
        }

        robot.setX(newCol);
        robot.setY(newRow);

        return true;
    }

    static void moveEnemies(Enemy[] enemies, char[][] arena) {
        // Move enemies randomly - use the nextEnemyCommand() helper function
        // if the random command collides with a wall, you decide how to handle it:
        // stupid robots will just have wasted their movement, smart robots will be allowed to try again

        for(int i = 0; i < enemies.length; i++){
            if(enemies[i] == null){
                continue;
            }

            char enemyCommand = nextEnemyCommand();
            int newCol = enemies[i].getX();
            int newRow = enemies[i].getY();

            switch(enemyCommand){
                case 'd' -> newCol++;
                case 'a' -> newCol--;
                case 'w' -> newRow--;
                case 's' -> newRow++;
            }

            if(newRow >= 0 && newRow < arena.length && newCol >= 0 && newCol < arena[0].length && arena[newRow][newCol] != '#'){
                enemies[i].setX(newCol);
                enemies[i].setY(newRow);
            }
        }

    }

    static boolean checkCollision(Robot robot, Enemy[] enemies) {
        // Return true if robot and enemy share same position
        for(int i = 0; i < enemies.length; i++){
            if(enemies[i] != null){
                if(enemies[i].getX() == robot.getX() && enemies[i].getY() == robot.getY()){
                    System.out.println("The enemy has collided with the robot and share the same position");
                    return true;
                }
            }
        }
        return false;
    }

    static void sortScoresDescending(ScoreEntry[] scoreboard){
        boolean shouldRepeat = true;
        while(shouldRepeat) {
            shouldRepeat = false;
            for (int i = 0; i < scoreboard.length - 1; i++) {
                if(scoreboard[i] != null && scoreboard[i + 1]!= null) {
                    if(scoreboard[i].getScore() < scoreboard[i + 1].getScore()) {
                        ScoreEntry temp = scoreboard[i];
                        scoreboard[i] = scoreboard[i+1];
                        scoreboard[i+1] = temp;
                        shouldRepeat = true;
                    }
                }
            }
        }
    }    

    static void printScoreboard(ScoreEntry[] scores, int noOfPlayers) {
        if(scores.length < noOfPlayers) {
            noOfPlayers = scores.length;
        }   
        for (int i = 0; i < noOfPlayers; i++) {
            System.out.println(
                (i + 1) + ". " +
                scores[i].getName() +
                " - " +
                scores[i].getScore() +
                " rounds"
            );
        }
    }
}