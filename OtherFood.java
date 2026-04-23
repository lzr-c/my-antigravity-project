/**
 * 其他食物:沒特殊效果,純粹佔肚子空間,會隨棒賽排出。
 */
public class OtherFood extends Food {
    private final String name;

    public OtherFood(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }
}
