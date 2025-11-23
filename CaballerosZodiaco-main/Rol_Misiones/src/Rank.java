public enum Rank {
    Bronce("Bronce"), Plata("Plata"), Oro("Oro");

    private final String display;

    Rank(String display) {
        this.display = display;
    }

    @Override
    public String toString() {
        return display;
    }
}
