package game;

import city.cs.engine.*;


//The tokens that are collected get stored him
//Once it has been collected it should not be able to be recollected as this will cause an infinite coin glitch



public class TokenTracker extends StaticBody {
    public TokenTracker(World world) {
        super(world);

        Shape shape = new CircleShape(0.5f);
        new SolidFixture(this, shape);
    }
}


