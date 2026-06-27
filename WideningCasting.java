public class WideningCasting {
    public static void main(String[] args) {
        int myInt = 100;
        System.out.println("int " + myInt);

        long myLong = myInt;
        System.out.println("Long " + myLong);
        float myFloat = myInt;
        System.out.println(myFloat);

        double mydouble = myInt;
        System.out.println(mydouble);

        char myChar = 'A';
        int charToInt = myChar;
        System.out.println("char 'A' → int: " + charToInt);  // 65
        
        // byte → int (automatic)
        byte myByte = 50;
        int byteToInt = myByte;
        System.out.println("byte 50 → int: " + byteToInt); 
    }
    
}
