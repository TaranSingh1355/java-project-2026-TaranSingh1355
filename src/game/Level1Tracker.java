package game;
// This creates the world's playable level 1
// this will help create the floor for the game
// This woill also create the players spawn
//This will start the simulation

import city.cs.engine.*;
import org.jbox2d.common.Vec2;


public class Level1Tracker extends World {

    private final PlayerTracker playerTracker;
    private final SessionTrackerState sessionState;


    public Level1Tracker() {
        super();

        //creating the platform
        Shape groundShape = null;


        //creates a wide floor
        groundShape = new BoxShape(30f, 0.5f);


        //The ground will not move
        StaticBody ground = new StaticBody(this, groundShape);

        //The floor is set to be under the player
        ground.setPosition(new Vec2(0f, -7f));

        //It has 2 lives and 4 tokens
        sessionState = new SessionTrackerState(2, 4);


        playerTracker = new PlayerTracker(this);
        playerTracker.setPosition(new Vec2(-5, -5));
        //create 4 tokens in the level 1 world

        TokenTracker tokenA = new TokenTracker(this, sessionState);
        tokenA.setPosition(new Vec2(-6, 7.1f));

        TokenTracker tokenB = new TokenTracker(this, sessionState);
        tokenB.setPosition(new Vec2(6f, 11.1f));

        TokenTracker tokenC = new TokenTracker(this, sessionState);
        tokenC.setPosition(new Vec2(0f, 15.1f));

        TokenTracker tokenD = new TokenTracker(this, sessionState);
        tokenD.setPosition(new Vec2(8f, -5f));


        //Adding bounderies so player doesnt disappear

        // Left wall

        Shape leftWallShape = new BoxShape(0.5f, 20f);
        StaticBody leftWall = new StaticBody(this, leftWallShape);
        leftWall.setPosition(new Vec2(-12.5f, 0f));

        // right wall

        Shape rightWallShape = new BoxShape(0.5f, 20f);
        StaticBody rightWall = new StaticBody(this, rightWallShape);
        rightWall.setPosition(new Vec2(12.5f, 0f));


        // Ceiling wall

        Shape ceilingShape = new BoxShape(12f, 0.5f);
        StaticBody ceilingWall = new StaticBody(this, ceilingShape);
        ceilingWall.setPosition(new Vec2(0f, 17.5f)); // the x will be 0 and y will be near to the top so the ceiling

// create platforms to make it difficult
        Shape platformShapeA = new BoxShape(4f, 0.5f);
        StaticBody platformA = new StaticBody(this, platformShapeA);
        platformA.setPosition(new Vec2(-6f, 6f));


        Shape platformShapeB = new BoxShape(3f, 0.5f);
        StaticBody platformB = new StaticBody(this, platformShapeB);
        platformB.setPosition(new Vec2(6f, 10f));


        Shape platformShapeC = new BoxShape(2.5f, 0.5f);
        StaticBody platformC = new StaticBody(this, platformShapeC);
        platformC.setPosition(new Vec2(0f, 14f));


        // Hazard

        HazardTracker hazardA = new HazardTracker(this);
        hazardA.setPosition(new Vec2(2f, -5.6f));

        hazardA.addCollisionListener(new HazardCollidingRules(playerTracker, sessionState));


        HazardTracker hazardB = new HazardTracker(this);
        hazardB.setPosition(new Vec2(-6.8f, 7.4f));

        hazardB.addCollisionListener(new

                HazardCollidingRules(playerTracker, sessionState));
    }

    public PlayerTracker getPlayerTracker() {
        return playerTracker;
    }

    public SessionTrackerState getSessionTrackerState() {
        return sessionState;
    }


}

