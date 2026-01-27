package game;

// This will showcase the main player
//This will be used and extended to the InputTracker class which will control the player using city's physics library
//InputTracker will help to control the player
//CollisionRules class will check any impact on this

import city.cs.engine.DynamicBody;
import city.cs.engine.World;

public class PlayerTracker extends DynamicBody {

    public PlayerTracker(World world){
        super(world);
    }
}
