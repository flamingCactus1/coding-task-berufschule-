package persistence.data;

public enum AnimalType {
    CAT("cat"),
    HORSE("horse"),
    OWL("owl");

    private final String type;

    AnimalType(String type) {
        this.type = type;
    }

    public String getType() {return type;}
}
