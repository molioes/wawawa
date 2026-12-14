import java.awt.*;
import java.util.Arrays;
class shark extends Brick{
    private int x, y, w, h;
    private Image I;
    private int[][] painted;
    private int xSpeed;
    private int ySpeed;
    private int[][] shadow;
    private char[][] path;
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
        shadow = new int[size][size];
        for(int i =0;i<shadow.length;i++){
            Arrays.fill(shadow[i],Integer.MAX_VALUE);
        }
    }
    public int getX( ){ return x; }
    public void setX( int ex ){ x = ex; }
    public int getY( ){ return y; }
    public void setY( int wy ){ y = wy; }
    public int getW(){ return w; }
    public int getH(){ return h; }
    public void setW(int ww) { w = ww;}
    public void setH(int hh) { h = hh;}
    public void getPaint(){
        painted[getX()/10][getY()/10]=1;
    }

    //paintbrsuh
    public void recur(int r, int c, mazeOnScreen m,int s, paintbrush p){
        if(r > -1 && c > -1 && r < m.getMaze().length && c < m.getMaze()[0].length && onPath(m)&&s<shadow[r][c]) {
            if(p.intersects(this)){
                shadow[r][c]=s;
                return;
            }
            shadow[r][c]=s;
            recur(r - 1, c, m,s+1,p);
            recur(r + 1, c, m,s+1,p);
            recur(r, c - 1, m,s+1,p);
            recur(r, c + 1, m,s+1,p);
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
        I=Toolkit.getDefaultToolkit().getImage("sharkUp.png");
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
    private int canSeePaintbrush(paintbrush p){
        int[] fCoords = new int[] {y/50,x/50};
        int[] pCoords = new int[] {p.getY()/50,p.getX()/50};
        return fCoords[0]==pCoords[0]?1:fCoords[1]==pCoords[1]?2:0;
    }
    public void seek(paintbrush p, mazeOnScreen m){
        int oculus = canSeePaintbrush(p);
        if(oculus==0)
            return;
        int[] fCoords = new int[] {y/50,x/50};
        int[] pCoords = new int[] {p.getY()/50,p.getX()/50};
        if(oculus==1){
            if(fCoords[1]<pCoords[1])
                moveRight(m);
            else moveLeft(m);
        } else {
            if(fCoords[0]<pCoords[0])
                moveDown(m);
            else moveUp(m);
        }
    }
    public boolean delayedMove(paintbrush p, mazeOnScreen m, int minSteps, int maxSteps, int iterations){
        int[] fCoords = new int[] {y/50,x/50};
        int[] pCoords = new int[] {p.getY()/50,p.getX()/50};
        path = Helper.wander(m.getMaze(),fCoords[0],fCoords[1],pCoords[0],pCoords[1],minSteps,maxSteps,iterations);
        boolean cont = false;
        outer:
        for(char[] rw : path)
            for(char col : rw)
                if(col=='1'){
                    cont = true;
                    break outer;
                }
        if(!cont)
            return false;
        int r = fCoords[0];
        int c = fCoords[1];
        if(c<path.length-1&&path[r][c+1]=='1')
            moveRight(m);
        if(c>0&&path[r][c-1]=='1')
            moveLeft(m);
        if(r<path.length-1&&path[r+1][c]=='1')
            moveDown(m);
        if(r>0&&path[r-1][c]=='1')
            moveUp(m);
        return true;
    }
    public void optimizedMove(paintbrush p, mazeOnScreen m){
        int[] fCoords = new int[] {y/50,x/50};
        int[] pCoords = new int[] {p.getY()/50,p.getX()/50};
        path = Helper.trace(m.getMaze(),fCoords[0],fCoords[1],pCoords[0],pCoords[1]);
        int r = fCoords[0];
        int c = fCoords[1];
        if(c<path.length-1&&path[r][c+1]=='1')
            moveRight(m);
        if(c>0&&path[r][c-1]=='1')
            moveLeft(m);
        if(r<path.length-1&&path[r+1][c]=='1')
            moveDown(m);
        if(r>0&&path[r-1][c]=='1')
            moveUp(m);
    }
    public void lose(Graphics window, int w){
        Graphics2D g2 = (Graphics2D) window; //use .gif or .png, you can choose the image
        g2.drawImage(Toolkit.getDefaultToolkit().getImage("sharkWin.png"),150,150, 300, 300, this);
        window.setFont(new Font("Algerian",Font.BOLD, 50));
        window.setColor(Color.RED);
        window.drawString("Haha you lose!", 50, 100);
        window.setColor(Color.ORANGE);
        window.drawString("Your Score: " + w, 60, 145);
    }





    public void paint( Graphics window )

    {

        //Draw the Paddle with graphics methods
        //or use an Image
//        window.drawString("Rudolf only got a story because the night was foggy, otherwise he would have been benched ",10,300);
//        window.drawString("forever... But it WAS foggy that night ",10,330);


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
