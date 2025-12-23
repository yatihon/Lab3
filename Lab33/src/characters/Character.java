package characters;

import drink.Drink;
import kiosk.Kiosk;
import java.util.Objects;

public abstract class Character {

    protected String name;
    protected int zhazhda;

    protected Character(String name, int zhazhda) {
        this.name = name;
        this.zhazhda = zhazhda;
    }

    public void podhod(Kiosk kiosk) {
        System.out.println(name + " подошел к киоску с газировкой.");
    }

    public boolean Thirsty() {
        return zhazhda > 0;
    }

    public abstract void drink(Drink drink);

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Character c)) return false;
        return Objects.equals(name, c.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return name + " (жажда: " + zhazhda + ")";
    }

}
