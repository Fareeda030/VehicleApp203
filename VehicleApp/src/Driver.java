import java.util.Scanner;
public class Driver{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("\n公交车信息");
        Vehicle Bus = new Vehicle();
        Bus.addVehicle(input);

        System.out.println("\n汽车信息");
        Vehicle Car = new Vehicle();
        Car.addVehicle(input);

        System.out.println("\n自行车信息");
        Vehicle Bike = new Vehicle();
        Bike.addVehicle(input);


        System.out.println("需要容纳的乘客数量：");
        int number = input.nextInt();

        if(number<1||number>50){
            System.out.println("所有车都不适合！");
        }
        else if (number<3) {
           System.out.println("推荐自行车！");
        } else if (number<5) {
            System.out.println("推荐汽车！");
        }
        else{
            System.out.println("推荐公共汽车！");
        }

    }


    }


