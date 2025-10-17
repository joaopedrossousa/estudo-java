public class ConversorTemperatura {
    public static void main(String[] args){
        int temperaturaCelcius = 38;
        double conversaoFahrenheit = (temperaturaCelcius * 1.8) + 32;

        System.out.println(String.format("A temperatura atual em Celcius é %d°C e convertendo ela para Fahrenheit é %.2f°F", temperaturaCelcius, conversaoFahrenheit));
    }
}
