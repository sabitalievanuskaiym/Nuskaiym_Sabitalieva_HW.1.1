import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        1)
        String MyString;
//        2)
        final  int NUM = 5;
//        3)
        String World = "HW";
//        4)
        MyString = NUM +" "+ World;
//        5)
        System.out.println("First String - "+ MyString);
        System.out.println("Num - " + NUM);
        System.out.println("World - " + World);
        System.out.println("Final result - " + MyString);

//        6)
        if (NUM < 0) {
            System.out.println("Вы сохранили отрицательное число");
        }else if (NUM > 0){
            System.out.println("Вы сохранили положительное число");
        }else {
            System.out.println("Вы сохранили ноль");
        }

//        7)
        System.out.println("Write your name: ");

//        8)
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();

//        9)
        System.out.println("Hello "+name+"!");

        scanner.close();







    }
}