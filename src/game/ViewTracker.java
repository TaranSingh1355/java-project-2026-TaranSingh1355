package game;


import city.cs.engine.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

//This will use the paintForeground to alter lives and token score
//This will render the HUD
//Values are read from SessionTrackerState so the lives will also update in real time whilst playing


//This will show the information on the actual screen
public class ViewTracker extends UserView {
    private Image background;


    private final SessionTrackerState trackerState;


    //This involves receiving the size of the world and
    public ViewTracker(Level1Tracker world , int width, int height, SessionTrackerState trackerState) {

       //this initialises the view for the world
        super(world, width, height);


        //stores tracker state so it can be used later
        this.trackerState = trackerState;




        //get the background image for level
        //the background forest image
        this.background = new ImageIcon("data/backgroundColorForest.png").getImage();
    }
    @Override
    protected void paintBackground(Graphics2D g2D){
        g2D.drawImage(background, 0,0, getWidth(), getHeight(), this);
    }

    //Used from UserView
    //This is a drawing tool which will appear at the top of the world
    @Override
protected void paintForeground(Graphics2D gr){


        //text colour is black
        gr.setColor(Color.black);


        //font style and size
        gr.setFont(new Font("Arial", Font.BOLD, 20));


        //shows number of lives
        gr.drawString("Lives "+ trackerState.getCurrentLives(), 15, 35);


        //shows number of tokens collected
        gr.drawString("Tokens " + trackerState.getTokensCollected() + "/" + trackerState.getFinalAmountTokens(), 15, 55);







        //Message that will appear on screen

        if (trackerState.isTheLevelFinished()){
            gr.drawString("Level finished", 200, 300);
            gr.setFont((new Font("Arial", Font.BOLD, 70)));

        } else if (trackerState.hasNoLivesLeft()){
        gr.drawString("No lives left", 200, 300);
            gr.setFont((new Font("Arial", Font.BOLD, 70)));}
    }


}
