package persistence.data;

public enum Need {
    HEALTH("health"),
    HUNGER("hunger"),
    THIRST("thirst"),
    WALK("walk");

    private final String key;

    Need(String key) {
        this.key = key;
    }

    public String getKey() {
        return key;
    }
}
