public class Star {
    private String actorName;
    private String characterName;

    public Star(String actorName, String characterName) {
        this.actorName = actorName;
        this.characterName = characterName;
    }

    public String toString() {
        return actorName + " as " + characterName;
    }
}