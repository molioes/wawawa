import java.awt.*;
import java.util.*;
import java.io.*;

public class paintbrush extends Brick{
    private int x, y, w, h;
    private Image I;
    private int[][] painted;
    private int[][] shadow;
    private mazeOnScreen m;
    private Color color;

    public paintbrush(int xx, int yy, int ww, int hh, int size, mazeOnScreen m){
        x = xx;
        y = yy;
        w = ww;
        h = hh;
        I=Toolkit.getDefaultToolkit().getImage("uppies.jpg");
        painted = new int[size][size];
        for(int i =0;i<painted.length;i++){
            Arrays.fill(painted[i],0);
        }
        shadow = m.getS();
        this.m=m;
        changeColor(Helper.chooseRandom(0,255,1),Helper.chooseRandom(0,255,1),Helper.chooseRandom(0,255,1));
    }
    public int getX( ){ return x; }
    public void setX( int ex ){ x = ex; }
    public int getY( ){ return y; }
    public void setY( int wy ){ y = wy; }
    public int getW(){ return w; }
    public int getH(){ return h; }
    public void getPaint(){
        painted[getX()/10][getY()/10]=1;
    }
    public void moveLeft(mazeOnScreen m){
        I=Toolkit.getDefaultToolkit().getImage("lefties.png");
        if(getX()>15&&onPath(m))
            setX(getX()-50);
        if(!onPath(m)) setX(getX()+50);
        getPaint();
    }
    public void moveRight(mazeOnScreen m){
        I=Toolkit.getDefaultToolkit().getImage("rights.png");
        if(getX()<420)
            setX(getX()+50);
        if(!onPath(m)) setX(getX()-50);
        getPaint();
    }
    public void moveUp(mazeOnScreen m){
        I=Toolkit.getDefaultToolkit().getImage("uppies.jpg");
        if(getY()>15)
            setY(getY()-50);
        if(!onPath(m))setY(getY()+50);
        getPaint();
    }
    public void moveDown(mazeOnScreen m){
        I=Toolkit.getDefaultToolkit().getImage("downs.png");
        if(getY()<420)
            setY(getY()+50);
        if(!onPath(m))setY(getY()-50);
        getPaint();
    }
    public boolean onPath(mazeOnScreen m){
        boolean yes=true;
        Rectangle p = new Rectangle(getX(),getY(),getW(),getH());
        for(int i =0;i<m.getList().size();i++){
            if(m.getList().get(i).intersects(p)){
                return false;
            }
        }
        return true;

    }
    public int[][] getPainted(){
        return painted;
    }
    public void update(){
        Queue<Integer[]> q = new LinkedList<>();
        q.add(new Integer[]{getX(),getY()});
        int count=0;
        shadow = m.getS();
        while(!q.isEmpty()){
            Queue<Integer[]> temp = new LinkedList<>();
            while(!q.isEmpty()){
                Integer[] pee = q.remove();
                int r = pee[0];
                int c = pee[1];
                System.out.println(r+" "+c);
                if(r>0&&r<shadow.length&&c>0&&c<shadow[r].length&&shadow[r][c]<count){
                    shadow[r][c]=count;
                    temp.add(new Integer[]{r-1,c});
                    temp.add(new Integer[]{r+1,c});
                    temp.add(new Integer[]{r,c-1});
                    temp.add(new Integer[]{r,c+1});
                }
            }
            q=temp;
            count++;
        }
    }
    public void paint( Graphics window )
    {

        //Draw the Paddle with graphics methods
        //or use an Image
        window.setColor(color);
        for(int i =0;i<painted.length;i++){
            for(int j = 0;j<painted.length;j++){
                if(painted[i][j]==1){
                    window.fillRect(i*10,j*10,50,50);
                }
            }
        }


        //PICK ONE -  YOU CANNOT DO BOTH!!!!


		/*
		window.setColor(Color.RED);
		window.fillRect(getX(), getY(), getW(), getH());
		window.setColor(Color.BLACK);
		window.drawRect(getX(), getY(), getW(), getH());
		*/

        //Find an Image for your Paddle.

		Graphics2D g2 = (Graphics2D) window; //use .gif or .png, you can choose the image
    	g2.drawImage(I, getX(), getY(), getW(), getH(), this);

    }
    public void changeColor(int red, int green, int blue){
        color = new Color(red,green,blue);
    }
    public String toString(){
        return getX()+" "+getY();
    }
    //wuahawugwa
}