package game;

import city.cs.engine.StaticBody;
import city.cs.engine.*;



//This will be the different obstacles the player must dodge
//If the player hits into the hazard, a life will be lost
//CollisionRules will help apply the lives lost and update the result of this to the SessionTrackerState




public class HazardTracker extends StaticBody {


    private static final BodyImage Zombie = new BodyImage("data/zombie.png");
    public HazardTracker(World world) {


        super(world, new BoxShape(2f, 0.4f));


        //Puts the image of zombie onto the hazard
        addImage(Zombie);
    }


}