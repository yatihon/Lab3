package characters;

import drink.Drink;
import java.util.Random;

public class Pestrenkiy extends Character {

    public Pestrenkiy() {
        super("Пестренький", new Random().nextInt(400) + 100);
        System.out.println(name + " чувствует жажду. Уровень жажды: " + zhazhda);
    }

    @Override
    public void drink(Drink drink) {
        zhazhda = Math.max(0, zhazhda - drink.getVolume());
        System.out.println(name + " с кайфом выпил " + drink);
        System.out.println("Жажда у Пестренького уменьшилась. Уровень жажды: " + zhazhda);
    }

}
