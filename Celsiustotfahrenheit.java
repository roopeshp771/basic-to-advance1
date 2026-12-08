import java.util.Scanner;
public class Celsiustotfahrenheit {
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        int celsius = obj.nextInt();
        double f = 9.0/5.0;
        double fahrenheit = (celsius * f)+32;
        System.out.println(fahrenheit);
    }
}
