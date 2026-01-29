public class App {
    public static void main(String[] args) {

        int firstThreshold = 10_000;
        int secondThreshold = 25_000;
        int income = 30_000;

        double taxRate;


        if (income < firstThreshold) {
            taxRate = 2.5;
        } else if (income < secondThreshold) {
            taxRate = 5.0;
        } else {
            taxRate = 6.7;
        }


        double taxAmount = income * (taxRate / 100);


        System.out.printf("При доході %d грн ваша ставка: %.2f%%%n", income, taxRate);
        System.out.printf("Сума податку до сплати: %.2f грн", taxAmount);
    }
}
