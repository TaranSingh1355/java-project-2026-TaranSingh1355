package game;

// This will showcase the main player
//This will be used and extended to the InputTracker class which will control the player using city's physics library
//InputTracker will help to control the player
//CollisionRules class will check any impact on this

import city.cs.engine.DynamicBody;
import city.cs.engine.World;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class PlayerTracker extends Walker {

    public PlayerTracker(World world){
        super(world);


        //image is rendered onto the player
        addImage(new BodyImage("data/student.png", 4));

        //this makes it so it can hit the player
        Shape shape = new BoxShape(0.5f, 1.0f);
        new SolidFixture(this, shape);
    }

    public void jump(float force) {
        this.applyImpulse(new Vec2(0, force));
    }



}

