package byow.Core;


import byow.TileEngine.TETile;
import edu.princeton.cs.algs4.StdDraw;

public class TestThings {
//    public static String undo(String commands) {
//        String prev = commands.substring(0, commands.length() - 1);
//        String last = Character.toString(commands.charAt(prev.length() - 1));
//        String next;
//        switch (last) {
//            case "W":
//                next = "S";
//                break;
//            case "S":
//                next = "W";
//                break;
//            case "A":
//                next = "D";
//                break;
//            case "D":
//                next = "A";
//                break;
//            default:
//                next = "";
//        }
//        return prev + next;
//    }

    public static void main(String[] args) {
//        TETile prev = Tileset.AVATAR;
//        TERenderer ter = new TERenderer();
//        String a = "n4263135840493895641s";
//        Engine engine = new Engine();
//        TETile[][] world = engine.interactWithInputString(a);
//        ter.initialize(90, 60, 5 , 5);
//        StdDraw.enableDoubleBuffering();
//        Font font = new Font("Monaco", Font.BOLD, 10);
//        StdDraw.setFont(font);
//        StdDraw.setPenColor(Color.WHITE);
//        while (true) {
//            ter.renderFrame(world);
//            TETile current = engine.getTexture(world);
//            if (current != prev) {
//                prev = current;
//            }
//            StdDraw.text(5, 55, prev.description());
//            StdDraw.show();
//            StdDraw.pause(1000);
//        }


        Engine engine = new Engine();
//        engine.interactWithInputString("n7313251667695476404sasdw:q");
//        engine.interactWithInputString("lwsa");
        engine.interactWithKeyboard();





    }
}
