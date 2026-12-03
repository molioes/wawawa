import java.util.*;

public class Helper {
    public static int chooseRandom(int low, int high, int multiple){
        int bottom = low/multiple;
        int top = high/multiple;
        return (int)(Math.random()*(top-bottom)+bottom)*multiple;
    }
    private static LinkedList<int[]> bfs(char[][] maze, int sr, int sc, int er, int ec){
        LinkedList<Integer> q = new LinkedList<>();
        LinkedList<LinkedList<int[]>> visited = new LinkedList<>();
        q.add(sr);
        q.add(sc);
        visited.add(new LinkedList<>());
        while(!q.isEmpty()){
            int r = q.remove();
            int c = q.remove();
            LinkedList<int[]> coords = visited.remove();
            if(r<0||r>=maze.length||c<0||c>= maze.length||maze[r][c]=='0')
                continue;
            coords.add(new int[] {r,c});
            if(r==er&&c==ec)
                return coords;
            maze[r][c] = '0';
            q.add(r-1);
            q.add(c);
            q.add(r+1);
            q.add(c);
            q.add(r);
            q.add(c-1);
            q.add(r);
            q.add(c+1);
            int times = 4;
            while(times-->0) {
                LinkedList<int[]> nov = new LinkedList<>(coords);
                visited.add(nov);
            }
        }
        return null;
    }
    public static char[][] trace(char[][] maze, int startRow, int startCol, int locRow, int locCol){
        char[][] neo = new char[maze.length][maze[0].length];
        for (int i = 0; i < maze.length; i++)
            System.arraycopy(maze[i], 0, neo[i], 0, maze[0].length);
        LinkedList<int[]> coords = bfs(neo,startRow,startCol,locRow,locCol);
        Helper.printListOfArrays(coords);
        neo = new char[maze.length][maze[0].length];
        for(int i=0; i<neo.length; i++)
            Arrays.fill(neo[i],'0');
        if(coords!=null)
            for(int[] r : coords)
                neo[r[0]][r[1]] = '1';
        return neo;
    }
    public static void printMatrix(char[][] m){
        for(char[] r:m){
            for(char c : r)
                System.out.print(c);
            System.out.println();
        }
    }
    public static void printListOfArrays(LinkedList<int[]> list){
        if(list==null)
            return;
        for(int[] arr : list)
            System.out.print(Arrays.toString(arr)+" ");
        System.out.println();
    }
}