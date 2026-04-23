/**
 * 車車的能力:會移動,有位置。
 * 速度是內部實作細節,不放在介面。
 */
public interface Car {
    void move(double deltaTime);
    double getPosition();
}
