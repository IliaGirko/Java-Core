public class ServiceStation {
    public static void check(Bicycle bicycle) {
        updateTyre(bicycle);
    }

    public static void check(Car car) {
        updateTyre(car);
        car.checkEngine();
    }

    public static void check(Truck truck) {
        updateTyre(truck);
        truck.checkEngine();
        truck.checkTrailer();
    }

    public static void updateTyre(Vehicles vehicles) {
        System.out.println("Обслуживаем " + vehicles.getModelName());
        for (int i = 0; i < vehicles.getWheelsCount(); i++) {
            vehicles.updateTyre();
        }
    }
}
