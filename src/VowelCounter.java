public class VowelCounter {

    private int vowelCount;

    // constructor
    // Precondition: str.length() > 0, str is all lowercase
    public VowelCounter(String str) {
        /* TO BE IMPLEMENTED AS DESCRIBED BELOW */
        int v = 0;
        for (int i = 0; i <= str.length()-1; i++){
            String s = str.substring(i,i+1);
            if (isVowel(s)) v++;
        }
        vowelCount = v;
    }

    public int getVowelCount() {
        return vowelCount;
    }

    // Precondition: c.length() == 1
    public boolean isVowel(String c) {
        if (c.equals("a") || c.equals("e") || c.equals("i") || c.equals("o") || c.equals("u")) {
            return true;
        } else {
            return false;
        }
    }
}
