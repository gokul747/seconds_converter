package com.example;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ConvertServlet extends HttpServlet {

  @Override
  public void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
    resp.setContentType("text/html; charset=UTF-8");
    PrintWriter out = resp.getWriter();

    // Get parameters
    String minutesStr = req.getParameter("minutes");
    String hoursStr = req.getParameter("hours");

    long minutes = 0;
    long hours = 0;
    try {
      if (minutesStr != null && !minutesStr.trim().isEmpty()) {
        minutes = Long.parseLong(minutesStr.trim());
      }
      if (hoursStr != null && !hoursStr.trim().isEmpty()) {
        hours = Long.parseLong(hoursStr.trim());
      }
    } catch (NumberFormatException e) {
      // Invalid input, use 0
    }

    // Convert to seconds
    long totalSeconds = minutes * 60 + hours * 3600;

    out.println("<!DOCTYPE html>");
    out.println("<html>");
    out.println("<head><title>Conversion Result</title></head>");
    out.println("<body>");
    out.println("<h2>Total Seconds: " + totalSeconds + "</h2>");
    out.println("<p><a href='/'>Back</a></p>");
    out.println("</body>");
    out.println("</html>");
  }

  @Override
  public void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
    doPost(req, resp);
  }
}
