import java.util.Comparator;
import java.util.List;

/**
 * 比賽:管理賽道、時間推進、餵食、判斷冠軍。
 */
public class Race {
    private static final double TRACK_LENGTH = 4000;
    private final List<GuineaPigCar> cars;
    private int currentTime;

    public Race(List<GuineaPigCar> cars) {
        this.cars = cars;
    }

    public GuineaPigCar start() {
        System.out.println("=== 跑跑天竺鼠車車大賽開始! ===");
        printStatus();
        currentTime = 0;

        while (true) {
            currentTime++;

            // 每台車前進 1 秒
            for (GuineaPigCar car : cars) {
                car.move(1);
            }

            // 檢查是否有車抵達終點
            GuineaPigCar winner = checkWinner();
            if (winner != null) {
                System.out.printf("%n=== [t=%d] 冠軍是 %s!位置 %.2f ===%n",
                        currentTime, winner.getName(), winner.getPosition());
                return winner;
            }

            // 每 10 秒餵食
            if (currentTime % 10 == 0) {
                System.out.printf("%n[t=%d] 餵食時間!%n", currentTime);
                feedCars();
                printStatus();
            }
        }
    }

    /**
     * 檢查誰已經抵達終點。如果有多台同時到,取位置最前面那台。
     */
    private GuineaPigCar checkWinner() {
        GuineaPigCar winner = null;
        double maxPos = -1;
        for (GuineaPigCar car : cars) {
            if (car.getPosition() >= TRACK_LENGTH && car.getPosition() > maxPos) {
                winner = car;
                maxPos = car.getPosition();
            }
        }
        return winner;
    }

    private void feedCars() {
        GuineaPigCar leader = cars.stream()
                .max(Comparator.comparingDouble(GuineaPigCar::getPosition))
                .orElseThrow();
        GuineaPigCar laggard = cars.stream()
                .min(Comparator.comparingDouble(GuineaPigCar::getPosition))
                .orElseThrow();

        System.out.printf("  領先的 %s 吃生菜%n", leader.getName());
        leader.eat(new Lettuce());

        System.out.printf("  落後的 %s 吃紅蘿蔔%n", laggard.getName());
        laggard.eat(new Carrot());
    }

    private void printStatus() {
        for (GuineaPigCar car : cars) {
            System.out.printf("  %s: 位置=%.2f  速度=%.1f  肚子=%d%n",
                    car.getName(), car.getPosition(), car.getSpeed(), car.getStomachSize());
        }
    }
}
