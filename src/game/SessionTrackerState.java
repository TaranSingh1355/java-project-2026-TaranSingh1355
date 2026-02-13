package game;

//This will track the number of tokens that will be collected in the game and the live.
//This will also show the total of coins collected on the level
//This class will extend to other classes like CollisionRules and ViewTracker
//CollisionRules updates the SessionTrackerState
//ViewTracker will display this

public class SessionTrackerState {

    private int tokensCollected;
    private int currentLives;

    //amount of tokens that the player can get in the level
    private int finalAmountTokens;

    //this will run when the game starts
    // it will show the starting lives count and the amount of tokens in the level
    public SessionTrackerState(int startLiveCount, int finalAmountTokens) {


        // This sets the starting values
        //lives will reset to starting value
        //final amount of tokens will be a fixed amount
        // tokens collected is set to 0
        this.currentLives = startLiveCount;
        this.finalAmountTokens = finalAmountTokens;
        this.tokensCollected = 0;
    }


    //public so any other class can read the lives amount
    public int getCurrentLives() {
        return currentLives;
    }

    //When player does not avoid hazard then a life is lost
    public void loseLives() {
        if (currentLives > 0) {
            currentLives--;
        }

    }

    //This returns the amount of tokens collected
    public int getTokensCollected() {
        return tokensCollected;

    }

    //amount of token increases
    public void collectedTokenAmount() {
        tokensCollected++;
    }


    // this gets the final amount of tokens collected
    public int getFinalAmountTokens() {
        return finalAmountTokens;

    }


    public boolean isTheLevelFinished() {
        return tokensCollected >= finalAmountTokens;
    }


    public boolean hasNoLivesLeft() {
        return currentLives <= 0;
    }
}




