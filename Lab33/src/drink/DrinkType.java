package drink;

public enum DrinkType {
    CHERRY("Соблазнительная вишня"),
    BARBARIS("Яркий барбарис"),
    TARHOON("Арктический тархун"),
    DUSHESS("Дикий дюшес");

    private final String displayName;

    DrinkType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

}