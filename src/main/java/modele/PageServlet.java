package modele;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

public class PageServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, java.io.IOException {

        String dateParam = req.getParameter("date"); 

        try {
            if (dateParam == null || dateParam.isEmpty()) {
                req.setAttribute("erreur", "?date=06/07/2026");
                req.getRequestDispatcher("page.jsp").forward(req, res);
                return;
            }

            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            sdf.setLenient(false);
            Date dateUtil = sdf.parse(dateParam);
            java.sql.Date dateSql = new java.sql.Date(dateUtil.getTime());

            Statistique stat = new Statistique();
            int nbFonctionnel = stat.getNombreFonctionnel(dateSql);
            int nbNonFonctionnel = stat.getNombreNonFonctionnel(dateSql);
            Map<String, Integer> repartition = stat.getRepartitionProblemes(dateSql);

            req.setAttribute("dateAffichee", dateParam);
            req.setAttribute("nbFonctionnel", nbFonctionnel);
            req.setAttribute("nbNonFonctionnel", nbNonFonctionnel);
            req.setAttribute("repartition", repartition);

        } catch (Exception e) {
            req.setAttribute("erreur", e.getMessage());
        }

        req.getRequestDispatcher("page.jsp").forward(req, res);
    }
}
