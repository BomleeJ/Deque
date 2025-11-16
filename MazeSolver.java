import java.util.List;
import java.util.LinkedList;
import java.util.ArrayList;

final public class MazeSolver {
    private MazeSolver() {}

    /**
     * Returns a list of coordinates on the shortest path from {@code src} to {@code tgt}
     * by executing a breadth-first search on the graph represented by a 2D-array of size m x n.
     * Please note, you MUST use your ResizingDeque implementation as the BFS queue for this method.
     * <p>
     * Input {@code maze} guaranteed to be a non-empty and valid matrix.
     * Input {@code src} and {@code tgt} are guaranteed to be valid, in-bounds, and not blocked.
     * <p>
     * Do NOT modify this method header.
     *
     * @param maze the input maze, which is a 2D-array of size m x n
     * @param src The starting Coordinate of the path on the matrix
     * @param tgt The target Coordinate of the path on the matrix
     * @return an empty list if there is no path from {@param src} to {@param tgt}, otherwise an
     * ordered list of vertices in the shortest path from {@param src} to {@param tgt},
     * with the first element being {@param src} and the last element being {@param tgt}.
     * @implSpec This method should run in worst-case O(m x n) time.
     */

    private static boolean nextNodeIsReachable(int X, int Y, int[][] maze) {
        if (Y >= maze.length || Y < 0 || X < 0 || X >= maze[0].length) {
            return false;
        }

        return maze[Y][X] == 0;
    }

    public static List<Coordinate> getShortestPath(int[][] maze, Coordinate src, Coordinate tgt) {
        int numRows = maze.length;
        int numCols = maze[0].length;

        int[] parents = new int[numRows * numCols];
        Coordinate[] parentCoord = new Coordinate[numRows * numCols];

        LinkedList<Coordinate> li = new LinkedList<Coordinate>();
        // nodes are numbered by index row * numRows + col
        // then for each cell we check the top, bottom, left, right and add resident edges
        ResizingDequeImpl<Coordinate> que = new ResizingDequeImpl<Coordinate>();
        que.addLast(src);

        int[] dx = {1, -1, 0, 0};
        int[] dy = {0, 0, 1, -1};

        while (que.size() > 0) {
            Coordinate parent = que.pollFirst();
            int col = parent.getX();
            int row = parent.getY();
            int idx = row * numRows + col;

            for (int i = 0; i < 4; i++) {
                int nX = col + dx[i];
                int nY = col + dx[i];

                if (nextNodeIsQueable(nX, nY, maze)) {
                    int newLinear = nY * numRows + nX;
                    int parentLinear = row * numRows + col;
                    Coordinate newCoord = new Coordinate(nX, nY);
                    parents[newLinear] = parentLinear;
                    parentCoord[newLinear] = parent;

                    if (newCoord.equals(tgt)) {
                        break;
                    }

                    que.addLast(newCoord);

                }

            }

            ArrayList<Coordinate> paths = new ArrayList<Coordinate>();



        }

        return li;

    }
}