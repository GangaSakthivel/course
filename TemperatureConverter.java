public class TemperatureConverter {
    public static void main(String[] args) {
        double fahranheit = 98.6;
        double celciusDouble = (fahranheit - 32) * 5.0/9.0;
        int celciusInt = (int) celciusDouble;
    }
    
}
