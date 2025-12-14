public class MiniKitab {
    public static void main(String[] args) {

        String[] categories = {"Fiction", "Nepali"};
        String[][] titles = {{"Asahamati"}, {"Muna Madan"}};
        double[][] prices = {{750.0}, {500.0}};

        double total = 0;

        for (int i = 0; i < categories.length; i++) {
            System.out.println("Category: " + categories[i]);
            System.out.println("Title: " + titles[i][0]);
            System.out.printf("Price: %.2f%n", prices[i][0]);
            total += prices[i][0];
            System.out.println();
        }

        System.out.printf("Total Value: %.2f%n", total);
    }
}
