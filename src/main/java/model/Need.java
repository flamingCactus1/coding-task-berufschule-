package model;

public enum Need {
    FOOD("food"),
    DRINK("drink"),
    OUTDOOR("outdoor"),
    HEART("heart");

    private final String key;

    Need(String key) {
        this.key = key;
    }

    public String getKey() {
        return key;
    }
}
