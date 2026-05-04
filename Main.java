import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

/**
 * Клас, що представляє літак.
 */
class Airplane {
    private String brand;
    private String model;
    private int passengerCapacity;
    private double maxRange;
    private double cruiseSpeed;

    public Airplane(String brand, String model, int passengerCapacity, double maxRange, double cruiseSpeed) {
        this.brand = brand;
        this.model = model;
        this.passengerCapacity = passengerCapacity;
        this.maxRange = maxRange;
        this.cruiseSpeed = cruiseSpeed;
    }

    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getPassengerCapacity() { return passengerCapacity; }
    public double getMaxRange() { return maxRange; }
    public double getCruiseSpeed() { return cruiseSpeed; }

    @Override
    public String toString() {
        return String.format("Airplane{brand='%s', model='%s', capacity=%d, range=%.1f, speed=%.1f}",
                brand, model, passengerCapacity, maxRange, cruiseSpeed);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Airplane airplane = (Airplane) o;
        return passengerCapacity == airplane.passengerCapacity &&
                Double.compare(airplane.maxRange, maxRange) == 0 &&
                Double.compare(airplane.cruiseSpeed, cruiseSpeed) == 0 &&
                Objects.equals(brand, airplane.brand) &&
                Objects.equals(model, airplane.model);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, model, passengerCapacity, maxRange, cruiseSpeed);
    }
}

/**
 * Головний клас для виконання завдання.
 */
public class Main {
    public static void main(String[] args) {
        // 1. Створюємо масив літаків
        Airplane[] airplanes = {
                new Airplane("Boeing", "747", 416, 13450, 912),
                new Airplane("Airbus", "A320", 180, 6100, 828),
                new Airplane("Boeing", "737", 189, 5765, 842),
                new Airplane("Airbus", "A380", 853, 15200, 903),
                new Airplane("Boeing", "777", 396, 15843, 905)
        };

        System.out.println("--- Список до сортування: ---");
        for (Airplane a : airplanes) System.out.println(a);

        // 2. Сортування
        Arrays.sort(airplanes, Comparator
                .comparing(Airplane::getBrand)
                .thenComparing(Comparator.comparing(Airplane::getMaxRange).reversed()));

        System.out.println("\n--- Список після сортування (Бренд ▲, Дальність ▼): ---");
        for (Airplane a : airplanes) System.out.println(a);

        // 3. Пошук
        Airplane target = new Airplane("Airbus", "A380", 853, 15200, 903);
        System.out.println("\n--- Шукаємо літак: " + target.getModel() + " ---");
        
        boolean found = false;
        for (Airplane a : airplanes) {
            if (a.equals(target)) {
                System.out.println("Знайдено співпадіння: " + a);
                found = true;
                break;
            }
        }
        if (!found) System.out.println("Такого літака в списку немає.");
    }
}
