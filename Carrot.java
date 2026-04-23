/**
 * 紅蘿蔔:唯一會讓車車加速的食物。
 * 加速多少由車車自己決定(不同車種加速不同)。
 */
public class Carrot extends Food {
    @Override
    public String getName() {
        return "紅蘿蔔";
    }

    @Override
    public void applyEffect(GuineaPigCar car) {
        car.boost();
    }
}
