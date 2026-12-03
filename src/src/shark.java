import java.awt.*;
import java.util.Arrays;
class shark extends Brick{
    private int x, y, w, h;
    private Image I;
    private int[][] painted;
    private int xSpeed;
    private int ySpeed;
    private int[][] shadow;

    public shark(int xx, int yy, int ww, int hh, int size){
        x = xx;
        y = yy;
        w = ww;
        h = hh;
        I=Toolkit.getDefaultToolkit().getImage("sharkLeft.png");
        painted = new int[size][size];
        for(int i =0;i<painted.length;i++){
            Arrays.fill(painted[i],0);
        }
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

    //paintbrsuh
    public void recur(int r, int c, mazeOnScreen m){
        if(r > -1 && c > -1 && r < m.getMaze().length && c < m.getMaze()[0].length && onPath(m)) {

            recur(r - 1, c, m);
            recur(r + 1, c, m);
            recur(r, c - 1, m);
            recur(r, c + 1, m);
        }
    }

    public boolean onPath(mazeOnScreen m){
        boolean yes=true;
        Rectangle p = new Rectangle(getX(),getY(),getW(),getH());
        for(int i =0;i<m.getList().size();i++){
            if(m.getList().get(i).intersects(p)){
                yes = false;
                break;
            }
        }
        return yes;
    }
    public void moveLeft(mazeOnScreen m){
        I=Toolkit.getDefaultToolkit().getImage("sharkLeft.png");
        if(getX()>15&&onPath(m))
            setX(getX()-50);
        if(!onPath(m))
            setX(getX()+50);

    }
    public void moveRight(mazeOnScreen m){
        I=Toolkit.getDefaultToolkit().getImage("sharkRight.png");
        if(getX()<420)
            setX(getX()+50);
        if(!onPath(m))
            setX(getX()-50);

    }
    public void moveUp(mazeOnScreen m){
        I=Toolkit.getDefaultToolkit().getImage("sharkUp.jpg");
        if(getY()>15)
            setY(getY()-50);
        if(!onPath(m))
            setY(getY()+50);

    }
    public void moveDown(mazeOnScreen m){
        I=Toolkit.getDefaultToolkit().getImage("sharkDown.png");
        if(getY()<420)
            setY(getY()+50);
        if(!onPath(m))
            setY(getY()-50);

    }

    public void follow(shark this, paintbrush p, mazeOnScreen m){
        //wau dau skaub
        if(this.intersects(p)){
            return;
        }
        if(this.getX() < 500 && this.getY() < 500 && this.getY() > -1 && this.getX() > -1){

        }
    }



    public void paint( Graphics window )
    {

        //Draw the Paddle with graphics methods
        //or use an Image
        window.setColor(Color.RED);
        window.drawString("Rudolf only got a story because the night was foggy, otherwise he would have been benched ",10,300);
        window.drawString("forever... But it WAS foggy that night ",10,330);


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
    //wuahawugw
}
