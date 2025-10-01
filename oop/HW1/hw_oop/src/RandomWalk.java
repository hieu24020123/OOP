import java.util.Scanner;

public class RandomWalk {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        StdDraw.setScale(-n - 0.5, n + 0.5);
        StdDraw.clear(StdDraw.GRAY);
        StdDraw.enableDoubleBuffering();

        int x = 0, y = 0;
        int steps = 0;
        StdDraw.setPenColor(StdDraw.BLUE);
        StdDraw.filledSquare(x, y, 0.45);
        StdDraw.show();
        StdDraw.pause(100);
        int[][] dirs = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};
        int dir = 0;
        int length = 1;
        while (Math.abs(x) < n && Math.abs(y) < n) {
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < length; j++) {
                    StdDraw.setPenColor(StdDraw.WHITE);
                    StdDraw.filledSquare(x, y, 0.45);
                    x += dirs[dir][0];
                    y += dirs[dir][1];
                    steps++;
                    StdDraw.setPenColor(StdDraw.BLUE);
                    StdDraw.filledSquare(x, y, 0.45);
                    StdDraw.show();
                    StdDraw.pause(40);
                    if (Math.abs(x) >= n && Math.abs(y) >= n) {
                        System.out.println("Total steps = " + steps);
                        return;
                    }

                }
                dir = (dir + 1) % 4;
            }
            length++;
        }
        System.out.println("Total steps = " + steps);

    }


    }

