package drink;

import java.util.Objects;

public class Drink {

    private final DrinkType type;
    private final CupSize size;

    public Drink(DrinkType type, CupSize size) {
        this.type = type;
        this.size = size;
    }

    public int getVolume() {
        return size.getVolume();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Drink d)) return false;
        return type == d.type && size == d.size;
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, size);
    }

    @Override
    public String toString() {
        return type.getDisplayName() + " (" + size.getVolume() + " мл)";
    }


}
