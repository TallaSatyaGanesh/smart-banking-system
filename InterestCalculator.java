public class InterestCalculator {
    public static double calculateAnnualInterest(double balance, double ratePercent) {
        if (balance <= 0 || ratePercent <= 0) return 0.0;
        return balance * (ratePercent / 100.0);
    }
}
