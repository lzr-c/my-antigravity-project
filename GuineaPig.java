/**
 * 天竺鼠的能力:會吃東西。
 * 棒賽是內部行為,不放在介面(由 eat() 自動觸發)。
 */
public interface GuineaPig {
    void eat(Food food);
}
