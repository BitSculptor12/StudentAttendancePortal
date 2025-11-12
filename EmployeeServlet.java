import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class EmployeeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String empid = request.getParameter("empid");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/company", "root", "your_password");

            Statement st = con.createStatement();
            ResultSet rs;

            if (empid != null && !empid.isEmpty()) {
                rs = st.executeQuery("SELECT * FROM employee WHERE EmpID=" + empid);
            } else {
                rs = st.executeQuery("SELECT * FROM employee");
            }

            out.println("<html><body style='font-family:Arial;'>");
            out.println("<h2>Employee Records</h2>");
            out.println("<table border='1' cellpadding='10'><tr><th>EmpID</th><th>Name</th><th>Salary</th></tr>");

            boolean found = false;
            while (rs.next()) {
                found = true;
                out.println("<tr><td>" + rs.getInt("EmpID") + "</td><td>" +
                            rs.getString("Name") + "</td><td>" +
                            rs.getDouble("Salary") + "</td></tr>");
            }
            out.println("</table>");
            if (!found) {
                out.println("<p style='color:red;'>No employee found!</p>");
            }
            out.println("<br><a href='index.html'>Back to Search</a>");
            out.println("</body></html>");

            con.close();
        } catch (Exception e) {
            out.println("<p>Error: " + e.getMessage() + "</p>");
        }

        out.close();
    }
}