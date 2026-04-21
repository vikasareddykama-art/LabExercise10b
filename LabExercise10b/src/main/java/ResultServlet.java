// 10b. JSP + Servlet program to calculate result and average

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/ResultServlet")
public class ResultServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String roll = request.getParameter("roll");
        String name = request.getParameter("name");

        int m1 = Integer.parseInt(request.getParameter("m1"));
        int m2 = Integer.parseInt(request.getParameter("m2"));
        int m3 = Integer.parseInt(request.getParameter("m3"));
        int m4 = Integer.parseInt(request.getParameter("m4"));
        int m5 = Integer.parseInt(request.getParameter("m5"));

        // Server-side validation
        if (roll.isEmpty() || name.isEmpty()) {
            response.getWriter().println("Error: All fields required!");
            return;
        }

        int[] marks = {m1,m2,m3,m4,m5};
        for (int m : marks) {
            if (m < 0 || m > 100) {
                response.getWriter().println("Error: Invalid marks!");
                return;
            }
        }

        // Calculate average
        double avg = (m1+m2+m3+m4+m5)/5.0;

        // Result logic
        String result = "Pass";
        for (int m : marks) {
            if (m < 40) {
                result = "Fail";
                break;
            }
        }

        // Send to JSP
        request.setAttribute("roll", roll);
        request.setAttribute("name", name);
        request.setAttribute("m1", m1);
        request.setAttribute("m2", m2);
        request.setAttribute("m3", m3);
        request.setAttribute("m4", m4);
        request.setAttribute("m5", m5);
        request.setAttribute("avg", avg);
        request.setAttribute("result", result);

        RequestDispatcher rd = request.getRequestDispatcher("result.jsp");
        rd.forward(request, response);
    }
}