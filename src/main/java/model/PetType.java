package model;

public enum PetType {
    CAT("cat"),
    HORSE("horse"),
    OWL("owl");

    private final String type;

    PetType(String type) {
        this.type = type;
    }

    public String getType() {return type;}
}
