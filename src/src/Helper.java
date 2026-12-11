import java.util.*;

public class Helper {
    private static char[][] O;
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
    public static char[][] wander(char[][] maze, int startRow, int startCol, int locRow, int locCol, int minSteps, int maxSteps, int margin){
        char[][] neo = new char[maze.length][maze[0].length];
        for (int i = 0; i < maze.length; i++)
            System.arraycopy(maze[i], 0, neo[i], 0, maze[0].length);
        LinkedHashSet<int[]> coords = randomWalk(neo,startRow,startCol,locRow,locCol,minSteps,maxSteps,margin);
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
        return adj(O,r-1,c,false)+adj(O,r+1,c,false)+adj(O,r,c-1,false)+adj(O,r,c+1,false);
    }
    public static char get(char[][] m, int r, int c){
        if(r<0||r>=m.length||c<0||c>=m[0].length)
            return '0';
        return m[r][c];
    }
    public static LinkedHashSet<int[]> randomWalk(char[][] m, int sr, int sc, int er, int ec, int min, int max, int panic){
        outer:
        while(panic-->0) {
            int steps = 0;
            int r = sr;
            int c = sc;
            LinkedHashSet<int[]> vis = new LinkedHashSet<>();
            O = new char[m.length][m[0].length];
            for(int i=0; i<O.length; i++)
                Arrays.fill(O[i],'0');
            vis.add(new int[]{sr, sc});
            while (steps < max) {
                while (true) {
                    if (r == er && c == ec && steps > min) {
                        if(isValid())
                            return vis;
                        continue outer;
                    }
                    if(isImpossible(m,r,c,vis))
                        continue outer;
                    if(adj(m,r,c,true)>1)
                        continue;
                    int rand = chooseRandom(0, 4, 1);
                    if (rand == 0)
                        if (get(m, r - 1, c) != '0' && !contains(vis, new int[]{r - 1, c})) {
                            vis.add(new int[]{r - 1, c});
                            O[r-1][c] = '1';
                            r--;
                            break;
                        }
                    if (rand == 1)
                        if (get(m, r + 1, c) != '0' && !contains(vis, new int[]{r + 1, c})) {
                            vis.add(new int[]{r + 1, c});
                            O[r+1][c] = '1';
                            r++;
                            break;
                        }
                    if (rand == 2)
                        if (get(m, r, c - 1) != '0' && !contains(vis, new int[]{r, c - 1})) {
                            vis.add(new int[]{r, c - 1});
                            O[r][c-1] = '1';
                            c--;
                            break;
                        }
                    if (rand == 3)
                        if (get(m, r, c + 1) != '0' && !contains(vis, new int[]{r, c + 1})) {
                            vis.add(new int[]{r, c + 1});
                            O[r][c+1] = '1';
                            c++;
                            break;
                        }
                }
                steps++;
            }
            //System.out.println("out of time");
        }
        return null;
    }
    public static boolean isImpossible(char[][] m, int r, int c, LinkedHashSet<int[]> vis){
        int count = 0;
        while(count<4){
            //System.out.println(adj(m,r,c,true));
            if(adj(m,r,c,true)<=1) {
                if (count == 0)
                    if (get(m, r - 1, c) != '0' && !contains(vis, new int[]{r - 1, c}))
                        return false;
                if (count == 1)
                    if (get(m, r + 1, c) != '0' && !contains(vis, new int[]{r + 1, c}))
                        return false;
                if (count == 2)
                    if (get(m, r, c - 1) != '0' && !contains(vis, new int[]{r, c - 1}))
                        return false;
                if (count == 3)
                    if (get(m, r, c + 1) != '0' && !contains(vis, new int[]{r, c + 1}))
                        return false;
            }
            count++;
        }
        //System.out.println("out of space");
        return true;
    }
    public static boolean isValid(){
        for(int i=0; i<O.length; i++)
            for(int j=0; j<O[0].length; j++) {
                //System.out.println(adj(O,i,j,true));
                if (adj(O, i, j, true) > 2)
                    return false;
            }
        return true;
    }
    public static boolean contains(LinkedHashSet<int[]> list, int[] arr){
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
    public static void printSetOfArrays(LinkedHashSet<int[]> list){
        if(list==null)
            return;
        for(int[] arr : list)
            System.out.print(Arrays.toString(arr)+" ");
        System.out.println();
    }
}