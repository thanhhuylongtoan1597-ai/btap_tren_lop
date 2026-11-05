package org.example;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class EmailListServlet extends HttpServlet{
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String url ="/index.html";

        String action = req.getParameter("action");
        if (action ==null){
            action="join";
        }

        if(action.equals("join")){
            url="/index.html";
        }
        else if(action.equals("add")){
            String firstName = req.getParameter("firstName");
            String lastName = req.getParameter("lastName");
            String email = req.getParameter("email");

            User user = new User(firstName,lastName,email);

            req.setAttribute("user", user);

            url="/thanks.jsp";
            getServletContext()
                    .getRequestDispatcher("/thanks.jsp")
                    .forward(req, resp);
        }

        getServletContext().getRequestDispatcher(url).forward(req,resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req,resp);
    }
}
