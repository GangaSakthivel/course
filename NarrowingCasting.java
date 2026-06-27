public class NarrowingCasting {
    public static void main(String[] args) {
        double myDouble = 23.5733;
        int myInt = (int) myDouble;
        System.out.println(myInt);
        //decimal loss

        float myFloat = (float) myDouble;
        System.out.println(myFloat);
    }
}
