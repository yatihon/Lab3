import java.util.Scanner;
import kiosk.Kiosk;
import characters.Pestrenkiy;
import drink.CupSize;
import exceptions.*;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Kiosk kiosk = new Kiosk();
        Pestrenkiy pestrenkiy = new Pestrenkiy();

        pestrenkiy.podhod(kiosk);

        if (!pestrenkiy.Thirsty()) {
            System.out.println("Пестренький решил, что не хочет пить. Он прошел мимо киоска.");
        }

        int attempt = 0;

        while (pestrenkiy.Thirsty() && attempt < 2) {
            kiosk.showButtons();

            System.out.println("Выберите кран (1-4) или нажмите 0, чтобы уйти: ");
            int choice = scanner.nextInt();

            if (choice == 0) {
                System.out.println("Пестренький решил уйти.");
                return;
            }

            try {
                System.out.println("Выберите размер стакана:");
                System.out.println("1 - маленький (250 мл)");
                System.out.println("2 - средний (350 мл)");
                System.out.println("3 - большой (500 мл)");
                System.out.println("4 - очень-очень большой (800 мл)");

                int sizeChoice = scanner.nextInt();
                CupSize size = CupSize.fromNum(sizeChoice);

                pestrenkiy.drink(kiosk.gTap(choice).press(size));

                kiosk.returnCup();
                attempt++;

                if (pestrenkiy.Thirsty() && attempt < 2) {
                    System.out.println("Пестренький все еще хочет пить. Он может выпить еще.");
                }

            } catch (InactiveTap | DrinkEnded e) {
                System.out.println(e.getMessage());
                System.out.println("Попробуйте другой кран, либо уходите.");
            } catch (IllegalArgumentException e) {
                System.out.println("Некорректный ввод.");

            }

            if (!pestrenkiy.Thirsty()) {
                System.out.println("Пестренький утолил жажду. Теперь он доволен");
            }
        }
    }
}