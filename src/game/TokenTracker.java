package game;

import city.cs.engine.*;


//The tokens that are collected get stored him
//Once it has been collected it should not be able to be recollected as this will cause an infinite coin glitch



public class TokenTracker extends StaticBody {
    public TokenTracker(World world, SessionTrackerState sessionTrackerState ) {
        super(world);




        // the tokens shape
        Shape shape = new CircleShape(0.5f);
        new SolidFixture(this, shape);


        //a sensor is created using the same shape of object to check if anything touches it
        Sensor sensor = new Sensor(this, shape);


        //Rule when token sensor is touched, token vanishes and token amount increases

    sensor.addSensorListener(new TokenCollisionRules(sessionTrackerState));

        // attach a visual image to the token
        this.addImage(new BodyImage("data/coin.png", 1.0f));
    }






}


