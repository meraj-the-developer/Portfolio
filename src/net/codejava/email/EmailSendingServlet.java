package net.codejava.email;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import net.codejava.email.EmailSendingServlet;

@WebServlet({"/EmailSendingServlet"})
public class EmailSendingServlet extends HttpServlet {
  private static final long serialVersionUID = 1L;
  
  private String host;
  
  private String port;
  
  private String user;
  
  private String pass;
  
  public void init() {
    ServletContext context = getServletContext();
    this.host = context.getInitParameter("host");
    this.port = context.getInitParameter("port");
    this.user = context.getInitParameter("user");
    this.pass = context.getInitParameter("pass");
  }
  
  protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    String recipient = request.getParameter("email");
    String subject = request.getParameter("fullname");
    String content = request.getParameter("message");
    String resultMessage = "";
    try {
      EmailUtility.sendEmail(this.host, this.port, this.user, this.pass, recipient, subject, 
          content);
      resultMessage = "send";
    } catch (Exception ex) {
      ex.printStackTrace();
      resultMessage = "error: " + ex.getMessage();
    } finally {
      response.setContentType("text/html");
      PrintWriter printWriter = response.getWriter();
      printWriter.println("<script type=\"text/javascript\">");
      if (resultMessage.equals("send")) {
        printWriter.println("alert('The e-mail was sent successfully. Please check your mail');");
      } else {
        printWriter.println("alert('Error in sedning mail. Please check your Connectivity');");
      } 
      printWriter.println("</script>");
      RequestDispatcher requestDispatcher = request.getRequestDispatcher("/index.html");
      requestDispatcher.include((ServletRequest)request, (ServletResponse)response);
    } 
  }
}
