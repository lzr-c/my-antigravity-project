/**
 * 救護車:初速度 11,吃紅蘿蔔 +2。
 */
public class Ambulance extends GuineaPigCar {
    public Ambulance(String name) {
        super(name);
    }

    @Override
    protected double getInitialSpeed() {
        return 11;
    }

    @Override
    protected double getCarrotBoost() {
        return 2;
    }
}
