package game;

import city.cs.engine.StaticBody;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;


//This will be the different obstacles the player must dodge
//If the player hits into the hazard, a life will be lost
//CollisionRules will help apply the lives lost and update the result of this to the SessionTrackerState




public class HazardTracker extends StaticBody {


    private static final BodyImage Zombie= new BodyImage("data/zombie.png", 2.6f);
    public HazardTracker(World world) {

//this gets x2 so it would be 2.4 in height..
        super(world, new BoxShape(0.6f, 1.3f));



        //stored in a variable so I can call img

        //this makes the zombie sit on the platform
        AttachedImage img = addImage(Zombie);



        img.setOffset(new Vec2(-0.15f, 0.0f));
    }


}