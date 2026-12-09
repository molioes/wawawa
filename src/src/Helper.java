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
    public static int adj(char[][] m, int r, int c, boolean o){
        if(!o){
           if(r<0||r>=m.length||c<0||c>=m[0].length||m[r][c]=='0')
               return 0;
           return 1;
        }
        return adj(m,r-1,c,false)+adj(m,r+1,c,false)+adj(m,r,c-1,false)+adj(m,r,c+1,false);
    }
    public static char get(char[][] m, int r, int c){
        if(r<0||r>=m.length||c<0||c>=m[0].length)
            return '0';
        return m[r][c];
    }
    public static LinkedList<int[]> randomWalk(char[][] m, int sr, int sc, int er, int ec, int min, int max){
        int steps = 0;
        int r = sr;
        int c = sc;
        LinkedList<int[]> vis = new LinkedList<>();
        while(true) {
            while (steps < max) {
                while (true) {
                    if (r == er && c == ec && steps > min)
                        return vis;
                    int rand = chooseRandom(0, 4, 1);
                    if (rand == 0)
                        if (get(m, r - 1, c) != '0' && !contains(vis, new int[]{r - 1, c})) {
                            r--;
                            vis.add(new int[]{r - 1, c});
                            break;
                        }
                    if (rand == 1)
                        if (get(m, r + 1, c) != '0' && !contains(vis, new int[]{r + 1, c})) {
                            r++;
                            vis.add(new int[]{r + 1, c});
                            break;
                        }
                    if (rand == 2)
                        if (get(m, r, c - 1) != '0' && !contains(vis, new int[]{r, c - 1})) {
                            c--;
                            vis.add(new int[]{r, c - 1});
                            break;
                        }
                    if (rand == 3)
                        if (get(m, r, c + 1) != '0' && !contains(vis, new int[]{r, c + 1})) {
                            c++;
                            vis.add(new int[]{r, c + 1});
                            break;
                        }
                }
                steps++;
            }
        }
    }
    public static boolean contains(LinkedList<int[]> list, int[] arr){
        for(int[] r : list){
            if(r[0]==arr[0]&&r[1]==arr[1])
                return true;
        }
        return false;
    }
    public static void printListOfArrays(LinkedList<int[]> list){
        if(list==null)
            return;
        for(int[] arr : list)
            System.out.print(Arrays.toString(arr)+" ");
        System.out.println();
    }
}