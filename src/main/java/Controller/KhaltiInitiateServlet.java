package Controller;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "KhaltiInitiateServlet", urlPatterns = {"/KhaltiInitiateServlet"})
public class KhaltiInitiateServlet extends HttpServlet {

    // ✅ ADD THIS METHOD (nothing else changed)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String khaltiUrl = "https://dev.khalti.com/api/v2/epayment/initiate/";
        String secretKey = "live_secret_key_68791341fdd94846a146f0457ff7b455";

        String jsonInputString
                = "{"
                + "\"return_url\":\"http://localhost:8081/ServeletProject/View/menu.jsp\","
                + "\"website_url\":\"https://example.com/\","
                + "\"amount\":1000,"
                + "\"purchase_order_id\":\"Order01\","
                + "\"purchase_order_name\":\"test\","
                + "\"customer_info\":{"
                + "\"name\":\"Test Bahadur\","
                + "\"email\":\"test@khalti.com\","
                + "\"phone\":\"9800000001\""
                + "}"
                + "}";

        URL url = new URL(khaltiUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("POST");
        conn.setRequestProperty("Authorization", "key " + secretKey);
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        try (OutputStream os = conn.getOutputStream()) {
            os.write(jsonInputString.getBytes("UTF-8"));
        }

        // Read response
        StringBuilder result = new StringBuilder();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(conn.getInputStream(), "UTF-8"))) {

            String line;
            while ((line = br.readLine()) != null) {
                result.append(line);
            }
        }

// ✅ ADD THIS CODE HERE
        String responseStr = result.toString();

// extract payment_url
        String paymentUrl = responseStr
                .split("\"payment_url\":\"")[1]
                .split("\"")[0];

// redirect user to Khalti payment page
        response.sendRedirect(paymentUrl);

        response.setContentType("application/json");
        response.getWriter().write(result.toString());
    }
}
