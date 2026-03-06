public class WeatherTask implements Runnable {

    private String city;

    public WeatherTask(String city) {
        this.city = city;
    }

    @Override
    public void run() {
        try {
            System.out.println("Fetching weather for " + city);
            Thread.sleep(2000); // simulate API delay
            System.out.println("Weather fetched for " + city);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
