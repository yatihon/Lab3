package kiosk;

import drink.DrinkType;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Kiosk {

    private final List<Tap> taps = new ArrayList<>();

    public Kiosk() {
        DrinkType[] types = DrinkType.values();
        int inactiveIndex = new Random().nextInt(types.length);

        for (int i = 0; i < types.length; i++) {
            taps.add(new Tap(types[i], i != inactiveIndex));
        }
    }

    public Tap gTap(int number) {
        return taps.get(number - 1);
    }

    public void showButtons() {
        System.out.println("Кнопки на киоске:");
        for (int i = 0; i < taps.size(); i++) {
            System.out.println((i + 1) + ". " + taps.get(i));
        }
    }

    public void returnCup() {
        System.out.println("Стакан опустился обратно в киоск.");
    }

}
