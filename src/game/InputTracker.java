package game;

import city.cs.engine.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

//This will use the input from the keyboard to navigate the player
//Seperate class made for input to help me make the game more logical and easier to create
public class InputTracker implements KeyListener {


    //it helps point to the player so it can be controlled3
    private PlayerTracker player;

private static final float MOVE_SPEED=5;
private static final float JUMP_FORCE=10;

    // this is a constructor and the class below controls it
    public InputTracker(PlayerTracker player) {
        this.player = player;
    }


    //movements happens when a specific key is pressed

    @Override
    public void keyPressed(KeyEvent ke) {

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


        int key = ke.getKeyCode();


        if (key == KeyEvent.VK_A || key == KeyEvent.VK_D) {

            player.stopWalking();

        }
    }

    @Override
    public void keyTyped(KeyEvent ke) {
    }


}
