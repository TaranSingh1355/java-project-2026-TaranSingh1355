
//can be referenced to if all in same package
package game;


import city.cs.engine.*;



public class TokenCollisionRules implements SensorListener{




    private SessionTrackerState state;


    public TokenCollisionRules(SessionTrackerState sessionState) {
        this.state = sessionState;


    }
          @Override

          public void beginContact(SensorEvent se){
        if (se.getContactBody() instanceof PlayerTracker) {
            state.collectedTokenAmount();
            se.getSensor().getBody().destroy();
        }
    }


    @Override
    public void endContact(SensorEvent se){

    }
}
