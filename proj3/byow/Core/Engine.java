package byow.Core;

import byow.TileEngine.TERenderer;
import byow.TileEngine.TETile;
import byow.TileEngine.Tileset;
import edu.princeton.cs.introcs.StdDraw;

import java.awt.*;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Random;

import static byow.Core.Utils.*;


public class Engine {
    /* Feel free to change the width and height. */
    public static final int WIDTH = 80;
    public static final int HEIGHT = 50;

    public static final File CWD = new File(System.getProperty("user.dir"));
    File SAVE = join(CWD, "save.txt");
    TERenderer ter = new TERenderer();


    /**
     * Method used for exploring a fresh world. This method should handle all inputs,
     * including inputs from the main menu.
     */
    public void interactWithKeyboard() {
        String commands = "";
        boolean hasWorld = false;
        TETile[][] world = null;
        String currentTexture = "";
        ter.initialize(90, 60);
        showMenu();
        while (true) {
            if (StdDraw.hasNextKeyTyped()) {
                String key = Character.toString(Character.toUpperCase(StdDraw.nextKeyTyped()));
                commands += key;
                switch (key) {
                    case "N":
                        promptForSeed();
                        String seed = getSeed();
                        commands += seed;
                        commands += "S";
                        hasWorld = true;
                        world = interactWithInputString(commands, false);
                        break;
                    case "W":
                    case "A":
                    case "S":
                    case "D":
                        world = interactWithInputString(commands, false);
                        break;
                    case "U":
                        commands = undo(commands);
                        world = interactWithInputString(commands, false);
                        break;
                    case "L":
                        if (SAVE.exists()) {
                            hasWorld = true;
                            commands = readContentsAsString(SAVE);
                            world = interactWithInputString("L", false);
                        } else {
                            System.exit(0);
                        }
                        break;
                    case "R":
                        if (SAVE.exists()) {
                            hasWorld = true;
                            commands = readContentsAsString(SAVE);
                            world = interactWithInputString("R", false);
                        } else {
                            System.exit(0);
                        }
                        break;
                    case ":":
                        while (true) {
                            if (StdDraw.hasNextKeyTyped()) {
                                String next = Character.toString(
                                        Character.toUpperCase(StdDraw.nextKeyTyped()));
                                if (next.equals("Q")) {
                                    interactWithInputString(commands + "Q", false);
                                    System.exit(0);
                                }
                                break;
                            }
                        }
                        break;
                    case "Q":
                        if (!hasWorld) {
                            System.exit(0);
                        }
                        break;
                    default:
                        showError();
                }

            }
            if (hasWorld) {
                String hud = getTexture(world);
                StdDraw.enableDoubleBuffering();
                if (!hud.equals(currentTexture)) {
                    StdDraw.setPenColor(Color.BLACK);
                    StdDraw.filledSquare(5, 55, 3);
                    currentTexture = hud;
                }
                StdDraw.setPenColor(Color.WHITE);
                StdDraw.text(5, 55, currentTexture);
                StdDraw.show();
            }
        }


    }

    /**
     * Method used for autograding and testing your code. The input string will be a series
     * of characters (for example, "n123sswwdasdassadwas", "n123sss:q", "lwww". The engine should
     * behave exactly as if the user typed these characters into the engine using
     * interactWithKeyboard.
     *
     * Recall that strings ending in ":q" should cause the game to quite save. For example,
     * if we do interactWithInputString("n123sss:q"), we expect the game to run the first
     * 7 commands (n123sss) and then quit and save. If we then do
     * interactWithInputString("l"), we should be back in the exact same state.
     *
     * In other words, both of these calls:
     *   - interactWithInputString("n123sss:q")
     *   - interactWithInputString("lww")
     *
     * should yield the exact same world state as:
     *   - interactWithInputString("n123sssww")
     *
     * @param input the input string to feed to your program
     * @return the 2D TETile[][] representing the state of the world
     */
    public TETile[][] interactWithInputString(String input, boolean replay) {
        TETile[][] finalWorldFrame = new TETile[WIDTH][HEIGHT];
//        fill the world with nothing
        for (int x = 0; x < WIDTH; x += 1) {
            for (int y = 0; y < HEIGHT; y += 1) {
                finalWorldFrame[x][y] = Tileset.NOTHING;
            }
        }
        boolean hasWorld = false;
        StringBuilder history = new StringBuilder();
        ArrayDeque<String> commands = toArrayDeque(input);
        String seedString = "";
        while (!commands.isEmpty()) {
            String key = commands.removeFirst();
            if (replay && hasWorld) {
                replay(finalWorldFrame);
            }
            switch (key) {
                case "N":
                    String num = commands.removeFirst();
                    while (!num.equals("S")) {
                        seedString += num;
                        num = commands.removeFirst();
                    }
                    long seed = Long.parseLong(seedString);
                    Random seedRand = new Random(seed);
                    generateWorld(seedRand, finalWorldFrame);
                    hasWorld = true;
                    history.append("N").append(seed).append("S");
                    break;
                case "W":
                    if (hasWorld) {
                        finalWorldFrame = move(0, 1, finalWorldFrame);
                    }
                    history.append("W");
                    break;
                case "A":
                    if (hasWorld) {
                        finalWorldFrame = move(-1, 0, finalWorldFrame);
                    }
                    history.append("A");
                    break;
                case "S":
                    if (hasWorld) {
                        finalWorldFrame = move(0, -1, finalWorldFrame);
                    }
                    history.append("S");
                    break;
                case "D":
                    if (hasWorld) {
                        finalWorldFrame = move(1, 0, finalWorldFrame);
                    }
                    history.append("D");
                    break;
                case "L":
                    if (SAVE.exists()) {
                        history = new StringBuilder(readContentsAsString(SAVE));
                        finalWorldFrame = interactWithInputString(readContentsAsString(SAVE), false);
                        hasWorld = true;
                    } else {
                        System.exit(0);
                    }
                    break;
                case "R":
                    if (SAVE.exists()) {
                        history = new StringBuilder(readContentsAsString(SAVE));
                        finalWorldFrame = interactWithInputString(readContentsAsString(SAVE), true);
                        hasWorld = true;
                    } else {
                        System.exit(0);
                    }
                    break;
                case ":":
                    String next = commands.removeFirst();
                    if (next.equals("Q")) {
                        writeContents(SAVE, history.toString());
                        System.exit(0);
                    }
                    break;
                default:
                    break;
            }
        }
        visualize(finalWorldFrame);
        return finalWorldFrame;
    }

    public static void generateWorld(Random seedRand, TETile[][] world) {
        int roomNum = seedRand.nextInt(3) + 10;
        Room prev = generateRoom(seedRand, world);
        prev.paveFloor(world);
        for (int i = 0; i < roomNum - 1; i++) {
            Room current = generateRoom(seedRand, world);
            current.tunnelHallway(world, prev);
            current.paveFloor(world);
            prev = current;
        }
        openDoor(seedRand, world);
    }

    private static class Room {
        //the position of the upper left connor of the floor
        Position topLeft;

        //the height of the floor area
        int height;

        //the width of the floor area
        int width;

        Room(Position topLeft, int height, int width) {
            this.topLeft = topLeft;
            this.height = height;
            this.width = width;
        }

        //return if the given room's topleft conner is to the right of a given position
        public boolean onRight(Position p) {
            return topLeft.getX() > p.getX();
        }

        public boolean onTop(Position p) {
            return topLeft.getY() > p.getY();
        }

        //fill the entire room(including wall area) with WALL
        public void buildWall(TETile[][] world) {
            int upMost = topLeft.getY();
            int leftMost = topLeft.getX();
            for (int x = leftMost - 1; x < leftMost + width + 1; x++) {
                for (int y = upMost + 1; y > upMost - height - 1; y--) {
                    if (world[x][y] == Tileset.NOTHING) {
                        world[x][y] = Tileset.WALL;
                    }
                }
            }
        }

        //return the position within the room floor with a shortest distance to a given point
        public Position getNearst(Position p) {
            int x = topLeft.getX();
            int y = topLeft.getY();
            int i = 0;
            int j = 0;
            double shortest = topLeft.distTo(p);
            Position nearst = topLeft;
            while (i < width) {
                while (j < height) {
                    Position current = new Position(x + i, y - j);
                    if (current.distTo(p) < shortest) {
                        shortest = current.distTo(p);
                        nearst = current;
                    }
                    j++;
                }
                i++;
            }
            return nearst;
        }

        //tunnel the hallway between this and prev rooms
        public void tunnelHallway(TETile[][] world, Room prev) {
            Position nearest = prev.getNearst(topLeft);
            Position intersect = topLeft.getIntersect(nearest);
            Room horizontal;
            Room vertical;
            if (onTop(nearest)) {
                vertical = intersect.tunnelUp(topLeft);
            } else {
                vertical = intersect.tunnelDown(topLeft);
            }
            if (onRight(nearest)) {
                horizontal = intersect.tunnelLeft(nearest);
            } else {
                horizontal = intersect.tunnelRight(nearest);
            }
            horizontal.buildWall(world);
            horizontal.paveFloor(world);
            vertical.buildWall(world);
            vertical.paveFloor(world);
        }

        //pave the room with FLOOR
        public void paveFloor(TETile[][] world) {
            int upMost = topLeft.getY();
            int leftMost = topLeft.getX();
            for (int x = leftMost; x < leftMost + width; x++) {
                for (int y = upMost; y > upMost - height; y--) {
                    world[x][y] = Tileset.FLOOR;
                }
            }
        }
    }

    public static void openDoor(Random seedRand, TETile[][] world) {
        int x = seedRand.nextInt(40) + 20;
        while (!canBeDoor(x, world)) {
            x = seedRand.nextInt(40) + 20;
        }
    }

    public static boolean canBeDoor(int x, TETile[][] world) {
        for (int y = 0; y < HEIGHT - 1; y++) {
            if (world[x][y] == Tileset.WALL) {
                if (world[x][y + 1] == Tileset.FLOOR && world[x][y - 1] == Tileset.NOTHING) {
                    world[x][y] = Tileset.LOCKED_DOOR;
                    world[x][y + 1] = Tileset.AVATAR;
                    return true;
                } else {
                    return false;
                }
            }
        }
        return false;
    }

    public static Room generateRoom(Random seedRand, TETile[][] world) {
        Position topLeft = getRandPos(seedRand);
        int roomH = seedRand.nextInt(5) + 2;
        int roomW = seedRand.nextInt(8) + 2;
        Room current = new Room(topLeft, roomH, roomW);
        current.buildWall(world);
        return current;
    }

    private static class Position {
        private int x;
        private int y;

        Position(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() {
            return this.x;
        }

        public int getY() {
            return this.y;
        }

        public double distTo(Position p) {
            return Math.pow((x - p.x), 2) + Math.pow((y - p.y), 2);
        }

        public Position getIntersect(Position p) {
            int xCoordinate = this.x;
            int yCoordinate = p.getY();
            return new Position(xCoordinate, yCoordinate);
        }

        public Room tunnelRight(Position p) {
            return new Room(this, 1, p.getX() - x);
        }

        public Room tunnelLeft(Position p) {
            return new Room(p, 1, x - p.getX());
        }

        public Room tunnelUp(Position p) {
            return new Room(p, p.getY() - y, 1);
        }

        public Room tunnelDown(Position p) {
            return new Room(this, y - p.getY(), 1);
        }
    }

    private static Position getRandPos(Random seedRand) {
        int x = seedRand.nextInt(60) + 10;
        int y = seedRand.nextInt(30) + 10;
        return new Position(x, y);
    }

    public void showMenu() {
        StdDraw.setXscale(0, 90);
        StdDraw.setYscale(0, 60);
        StdDraw.clear(Color.BLACK);
        Font font = new Font("Monaco", Font.BOLD, 30);
        Font font1 = new Font("Monaco", Font.BOLD, 17);
        StdDraw.setFont(font);
        StdDraw.setPenColor(Color.WHITE);
        StdDraw.text(45, 40, "CS61B: THE GAME");
        StdDraw.setFont(font1);
        StdDraw.text(45, 27, "New Game (N)");
        StdDraw.text(45, 25, "Load Game (L)");
        StdDraw.text(45, 23, "Replay (R)");
        StdDraw.text(45, 21, "Undo (U)");
        StdDraw.text(45, 19, "Quit (Q)");
        StdDraw.show();
        StdDraw.pause(1000);
    }

    public void showError() {
        StdDraw.setXscale(0, 90);
        StdDraw.setYscale(0, 60);
        StdDraw.clear(Color.BLACK);
        Font font = new Font("Monaco", Font.BOLD, 30);
        StdDraw.setFont(font);
        StdDraw.setPenColor(Color.WHITE);
        StdDraw.text(45, 45, "Invalid input!");
        StdDraw.show();
        StdDraw.pause(1000);
    }

    public void promptForSeed() {
        StdDraw.setXscale(0, 90);
        StdDraw.setYscale(0, 60);
        StdDraw.clear(Color.BLACK);
        StdDraw.setFont();
        StdDraw.setPenColor(Color.WHITE);
        StdDraw.text(45, 45, "Enter a seed:");
        StdDraw.show();
    }

    public String getSeed() {
        StringBuilder result = new StringBuilder();
        while (true) {
            if (StdDraw.hasNextKeyTyped()) {
                String key = Character.toString(Character.toUpperCase(StdDraw.nextKeyTyped()));
                if (key.equals("S")) {
                    return result.toString();
                } else {
                    result.append(key);
                }
            }
        }
    }


    public TETile[][] move(int i, int j, TETile[][] world) {
        Position a = getAvatar(world);
        int x = a.getX();
        int y = a.getY();
        if (world[x + i][y + j] == Tileset.FLOOR) {
            world[x + i][y + j] = Tileset.AVATAR;
            world[x][y] = Tileset.FLOOR;
        }
        return world;
    }

    public Position getAvatar(TETile[][] world) {
        for (int y = 0; y < 50; y++) {
            for (int x = 0; x < 80; x++) {
                if (world[x][y] == Tileset.AVATAR) {
                    return new Position(x, y);
                }
            }
        }
        return null;
    }

    public void visualize(TETile[][] world) {
        ter.renderFrame(world);
    }

    public void replay(TETile[][] world) {
        visualize(world);
        StdDraw.pause(1000);
    }

    public String undo(String commands) {
        String prev = commands.substring(0, commands.length() - 1);
        String last = Character.toString(commands.charAt(prev.length() - 1));
        String next = switch (last) {
            case "W" -> "S";
            case "S" -> "W";
            case "A" -> "D";
            case "D" -> "A";
            default -> "";
        };
        return prev + next;
    }

    public String getTexture(TETile[][] world) {
        int x = (int) StdDraw.mouseX();
        int y = (int) StdDraw.mouseY();
        try {
            return world[x][y - 4].description();
        } catch (ArrayIndexOutOfBoundsException e) {
            return "nothing";
        }
    }

    public ArrayDeque<String> toArrayDeque(String input) {
        ArrayDeque<String> result = new ArrayDeque<>();
        char[] commands = input.toUpperCase().toCharArray();
        for (char ch: commands) {
            result.addLast(Character.toString(ch));
        }
        return result;
    }
}
