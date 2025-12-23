package kiosk;

import drink.*;
import exceptions.*;
import java.util.Objects;
import java.util.Random;

public class Tap implements Pressable {

    private final DrinkType type;
    private boolean active;

    public Tap(DrinkType type, boolean active) {
        this.type = type;
        this.active = active;
    }

    public DrinkType getType() {
        return type;
    }

    public boolean isActive() {
        return active;
    }

    @Override
    public Drink press(CupSize size)
        throws InactiveTap, DrinkEnded {

        if (!active) {
            throw new InactiveTap(type);
        }

        if (new Random().nextInt(10) == 0) {
            active = false;
            throw new DrinkEnded(type);
        }

        System.out.println("Выбрана кнопка " + type.getDisplayName());
        System.out.println("Выдан стакан объемом " + size.getVolume() + " мл");
        return new Drink(type, size);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Tap tap)) return false;
        return type == tap.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(type);
    }

    @Override
    public String toString() {
        return type.getDisplayName() + (active ? "" : " (нет напитка)");
    }

}
