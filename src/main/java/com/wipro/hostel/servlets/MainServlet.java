package com.wipro.hostel.servlets;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.List;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.wipro.hostel.bean.HostelBean;
import com.wipro.hostel.service.Administrator;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

    Administrator admin = new Administrator();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String operation = request.getParameter("operation");

        try {

            if ("newRecord".equals(operation)) {

                HostelBean bean = new HostelBean();

                bean.setStudentName(request.getParameter("studentName"));
                bean.setRoomNo(request.getParameter("roomNo"));

                SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
                bean.setJoinDate(sdf.parse(request.getParameter("joinDate")));

                bean.setRentAmount(Double.parseDouble(request.getParameter("rentAmount")));
                bean.setRemarks(request.getParameter("remarks"));

                String result = admin.addRecord(bean);

                if ("FAIL".equals(result))
                    response.sendRedirect("error.html");
                else
                    response.sendRedirect("success.html");
            }

            else if ("viewRecord".equals(operation)) {

                SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

                HostelBean bean = admin.viewRecord(
                        request.getParameter("studentName"),
                        sdf.parse(request.getParameter("joinDate")));

                request.setAttribute("record", bean);
                RequestDispatcher rd = request.getRequestDispatcher("displayHostel.jsp");
                rd.forward(request, response);
            }

            else if ("viewAllRecords".equals(operation)) {

                List<HostelBean> list = admin.viewAllRecords();
                request.setAttribute("records", list);

                RequestDispatcher rd = request.getRequestDispatcher("displayAllHostels.jsp");
                rd.forward(request, response);
            }

        } catch (Exception e) {
            response.sendRedirect("error.html");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
