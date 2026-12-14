import java.awt.*;
import java.util.Arrays;
    class Fishy extends Brick{
        private int x, y, w, h;
        private Image I;
        private int[][] shadow;
        private char[][] path;
        public Fishy(int xx, int yy, int ww, int hh, int size){
            x = xx;
            y = yy;
            w = ww;
            h = hh;
            I=Toolkit.getDefaultToolkit().getImage("fishyleft.png");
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
        public void moveLeft(mazeOnScreen m){
            I=Toolkit.getDefaultToolkit().getImage("fishyleft.png");
            if(getX()>15&&onPath(m))
                setX(getX()-50);
            if(!onPath(m)) setX(getX()+50);

        }
        public void moveRight(mazeOnScreen m){
            I=Toolkit.getDefaultToolkit().getImage("fishyright.png");
            if(getX()<420)
                setX(getX()+50);
            if(!onPath(m)) setX(getX()-50);

        }
        public void moveUp(mazeOnScreen m){
            I=Toolkit.getDefaultToolkit().getImage("fishyup.png");
            if(getY()>15)
                setY(getY()-50);
            if(!onPath(m))setY(getY()+50);

        }
        public void moveDown(mazeOnScreen m){
            I=Toolkit.getDefaultToolkit().getImage("fishydown.png");
            if(getY()<420)
                setY(getY()+50);
            if(!onPath(m))setY(getY()-50);

        }

        public void lose(Graphics window, int w){
            Graphics2D g2 = (Graphics2D) window; //use .gif or .png, you can choose the image
            g2.drawImage(Toolkit.getDefaultToolkit().getImage("goldwin.png"),100,150, 300, 300, this);
            window.setFont(new Font("Algerian",Font.BOLD, 50));
            window.setColor(Color.RED);
            window.drawString("Haha you lose", 50, 100);
            window.setColor(Color.ORANGE);
            window.drawString("Your Score: " + w, 60, 145);        }

//paintbrsuh
//        public void move(paintbrush p,mazeOnScreen m){
//            int[][] maze = p.getShadow();
//            int v = x/50;
//            int h = y/50;
//            int i=Integer.MAX_VALUE;
//            int dir=0;
//            if(h>1&&i>maze[h-1][v]){
//                dir=1;
//                i=maze[h-1][v];
//            }
//            if(h<maze.length-1&&i>maze[h+1][v]){
//                dir=2;
//                i=maze[h+1][v];
//            }
//            if(v>1&&i>maze[h][v-1]){
//                dir=3;
//                i=maze[h][v-1];
//            }
//            if(v<maze[0].length-1&&i>maze[h][v+1]){
//                dir=4;
//                i=maze[h][v+1];
//            }
//            if(dir==1){
//                moveUp(m);
//            }
//            if(dir==2){
//                moveDown(m);
//            }
//            if(dir==3){
//                moveLeft(m);
//            }
//            if(dir==4){
//                moveRight(m);
//            }
//
//        }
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

        public void paint( Graphics window )
        {

            //Draw the Paddle with graphics methods
            //or use an Image
//            for(int i =0;i<shadow.length;i++){
//                for(int j = 0;j<shadow.length;j++){
//                    if(shadow[i][j]==1){
//                        window.fillRect(i*10,j*10,50,50);
//                    }
//                }
//            }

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
