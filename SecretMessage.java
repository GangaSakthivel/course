public class SecretMessage {
    public static void main(String[] args) {
        int[] asciiValues = {72, 101, 108, 108, 111};
        // char char1 = (char) asciiValues[0];
        // char char2 = (char) asciiValues[1];  // 101 → 'e'
        // char char3 = (char) asciiValues[2];  // 108 → 'l'
        // char char4 = (char) asciiValues[3];  // 108 → 'l'
        // char char5 = (char) asciiValues[4]; 

        // System.out.print(char1);
        // System.out.print(char2);
        // System.out.print(char3);
        // System.out.print(char4);
        // System.out.print(char5);


        for(int i = 0; i < asciiValues.length; i++){
            char letter = (char) asciiValues[i];
            System.out.print(letter);
        }
        System.out.println();
    }
    
}
