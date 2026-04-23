/**
 * 生菜:給領先的車吃的,本身沒特殊效果,
 * 但會佔一個肚子的空間,可能間接觸發棒賽。
 */
public class Lettuce extends Food {
    @Override
    public String getName() {
        return "生菜";
    }
    // 不覆寫 applyEffect,採用 Food 的預設(什麼都不做)
}
