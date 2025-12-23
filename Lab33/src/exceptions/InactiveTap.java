package exceptions;

import drink.DrinkType;

public class InactiveTap extends Exception {

    private final DrinkType type;

    public InactiveTap(DrinkType type) {
        this.type = type;
    }

    @Override
    public String getMessage() {
        return "Кран с напитком " + type.getDisplayName() + " неактивен";
    }
}
