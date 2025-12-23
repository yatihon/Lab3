package kiosk;

import drink.Drink;
import drink.CupSize;
import exceptions.InactiveTap;
import exceptions.DrinkEnded;


public interface Pressable {
    Drink press(CupSize size)
            throws InactiveTap, DrinkEnded;
}
