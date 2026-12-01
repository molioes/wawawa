import java.awt.*;
import java.util.Arrays;
    class Fishy extends Brick{
        private int x, y, w, h;
        private Image I;
        private int[][] shadow;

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
//paintbrsuh
        public void move(paintbrush p){
            int h =p.getX()-x;
            int v =p.getY()-y;
            boolean bigger;
            boolean flag =false;
            if(Math.abs(h)<Math.abs(v)) bigger = true;
            else bigger = false;
            if(bigger){
                if(h>0){

                }
            }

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
            window.setColor(Color.RED);
            window.drawString("FISHDFHKSDJFKSDHGLD",100,100);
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
