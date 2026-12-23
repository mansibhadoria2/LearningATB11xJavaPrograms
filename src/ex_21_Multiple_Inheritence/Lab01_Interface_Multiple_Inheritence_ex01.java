package ex_21_Multiple_Inheritence;

public class Lab01_Interface_Multiple_Inheritence_ex01 {
    public static void main(String[] args) {
        Car c1= new Car();
        c1.Drive();
    }
}

interface Engine{
    void startEngine();
    void stopEngine();
}

interface Brakes{
    void applyBrakes();
        }

        class Car implements  Engine, Brakes{

            @Override
            public void applyBrakes() {
                System.out.println("Brakes applied");
            }

            @Override
            public void startEngine() {
                System.out.println("Engine Started");
            }

            @Override
            public void stopEngine() {
                System.out.println("Engine Stopped..!");
            }

            void Drive(){
                startEngine();
                System.out.println("Driver Drives the Car.");
                applyBrakes();
                stopEngine();
            }
        }