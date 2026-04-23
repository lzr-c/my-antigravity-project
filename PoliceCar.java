/**
 * 警車:初速度 14,吃紅蘿蔔 +5。
 */
public class PoliceCar extends GuineaPigCar {
    public PoliceCar(String name) {
        super(name);
    }

    @Override
    protected double getInitialSpeed() {
        return 14;
    }

    @Override
    protected double getCarrotBoost() {
        return 5;
    }
}
