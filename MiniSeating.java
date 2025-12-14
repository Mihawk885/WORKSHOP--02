
public class MiniSeating {
    public static void main(String[] args) {

        // Create 2x3 seating array
        String[][] seats = {
            {"Aryan", "Nabin", "Sita"},  // Row 0 with names
            {null, null, null}            // Row 1 empty
        };

        System.out.println("Seating Chart:");

        for (int i = 0; i < seats.length; i++) {
            System.out.print("Row " + (i + 1) + ": ");
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j] == null || seats[i][j].isEmpty()) {
                    System.out.print("[empty] ");
                } else {
                    System.out.print(seats[i][j] + " ");
                }
            }
            System.out.println(); // new line for next row
        }
    }
}
