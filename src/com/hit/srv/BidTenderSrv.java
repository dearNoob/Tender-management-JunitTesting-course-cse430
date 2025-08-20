package com.hit.srv;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.hit.dao.BidderDao;
import com.hit.dao.BidderDaoImpl;

@WebServlet("/BidTenderSrv")
public class BidTenderSrv extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    // 1. Declare the DAO as a class field.
    private BidderDao bidderDao;

    // 2. Initialize the DAO in the init() method, which is called once by the servlet container.
    @Override
    public void init() throws ServletException {
        super.init();
        this.bidderDao = new BidderDaoImpl();
    }
    
    public BidTenderSrv() {
        super();
    }
    
    // This setter method is added specifically to allow injecting a mock DAO during tests.
    public void setBidderDao(BidderDao bidderDao) {
        this.bidderDao = bidderDao;
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        String user = (String) session.getAttribute("user");
        String uname = (String) session.getAttribute("username");
        String pword = (String) session.getAttribute("password");

        if (user == null || !user.equalsIgnoreCase("user") || (uname != null && uname.equals("")) || (pword != null && pword.equals(""))) {
            response.sendRedirect("loginFailed.jsp");
            return; // Add a return statement to stop execution after redirecting.
        }

        // Potential Bug: If uname or pword is null, uname.equals("") will throw a NullPointerException.
        // I have added a null check in the 'if' condition above to prevent this.
        if (uname == null || pword == null) {
            response.sendRedirect("loginFailed.jsp");
            return;
        }

        String bidAmount = request.getParameter("bidamount");
        String bidDeadline = request.getParameter("biddeadline");
        String tenderId = request.getParameter("tid");
        String vendorId = request.getParameter("vid");

        // 3. Use the class field instead of creating a new instance.
        String status = this.bidderDao.bidTender(tenderId, vendorId, bidAmount, bidDeadline);

        PrintWriter pw = response.getWriter();
        RequestDispatcher rd = request.getRequestDispatcher("bidTenderForm.jsp");
        rd.include(request, response);
        pw.print("<script>document.getElementById('show').innerHTML='" + status + "'</script>");
        pw.close();
    }
}