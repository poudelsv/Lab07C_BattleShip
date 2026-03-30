public class GameStats {
    private int missCounter;
    private int strikeCounter;
    private int totalMissCounter;
    private int totalHitCounter;

    public GameStats() {
        reset();
    }

    public void reset() {
        missCounter = 0;
        strikeCounter = 0;
        totalMissCounter = 0;
        totalHitCounter = 0;
    }

    public void recordHit() {
        totalHitCounter++;
        missCounter = 0;
    }

    public void recordMiss() {
        missCounter++;
        totalMissCounter++;

        if (missCounter == 5) {
            strikeCounter++;
            missCounter = 0;
        }
    }

    public int getMissCounter() {
        return missCounter;
    }

    public int getStrikeCounter() {
        return strikeCounter;
    }

    public int getTotalMissCounter() {
        return totalMissCounter;
    }

    public int getTotalHitCounter() {
        return totalHitCounter;
    }
}