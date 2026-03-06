import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;


public class WeatherApp extends JFrame {

    private DefaultTableModel model;
    private JTable table;
    private JLabel timeLabel;

    private final String API_KEY = "YOUR_API_KEY";

    private final String[] cities = {
            "Kathmandu",
            "Pokhara",
            "Biratnagar",
            "Nepalgunj",
            "Dhangadhi"
    };

    public WeatherApp() {
        setTitle("Multi-threaded Weather Data Collector");
        setSize(700, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JButton fetchBtn = new JButton("Fetch Weather");

        model = new DefaultTableModel();
        model.addColumn("City");
        model.addColumn("Temperature (°C)");
        model.addColumn("Humidity (%)");
        model.addColumn("Pressure (hPa)");

        table = new JTable(model);
        timeLabel = new JLabel("Execution Time: ");

        fetchBtn.addActionListener(e -> fetchParallel());

        add(fetchBtn, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(timeLabel, BorderLayout.SOUTH);

        setVisible(true);
    }

    // 🔹 Multithreaded Version
    private void fetchParallel() {

        model.setRowCount(0);
        long start = System.currentTimeMillis();

        for (String city : cities) {
            new Thread(() -> fetchWeather(city)).start();
        }

        long end = System.currentTimeMillis();
        timeLabel.setText("Parallel Execution Time: " + (end - start) + " ms");
    }

    private void fetchWeather(String city) {
        try {
            String urlString =
                    "https://api.openweathermap.org/data/2.5/weather?q="
                            + city + "&appid=" + API_KEY + "&units=metric";

            URL url = new URL(urlString);
            HttpURLConnection conn =
                    (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("GET");

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(conn.getInputStream()));

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

           

            String data = response.toString();

String temp = data.split("\"temp\":")[1].split(",")[0];
String humidity = data.split("\"humidity\":")[1].split(",")[0];
String pressure = data.split("\"pressure\":")[1].split("}")[0];

SwingUtilities.invokeLater(() ->
        model.addRow(new Object[]{
                city,
                Double.parseDouble(temp),
                Integer.parseInt(humidity),
                Integer.parseInt(pressure)
        })
);

            // Thread-safe GUI update
            SwingUtilities.invokeLater(() ->
                    model.addRow(new Object[]{city, temp, humidity, pressure})
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new WeatherApp();
    }
}