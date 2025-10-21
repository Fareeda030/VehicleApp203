
import java.util.Scanner;

public class Vehicle {
    String Make;
    String Model;
    int NumberOfWheels;
    int NumberOfPassagers;
    private Object input;

    public Vehicle() {
        Make = "BYD";
        Model = "PLUS";
        NumberOfWheels = 4;
        NumberOfPassagers = 4;
    }

    public Vehicle(String make,String model,int wheels,int passengers){
        Make = make;
        Model = model;
        NumberOfWheels = wheels;
        NumberOfPassagers = passengers;
    }
    
    public Vehicle addVehicle(Scanner input){
        System.out.println("品牌：");
        String make = input.nextLine();
        System.out.println("型号：");
        String model = input.nextLine();
        System.out.println("车轮数量：");
        int wheels = input.nextInt();
        System.out.println("乘客数量：");
        int passengers = input.nextInt();
        input.nextLine();
        Vehicle vehicle;
        return vehicle= new Vehicle(make,model,wheels,passengers);
    }
    

}
