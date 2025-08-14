package проекти_відео;
import java.util.Scanner;
class java3 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Напишіть цифру:");
        int user = scan.nextInt();
        char sym = 't';
        if (user == 5 || sym=='t') {
            System.out.println("Цифра це 5");
            boolean isHappy = false;
            if (isHappy == false)
                System.out.println("pon");
        } else if (user == 60)
            System.out.println("Цифра це 60");
        else if (user == 70)
            System.out.println("Цифра це 70");
        else if (user == 80)
            System.out.println("Цифра це 80");
        else if (user >100)
            System.out.println("Цифра більша 100");
        else
            System.out.println("Number is undefined");




    }
}