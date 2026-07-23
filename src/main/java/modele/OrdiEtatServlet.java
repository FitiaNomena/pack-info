package modele;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServlet;

public class OrdiEtatServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, java.io.IOException {
        try {
            int idOrdinateur = Integer.parseInt(req.getParameter("idOrdinateur"));
            int idEtat = Integer.parseInt(req.getParameter("idEtat"));
            String date = req.getParameter("dateEtat");
            String observation = req.getParameter("observation");
            String typeProblemeParam = req.getParameter("idTypeProbleme");

            OrdiEtat ordiEtat = new OrdiEtat();
            ordiEtat.setIdOrdinateur(idOrdinateur);
            ordiEtat.setIdEtat(idEtat);
            ordiEtat.setDate(java.sql.Date.valueOf(date));
            ordiEtat.setObservation(observation);

            if (typeProblemeParam != null && !typeProblemeParam.isEmpty()) {
                ordiEtat.setIdTypeProbleme(Integer.parseInt(typeProblemeParam));
            }

            ordiEtat.saveEtat();
            res.sendRedirect("http://localhost:8080/pack-info/ordi");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}