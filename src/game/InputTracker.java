package game;

import city.cs.engine.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

//This will use the input from the keyboard to navigate the player
//Seperate class made for input to help me make the game more logical and easier to create
public class InputTracker implements KeyListener {


    //it helps point to the player so it can be controlled3
    private PlayerTracker player;



    //references to the session state to stop player movement when players dead
    private SessionTrackerState trackerState;

private static final float MOVE_SPEED=5;
private static final float JUMP_FORCE=3f;

    // this is a constructor and the class below controls it
    public InputTracker(PlayerTracker player, SessionTrackerState trackerState) {
        this.player = player;
        this.trackerState = trackerState;
    }





    //movements happens when a specific key is pressed

    @Override
    public void keyPressed(KeyEvent ke) {
        //all movement is stopped when level is finished ot the player has no lives
        if (trackerState.hasNoLivesLeft() || trackerState.isTheLevelFinished()) {
            player.stopWalking();
            return;
        }

        //key gets stored
        int key = ke.getKeyCode();

        //when letter A is pressed then player moves - the vk is a virtual key

        if (key==KeyEvent.VK_A) {
            player.startWalking(-MOVE_SPEED);

        }




        //when letter D is pressed then player moves right -
        if (key==KeyEvent.VK_D) {
            player.startWalking(MOVE_SPEED);

        }

        //when letter W is pressed then player jumps -
        if (key==KeyEvent.VK_W || key==KeyEvent.VK_SPACE){
            player.jump(JUMP_FORCE);

    }

    }

    //when the key has stopped being pressed then movement does

    @Override
    public void keyReleased(KeyEvent ke) {



            //Stops all movement when levels finished or players dead
            if (trackerState.hasNoLivesLeft() || trackerState.isTheLevelFinished()) {

                //Stops player from moving
                player.stopWalking();
                return;
            }
        int key = ke.getKeyCode();

        if (key == KeyEvent.VK_A || key == KeyEvent.VK_D) {

            player.stopWalking();
        }



        }


        //this allows the class to compile correctly
        @Override
        public void keyTyped(KeyEvent ke) {}
    }