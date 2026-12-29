package equipment;

public interface Wearable {
    void putOn();
    void takeOff();
    int extraCost(int temperature);
}
