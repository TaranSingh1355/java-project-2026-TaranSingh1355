package game;

import city.cs.engine.CollisionListener;
import city.cs.engine.CollisionEvent;
import org.jbox2d.common.Vec2;


//what happens if the player collides with the hazard
public class HazardCollidingRules implements CollisionListener {


    //This references the player

    private final PlayerTracker player;


    //references the session state to update lives amount
    private final SessionTrackerState session;

    public HazardCollidingRules(PlayerTracker player, SessionTrackerState session) {
        this.player = player;
        this.session = session;
    }


    //called when a collisions happens
    @Override
    public void collide(CollisionEvent ce){

        //to see if the things hit into hazard is the player

        if (ce.getOtherBody() == player){


            //[players life goes down
            session.loseLives();


            //teleports player to spawn point
            player.setPosition(new Vec2(-5f, -5f));
        }

    }

}
