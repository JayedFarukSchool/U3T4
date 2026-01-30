public class NumberStringGenerator {

    private String numberString = "";
    private int bigNumCount;

    // constructor
    // Precondition: numberCount > 0
    public NumberStringGenerator(int numberCount) {
        for (int i = 0; i < numberCount; i++) {
            int n = generateRandomNumber();
            numberString += n + "_";
            if (n >= 50) bigNumCount++;
        }
    }

    public String getNumberString() {
        return numberString;
    }

    public int getBigNumCount() {
        return bigNumCount;
    }

    // helper method that returns a random number
    // between 0 and 99
    public int generateRandomNumber() {
        return (int) (Math.random() * 100);
    }
}
