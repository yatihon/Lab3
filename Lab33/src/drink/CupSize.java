package drink;

public enum CupSize {

    SMALL(250),
    MEDIUM(350),
    LARGE(500),
    XL(800);

    private final int volume;

    CupSize(int volume) {
        this.volume = volume;
    }

    public int getVolume() {
        return volume;
    }

    public static CupSize fromNum(int number) {
        return switch (number) {
            case 1 -> SMALL;
            case 2 -> MEDIUM;
            case 3 -> LARGE;
            case 4 -> XL;
            default -> throw new IllegalArgumentException();
        };
    }


}