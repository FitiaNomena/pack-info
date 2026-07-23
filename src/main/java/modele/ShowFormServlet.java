package modele;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Vector;


public class ShowFormServlet extends HttpServlet {
    
     protected void doGet(HttpServletRequest req, HttpServletResponse res)
               throws ServletException, java.io.IOException {
          Ordinateur ordinateur = new Ordinateur();

          Vector<Modele> listes = ordinateur.getModele();
          System.out.println("Nombre de modèles : " + listes.size());

      
          req.setAttribute("modeles", listes);

          req.getRequestDispatcher("form.jsp")
                    .forward(req, res);

     }
}

