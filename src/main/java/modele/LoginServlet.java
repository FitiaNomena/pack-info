package modele;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import javax.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res )
     throws ServletException, java.io.IOException {
            
        String login = req.getParameter("login");
        String motDePasse = req.getParameter("motDePasse");

        Utilisateur utilisateur = new Utilisateur();
        try {
            if (utilisateur.checkLogin(login, motDePasse)) {
                HttpSession session = req.getSession();
                session.setAttribute("utilisateurConnecte", login);
                res.sendRedirect("ordi");
            } else {
                // Login failed, redirect back to the login page with an error message
                //req.setAttribute("errorMessage", "required loginn and paasword");
                req.getRequestDispatcher("login.jsp").forward(req, res);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
     }
}
