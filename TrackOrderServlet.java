import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class TrackOrderServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {

        String orderId = request.getParameter("orderId");
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/orderdb", "root", "password");

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM orders WHERE order_id=?");
            ps.setString(1, orderId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                out.print("{\"status\":\"" + rs.getString("status") +
                          "\",\"location\":\"" + rs.getString("location") +
                          "\",\"eta\":\"" + rs.getString("eta") + "\"}");
            } else {
                out.print("{\"status\":\"Not Found\"}");
            }

            con.close();
        } catch(Exception e) {
            out.print("{\"error\":\""+e.getMessage()+"\"}");
        }
    }
}
