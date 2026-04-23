import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<GuineaPigCar> cars = Arrays.asList(
                new PoliceCar("阿啵"),
                new Ambulance("馬鈴薯"),
                new GarbageTruck("西瓜")
        );

        Race race = new Race(cars);
        race.start();
    }
}
