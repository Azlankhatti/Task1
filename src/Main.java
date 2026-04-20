interface Engine {
    void startEngine();
}

interface MusicSystem {
    void playMusic();
}

abstract class Vehicle {

    String brand;

    Vehicle(String brand) {
        this.brand = brand;
    }

    void displayBrand() {
        System.out.println("Brand: " + brand);
    }

    abstract void drive();
}

class Car extends Vehicle implements Engine, MusicSystem {

    Car(String brand) {
        super(brand);
    }

    @Override
    void drive() {
        System.out.println("Car is driving...");
    }

    @Override
    public void startEngine() {
        System.out.println("Engine started.");
    }

    @Override
    public void playMusic() {
        System.out.println("Playing music...");
    }
}

public class Main {

    public static void main(String[] args) {

        Car car = new Car("Toyota");

        car.displayBrand();
        car.startEngine();
        car.playMusic();
        car.drive();
    }
}