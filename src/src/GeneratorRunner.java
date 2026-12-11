import java.awt.event.HierarchyListener;
import java.util.LinkedHashSet;
import java.util.LinkedList;

public class GeneratorRunner {
    public static void main(String[] args) {
        Kruskal k = new Kruskal(20,20);
        k.printMatrix();
        System.out.println();
        System.out.println(k.report());
        String[] split = k.report().split("\n");
        for(String s : split)
            System.out.println(s);
        System.out.println();
        Factory.run(20,20);
        char[][] maze = Factory.getMaze();
        for(char[] arr:maze){
            for(char c : arr){
                System.out.print(c);
            }
            System.out.println();
        }
        System.out.println();
        System.out.println(Factory.getBowls());
        System.out.println(Factory.getBowls().size());
        Factory.run(10,10);
        System.out.println();
        maze = Factory.getMaze();
        for(char[] arr:maze){
            for(char c : arr){
                System.out.print(c);
            }
            System.out.println();
        }
        System.out.println();
        System.out.println(Factory.getBowls());
        System.out.println(Factory.getBowls().size());
        char[][] vrt = new char[maze.length][maze[0].length];
        char[][] hrz = new char[maze.length][maze[0].length];
        for(BowlData b : Factory.getBowls()){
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
        System.out.println();
        for(int i=0; i<hrz.length; i++){
            for(int j=0; j<hrz[0].length; j++){
                boolean vrtE = vrt[i][j]==0;
                boolean hrzE = hrz[i][j]==0;
                if(vrtE&&hrzE) {
                    System.out.print(maze[i][j]);
                    continue;
                }
                if(!(vrtE||hrzE)) {
                    System.out.print("+");
                    continue;
                }
                System.out.print(!vrtE?vrt[i][j]:hrz[i][j]);
            }
            System.out.println();
        }
        System.out.println();
        char[][] aug = Factory.getAugmentedMaze();
        for(char[] arr:aug){
            for(char c : arr){
                System.out.print(c);
            }
            System.out.println();
        }
        System.out.println();
        char[][] ex = new char[][] {{'1','1','1'},{'1','0','1'},{'1','0','0'}};
        char[][] m = Helper.trace(ex,0,0,2,0);
        Helper.printMatrix(ex);
        System.out.println();
        Helper.printMatrix(m);
        System.out.println();
        Helper.printMatrix(maze);
        System.out.println();
        int x = 0;
        int y = 0;
        int x2 = 0;
        int y2 = 0;
        while(maze[x][y]=='0'||maze[x2][y2]=='0'){
            x = Helper.chooseRandom(0,10,1);
            y = Helper.chooseRandom(0,10,1);
            x2 = Helper.chooseRandom(0,10,1);
            y2 = Helper.chooseRandom(0,10,1);
        }
        m = Helper.trace(maze,x,y,x2,y2);
        Helper.printMatrix(m);
        LinkedHashSet<int[]> walk = Helper.randomWalk(maze,x,y,x2,y2,20,25,100);
        System.out.println("---------"+x+" "+y+" "+x2+" "+y2);
        Helper.printSetOfArrays(walk);
        System.out.println();
        Helper.printMatrix(maze);
        m = Helper.wander(maze,x,y,x2,y2,0,60,2000);
        System.out.println();
        Helper.printMatrix(m);
    }
}