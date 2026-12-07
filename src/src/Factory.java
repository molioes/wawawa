import java.util.*;
public class Factory {
    private static char[][] maze;
    private static char[][] aug;
    private static HashSet<BowlData> bowls;
    public static void run(int rows, int cols) {
        Kruskal k = new Kruskal(rows,cols);
        maze = new char[rows][];
        String[] split = k.report().split("\n");
        int i = 0;
        for(String s : split){
            maze[i++] = s.toCharArray();
        }
        loop((int) Math.floor(maze.length*maze[0].length*(Math.random()*1.25)));
        configure((int) Math.ceil(maze.length*(Math.random()*0.25)));
        retrieve();
        printAugmentedMaze();
    }
    private static void loop(int n){
        int panic = 0;
        while(n>0&&panic++<maze.length*maze[0].length/2){
            int r = (int) (Math.random()*maze.length);
            int c = (int) (Math.random()*maze[0].length);
            if(adj(r,c,true)==1){
                maze[r][c] = '1';
                n--;
            }
        }
    }
    private static void retrieve(){
        aug = new char[maze.length][maze[0].length];
        char[][] vrt = new char[maze.length][maze[0].length];
        char[][] hrz = new char[maze.length][maze[0].length];
        for(BowlData b : getBowls()){
            int[] min = b.minCoords;
            int[] max = b.maxCoords;
            if(b.isHorizontal){
                hrz[min[0]][min[1]] = '*'; //*
                hrz[max[0]][max[1]] = '*'; //*
                for(int i=min[1]+1; i<max[1]; i++)
                    hrz[min[0]][i] = '-';
            }
            else{
                vrt[min[0]][min[1]] = '*'; //*
                vrt[max[0]][max[1]] = '*'; //*
                for(int i=min[0]+1; i<max[0]; i++)
                    vrt[i][min[1]] = '|';
            }
        }
        for(int i=0; i<hrz.length; i++){
            for(int j=0; j<hrz[0].length; j++) {
                boolean vrtE = vrt[i][j] == 0;
                boolean hrzE = hrz[i][j] == 0;
                if (vrtE && hrzE) {
                    aug[i][j] = maze[i][j];
                    continue;
                }
                if (!(vrtE || hrzE)) {
                    aug[i][j] = '+';
                    continue;
                }
                aug[i][j] = (!vrtE ? vrt[i][j] : hrz[i][j]);
            }
        }
    }
    private static int adj(int r, int c, boolean o){
        if(r<0||r>=maze.length||c<0||c>=maze[r].length)
            return -1;
        if(!o)
            return maze[r][c]=='1'?1:0;
        int U = adj(r-1,c,false);
        int D = adj(r+1,c,false);
        int L = adj(r,c-1,false);
        int R = adj(r,c+1,false);
        return (U==1&&D==1&&(L!=1||R!=1))||(L==1&&R==1&&(U!=1||D!=1))?1:0;
    }
    public static void configure(int n){
        System.out.println(n);
        int panic = 0;
        bowls = new HashSet<>();
        while(n>0&&panic++<maze.length*maze[0].length/4){
            int r = (int) (Math.random()*maze.length);
            int c = (int) (Math.random()*maze[0].length);
            boolean b = ((int)(Math.random()*2))==1;
            if(maze[r][c]=='1') {
                int[][] span = findLongestSpan(r, c, b);
                if(span[0][0]!=span[1][0]||span[0][1]!=span[1][1]) {
                    BowlData razr = new BowlData(span[0], span[1], new int[]{r, c});
                    if (!isContained(razr)) {
                        bowls.add(razr);
                        n--;
                    }
                }
            }
        }
    }
    private static int[][] findLongestSpan(int r, int c, boolean horizontal){
        int[][] span = new int[2][2];
        int i;
        if(horizontal){
            i = c;
            while(i>=0&&maze[r][i]=='1')
                i--;
            span[0] = new int[] {r,i+1};
            i = c;
            while(i<maze[0].length&&maze[r][i]=='1')
                i++;
            span[1] = new int[] {r,i-1};
        } else {
            i = r;
            while(i>=0&&maze[i][c]=='1')
                i--;
            span[0] = new int[] {i+1,c};
            i = r;
            while(i<maze.length&&maze[i][c]=='1')
                i++;
            span[1] = new int[] {i-1,c};
        }
        return span;
    }
    private static boolean isContained(BowlData bowl){
        for(BowlData b : bowls)
            if(b.intersects(bowl))
                return true;
        return false;
    }
    private static void printAugmentedMaze(){
        for(char[] arr:aug){
            for(char c : arr){
                System.out.print(c);
            }
            System.out.println();
        }
    }
    public static char[][] getMaze(){
        return maze;
    }
    public static char[][] getAugmentedMaze() {return aug;}
    public static HashSet<BowlData> getBowls(){
        return bowls;
    }
}