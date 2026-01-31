package net.codejava.download;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import net.codejava.download.DownloadServlet;

public class DownloadServlet extends HttpServlet {
  private static final long serialVersionUID = 1L;
  
  public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    ServletOutputStream servletOutputStream = response.getOutputStream();
    File f = new File(getServletContext().getRealPath("/resume.pdf"));
    response.setContentType("application/pdf");
    response.setContentLength((int)f.length());
    response.setHeader("Content-Disposition", "attachment; filename=\"resume.pdf\"");
    response.setHeader("Cache-Control", "max-age=60");
    byte[] buf = new byte[50000];
    FileInputStream inStream = new FileInputStream(f);
    int sizeRead = 0;
    while ((sizeRead = inStream.read(buf, 0, buf.length)) > 0)
      servletOutputStream.write(buf, 0, sizeRead); 
    inStream.close();
    servletOutputStream.close();
  }
}

