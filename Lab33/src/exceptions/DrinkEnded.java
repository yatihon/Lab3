package exceptions;

import drink.DrinkType;

public class DrinkEnded extends Exception {
    private final DrinkType type;

    public DrinkEnded(DrinkType type) {
        this.type = type;
    }

    @Override
    public String getMessage() {
        return "Напиток " + type.getDisplayName() + " закончился";
    }
}

