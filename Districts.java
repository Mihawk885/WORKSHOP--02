import java.util.Scanner;

public class Districts {
    public static void main(String[] args) {

        String[] name = {"Morang", "Kathmandu", "Kaski", "Sindhuli"};

        System.out.println("District name:");
        for (int i = 0; i < name.length; i++) {
            System.out.println((i + 1) + ". " + name[i]);
        }

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of districts: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] newname = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter district " + (i + 1) + ": ");
            newname[i] = sc.nextLine();
        }

        System.out.println("Updated Districts:");
        for (int i = 0; i < n; i++) {
            System.out.println((i + 1) + ". " + newname[i]);
        }
    }
}
