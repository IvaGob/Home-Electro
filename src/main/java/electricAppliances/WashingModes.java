package electricAppliances;

public enum WashingModes {
    fastClean("швидке прання"),
    superFastClean("супер швидке прання"),
    wool("вовна"),
    superEcoWash("super eco wash"),
    bubbleSoak("bubble soak"),
    ecoDrumClean("eco drum clean");
    private String title;

    WashingModes(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return title;
    }
}
