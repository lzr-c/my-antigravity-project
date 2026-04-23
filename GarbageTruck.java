/**
 * 垃圾車:初速度 8,吃紅蘿蔔 +4。
 */
public class GarbageTruck extends GuineaPigCar {
    public GarbageTruck(String name) {
        super(name);
    }

    @Override
    protected double getInitialSpeed() {
        return 8;
    }

    @Override
    protected double getCarrotBoost() {
        return 4;
    }
}
