import java.util.ArrayList;
import java.util.List;

/**
 * 天竺鼠車車:既是天竺鼠(會吃),也是車車(會移動)。
 * 具體車種(警車、救護車、垃圾車)繼承這個類別。
 */
public abstract class GuineaPigCar implements GuineaPig, Car {
    protected final String name;
    protected double speed;
    protected double position;
    protected final List<Food> stomach;

    public GuineaPigCar(String name) {
        this.name = name;
        this.speed = getInitialSpeed();
        this.position = 0;
        this.stomach = new ArrayList<>();
    }

    // 子類別必須提供:初速度、吃紅蘿蔔的加速量
    protected abstract double getInitialSpeed();
    protected abstract double getCarrotBoost();

    @Override
    public void eat(Food food) {
        stomach.add(food);
        food.applyEffect(this);  // 讓食物自己決定要做什麼 (多型)

        // 肚子超過 5 個(不含)馬上棒賽
        if (stomach.size() > 5) {
            poop();
        }
    }

    /**
     * 給 Carrot 呼叫:速度加上該車種對應的加速量。
     * 設為 package-private(沒有修飾詞),讓同 package 的 Food 子類別呼叫,
     * 但不希望外部任意呼叫(比賽邏輯不該直接叫車車加速)。
     */
    void boost() {
        this.speed += getCarrotBoost();
    }

    /**
     * 棒賽:清空肚子、速度歸初始值。
     * protected 讓子類別可用,但外界不能直接呼叫。
     */
    protected void poop() {
        System.out.printf("  >> %s 棒賽了!速度回到 %.1f%n", name, getInitialSpeed());
        stomach.clear();
        speed = getInitialSpeed();
    }

    @Override
    public void move(double deltaTime) {
        position += speed * deltaTime;
    }

    @Override
    public double getPosition() {
        return position;
    }

    public String getName() {
        return name;
    }

    public double getSpeed() {
        return speed;
    }

    public int getStomachSize() {
        return stomach.size();
    }
}
