public class ScoreEntry {

    String name;
    int rounds;

    public ScoreEntry(String name, int rounds) {
        this.name = name;
        this.rounds = rounds;
    }
    
    public String getName() {
        return name;
    }

    public int getScore() {
        return rounds;
    }    
}