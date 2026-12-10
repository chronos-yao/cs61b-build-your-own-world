package byow.lab12;

import byow.TileEngine.TERenderer;
import byow.TileEngine.TETile;
import byow.TileEngine.Tileset;

import java.util.Random;

/**
 * Draws a world consisting of hexagonal regions.
 */
public class HexWorld {
    private static final int WIDTH = 60;
    private static final int HEIGHT = 60;

    private static void drawHexGroup(int size, TETile[][] world, Random seedRand) {
        drawHexLine(size, 5, 30 - size / 2, 40, world, seedRand);
        drawHexLine(size, 4, 30 - size / 2 - 2 * size + 1, 40 - size, world, seedRand);
        drawHexLine(size, 4, 30 - size / 2 + 2 * size - 1, 40 - size, world, seedRand);
        drawHexLine(size, 3, 30 - size / 2 - 4 * size + 2, 40 - 2 * size, world, seedRand);
        drawHexLine(size, 3, 30 - size / 2 + 4 * size - 2, 40 - 2 * size, world, seedRand);
    }

    private static void drawHexLine(int size, int count, int x, int y,
                                    TETile[][] world, Random seedRand) {
        for (int i = 0; i < count; i++) {
            TETile texture = getRandTexture(seedRand.nextInt(4));
            addHexagon(size, x, y - 2 * i * size, world, texture);
        }
    }

    private static void addHexagon(int size, int x, int y, TETile[][] world, TETile texture) {
        for (int i = 0; i < size; i++) {
            drawRow(size + 2 * i, x - i, y - i, world, texture);
            drawRow(size + 2 * i, x - i, y - 2 * size + 1 + i, world, texture);
        }
    }

    private static void drawRow(int length, int x, int y, TETile[][] world, TETile texture) {
        for (int i = x; i < x + length; i++) {
            world[i][y] = texture;
        }
    }

    private static TETile getRandTexture(int seed) {
        if (seed == 0) {
            return Tileset.FLOWER;
        } else if (seed == 1) {
            return Tileset.GRASS;
        } else if (seed == 2) {
            return Tileset.SAND;
        } else if (seed == 3) {
            return Tileset.MOUNTAIN;
        } else if (seed == 4) {
            return Tileset.TREE;
        }
        return Tileset.NOTHING;
    }

    public static void main(String[] args) {
        // initialize the tile rendering engine with a window of size WIDTH x HEIGHT
        TERenderer ter = new TERenderer();
        ter.initialize(WIDTH, HEIGHT);

        // initialize tiles
        TETile[][] world = new TETile[WIDTH][HEIGHT];
        for (int x = 0; x < WIDTH; x += 1) {
            for (int y = 0; y < HEIGHT; y += 1) {
                world[x][y] = Tileset.NOTHING;
            }
        }

        long seed = 2333;
        Random random = new Random(seed);

        int size = random.nextInt(4);


        // fills in a block 14 tiles wide by 4 tiles tall
        drawHexGroup(size, world, random);

        // draws the world to the screen
        ter.renderFrame(world);
    }
}
