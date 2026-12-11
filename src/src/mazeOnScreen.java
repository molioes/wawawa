import java.awt.*;
import java.util.*;
import java.awt.event.*;
import javax.swing.*;
class mazeOnScreen extends Canvas{
    private char[][] maze;
    LinkedList<Rectangle> list;
    private int[][] shadow;
    public mazeOnScreen(char[][] m){
        maze = m;
        list = new LinkedList<>();
        shadow=new int[m.length][m[0].length];
        for(int i =0;i<maze.length;i++){
            for(int j = 0;j<maze.length;j++){
                if(maze[i][j]=='0'){
                    list.add(new Rectangle(j*50,i*50,50,50));
                    shadow[i][j]=Integer.MAX_VALUE;
                }
                else{
                    shadow[i][j]=-1;
                }
            }
        }
    }
    public char[][] getMaze(){
        return maze;
    }
    public int paths(){
        int count =0;
        for(int i = 0;i<maze.length;i++){
            for(int j = 0;j<maze[i].length;j++){
                if(maze[i][j]=='1') count++;
            }
        }
        return count;
    }
    public int[][] getS(){return shadow;}
    public LinkedList<Rectangle> getList(){
        return list;
    }

    @Override
    public void paint(Graphics window) {
        window.setColor(Color.BLACK);
        for(int i =0;i<maze.length;i++){
            for(int j = 0;j<maze.length;j++){
                if(maze[i][j]=='0'){
                    window.fillRect(j*50,i*50,50,50);
                }
            }
        }
    }
}