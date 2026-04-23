/**
 * 食物的抽象類別。
 * 每種食物自己知道被吃下去時要對天竺鼠車車做什麼。
 */
public abstract class Food {
    public abstract String getName();

    /**
     * 當這個食物被某台車吃下時會發生的效果。
     * 預設沒有效果,子類別視需要覆寫。
     */
    public void applyEffect(GuineaPigCar car) {
        // 預設不做任何事
    }
}
