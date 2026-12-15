import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;

class BreakOut extends JPanel implements Runnable, KeyListener
{
	private boolean[] keys; // this stores booleans for when a key is pressed or not.


	//NOTE - DO ALL of STEP 1 FIRST!
	//PADDLE MUST WORK COMPLETELY
	//step 1
	// define a Paddle
	private paintbrush paint;
	private mazeOnScreen maze;
	private int recent;
	private long tick;
    private Fishy fihs;
    private shark shaq;
	private int count;
	private int[][] old;
	private int num;
	private int lesserc;
	private int life;
	private boolean fwin;
	private boolean swin;
	
	//NOTE : CCOMPLETE ALL of STEP 2 AFTER the PADDLE works
	//step 2
	// define a Ball



	//NOTE : CCOMPLETE ALL of STEP 3 AFTER the PADDLE and BALL BOTH WORK
	//step 3
	// define an ArrayList of Brick

      

	public BreakOut() // create all instance in here
	{
		setBackground(Color.WHITE);

		//make the keys array big enough to store all keys pressed
		keys = new boolean[5];
		recent=-1;
      	tick =0;
		//Step 1
		//initialize the Paddle
		//put the paddle close to the bottom of the screen.
		Factory.run(10,10);
		maze = new mazeOnScreen(Factory.getMaze());
		paint = new paintbrush(200,200,50,50,50,maze);
        count=0;
		lesserc = 0;
		life =5;


		while(!paint.onPath(maze))
			paint = new paintbrush(Helper.chooseRandom(0,500,50), Helper.chooseRandom(0,500,50),50,50,50,maze);
        do fihs = new Fishy(Helper.chooseRandom(0, 500, 50), Helper.chooseRandom(0, 500, 50), 50, 50, 100);
        while (!fihs.onPath(maze));
		do shaq = new shark(Helper.chooseRandom(0, 500, 50), Helper.chooseRandom(0, 500, 50), 50, 50, 100);
		while (!shaq.onPath(maze));
		old= new int[paint.getPainted().length][paint.getPainted()[0].length];
		for(int i=0;i<paint.getPainted().length;i++){
			for(int j = 0;j<paint.getPainted()[i].length;j++){
				old[i][j]=paint.getPainted()[i][j];
			}
		}
		num = maze.paths();
		fwin = false;
		swin=false;
		//Step 2
		//initialize the Ball
		//start the bal in the middle of the screen


		//Step 3
		//make an ArrayList of Bricks

		//Step 3
		//use loops to add Bricks to your ArrayList< Brick >
		// 	each brick will need to have different x & y coordinates, but same width and height
		// 	the x & y coordinates should be based on the width and height you choose


		//DO NOT TOUCH these 3 lines
		addKeyListener( this );   	
		setFocusable( true );		
		new Thread(this).start();	
	}

	// all drawing and game logic goes here
	public void paint( Graphics window )
	{
		// makes the background white
		window.setColor(Color.WHITE); 
		window.fillRect( 0,0, 800, 600); 

		// draws a black box around the outside
		window.setColor(Color.BLACK); 
		window.drawRect( 0,0, 800, 600); 

		// space is pressed
		if(keys[0]) 
		{
			//what do you do here?		
		}
		// left arrow is pressed
		if(keys[1]&&recent==1)
		{
			if((tick%10)==0) {
				paint.moveLeft(maze);
			}
			//move the paddle left			
			keys[2] = false;
			keys[3]=false;
			keys[4]=false;
		}
		// right arrow is pressed
		if(keys[2]&&recent==2)
		{
			if((tick%10)==0){paint.moveRight(maze);}
			//move the paddle right
			keys[1] = false;
			keys[3]=false;
			keys[4]=false;
		}
		if(keys[3]&&recent==3){
			if((tick%10)==0){paint.moveUp(maze);}
			keys[2] = false;
			keys[1]=false;
			keys[4]=false;
		}
		if(keys[4]&&recent==4){
			if((tick%10)==0){paint.moveDown(maze);}
			keys[2] = false;
			keys[3]=false;
			keys[1]=false;
		}
		paint.paint(window);
		tick++;
		if(tick%20==0)
			fihs.optimizedMove(paint,maze);
		if(tick%15==0)
			shaq.seek(paint,maze);
		boolean flag = true;

        for(int i =0;i<old.length;i++){

			for(int j = 0;j<old[i].length;j++){
				if(old[i][j]!=paint.getPainted()[i][j]){
					flag = false;
					break;
				}
			}
		}
		if(!flag){
			count++;
			lesserc++;

		}
		for(int i=0;i<paint.getPainted().length;i++){
			for(int j = 0;j<paint.getPainted()[i].length;j++){
				old[i][j]=paint.getPainted()[i][j];
			}
		}
		//step 1 - draw a Paddle
		if(tick%25==0) {
			if (paint.getX() == fihs.getX() && paint.getY() == fihs.getY()) {
				life--;
				if (life <= 0) {fwin=true;}
			} else if (paint.getX() == shaq.getX() && paint.getY() == shaq.getY()) {
				life--;
				if (life <= 0) {swin=true;}
			}
		}

		maze.paint(window);
        fihs.paint(window);
        shaq.paint(window);
		//step 2 - draw a Ball
		window.setColor(Color.RED);
		window.drawString("Painted:",2,15);
		window.drawString(""+count,2,25);
		window.drawString("Lives:",2,40);
		window.drawString(""+life,2,50);
        window.setColor(Color.WHITE);
        window.drawString("Try not", 2, 65);
        window.drawString("to get", 2, 75);
        window.drawString("caught", 2, 85);
        window.drawString("by the", 2, 95);
        window.drawString("fish and", 2, 105);

        window.drawString("paint all", 2, 115);
        window.drawString("of the", 2, 125);
        window.drawString("squares!", 2, 135);

		if(lesserc == num){
			Factory.run(10,10);
			maze = new mazeOnScreen(Factory.getMaze());
			paint = new paintbrush(200,200,50,50,50,maze);
			while(!paint.onPath(maze))
				paint = new paintbrush(Helper.chooseRandom(0,500,50), Helper.chooseRandom(0,500,50),50,50,50,maze);
			paint.changeColor(Helper.chooseRandom(0,255,1),Helper.chooseRandom(0,255,1),Helper.chooseRandom(0,255,1));
			do fihs = new Fishy(Helper.chooseRandom(0, 500, 50), Helper.chooseRandom(0, 500, 50), 50, 50, 100);
			while (!fihs.onPath(maze));
			do shaq = new shark(Helper.chooseRandom(0, 500, 50), Helper.chooseRandom(0, 500, 50), 50, 50, 100);
			while (!shaq.onPath(maze));
			old= new int[paint.getPainted().length][paint.getPainted()[0].length];
			for(int i=0;i<paint.getPainted().length;i++){
				for(int j = 0;j<paint.getPainted()[i].length;j++){
					old[i][j]=paint.getPainted()[i][j];
				}
			}
			num = maze.paths();
			lesserc=0;
			life=5;
		}
		//step 3 -draw the bricks
		if(fwin)fihs.lose(window, count);
		if(swin)shaq.lose(window, count);
		if(fwin||swin){
			paint.setX(0);
		}
		//step 4 - GAME LOGIC
		//add logic to see if the ball hits the paddle
		//add logic to see if the ball hits the bricks
	}	

	// only edit if you would like to add more key functions
	public void keyPressed(KeyEvent e)
	{   
		
		if( e.getKeyCode()  == KeyEvent.VK_SPACE )
		{
			keys[0]=true;
			recent=0;
		}
		
		if( e.getKeyCode()  == KeyEvent.VK_LEFT )
		{
			keys[1]=true;
			recent=1;
		}
		
		if( e.getKeyCode()  == KeyEvent.VK_RIGHT )
		{
			keys[2]=true;
			recent=2;
		}
		if(e.getKeyCode() == KeyEvent.VK_UP){
			keys[3]=true;
			recent=3;
		}
		if(e.getKeyCode() == KeyEvent.VK_DOWN){
			keys[4]=true;
			recent=4;
		}
	}

	// do not edit anything from this point on!!!
	public void keyTyped(KeyEvent e)
	{
		keyPressed( e );			
	}	
			
	public void keyReleased(KeyEvent e)	{ 	}
	
	public void run()
	{
		try
		{
			while( true )
			{	
			   Thread.sleep( 10 );
			   repaint();
			}
		}
		catch( Exception e )
		{			
		}
	}
}