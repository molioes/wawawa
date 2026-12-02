import java.awt.*;
import java.util.Arrays;
class shark extends Brick{
    private int x, y, w, h;
    private Image I;
    private int[][] painted;
    private int xSpeed;
    private int ySpeed;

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

    public boolean follow(shark this, paintbrush p){
        //wau dau skaub
        if(this.intersects(p)){
            return true;
        }

        return false;
    }

    public void move(){
        this.setX(this.getX() + xSpeed);
        this.setY(this.getY() + ySpeed);
    }

    public void keepInBounds( mazeOnScreen m) {
        if(onPath(m)) {
            if (this.getX() + xSpeed <= 1 || this.getX() + xSpeed >= 820 - this.getW()) {
                xSpeed *= (-1);
                this.setX(this.getX() + xSpeed);
            }
            if (this.getY() + ySpeed <= 1) {
                ySpeed *= (-1);
                this.setY(this.getY() + ySpeed);
            }
            if (this.getY() + ySpeed >= 605 - this.getH()) {
                xSpeed = 0;
                ySpeed = 0;
            }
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
