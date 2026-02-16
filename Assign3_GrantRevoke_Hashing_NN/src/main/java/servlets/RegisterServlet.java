package servlets;

import dao.UserDAO;
import model.User;
import security.PasswordUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String mobile   = req.getParameter("mobile");
        String email    = req.getParameter("email");

        if (isBlank(username) || isBlank(password) || isBlank(mobile) || isBlank(email)) {
            resp.sendRedirect("register.jsp?error=blank");
            return;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            resp.sendRedirect("register.jsp?error=email");
            return;
        }

        try {
            String hashHex = PasswordUtil.sha256Hex(password);
            User user = new User(username, hashHex, mobile, email);
            UserDAO dao = new UserDAO();
            dao.insertUser(user);

            req.setAttribute("hash", hashHex);
            req.setAttribute("username", username);

            req.getRequestDispatcher("register_success.jsp").forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("register.jsp?error=db");
        }
    }

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
