package modele;

import java.util.Vector;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import javax.servlet.http.HttpSession;
import com.google.gson.Gson;

public class OrdinateurServlet extends HttpServlet {
     protected void doPost(HttpServletRequest req, HttpServletResponse res)
               throws ServletException, IOException {
          HttpSession session = req.getSession(false);
          if (session == null || session.getAttribute("utilisateurConnecte") == null) {
               res.sendRedirect("login.jsp");
               return;
          }
          String action = req.getParameter("action");

          if (action != null && action.equals("supprimer")) {
               try {
                    int idSupprimer = Integer.parseInt(req.getParameter("id"));
                    Ordinateur ordinateur = new Ordinateur();
                    ordinateur.setId(idSupprimer);
                    ordinateur.delete();
                    res.sendRedirect("ordi");
               } catch (Exception e) {
                    throw new ServletException(e);
               }
          } else if (action != null && action.equals("modifier")) {
               try {
                    int idModifier = Integer.parseInt(req.getParameter("id"));
                    Ordinateur ordinateur = new Ordinateur();
                    ordinateur.setId(idModifier);
                    ordinateur.setIdModele(Integer.parseInt(req.getParameter("idModele")));
                    ordinateur.setRam(Integer.parseInt(req.getParameter("ram")));
                    ordinateur.setDisque(Integer.parseInt(req.getParameter("disqueDur")));
                    ordinateur.setProcesseur(req.getParameter("processeur"));
                    ordinateur.update();
                    res.sendRedirect("ordi");
               } catch (Exception e) {
                    throw new ServletException(e);
               }
          } else {
               try {
                    int idModele = Integer.parseInt(req.getParameter("idModele"));
                    int ram = Integer.parseInt(req.getParameter("ram"));
                    int disqueDur = Integer.parseInt(req.getParameter("disqueDur"));
                    String processeur = req.getParameter("processeur");

                    Ordinateur ordinateur = new Ordinateur();
                    ordinateur.setIdModele(idModele);
                    ordinateur.setRam(ram);
                    ordinateur.setDisque(disqueDur);
                    ordinateur.setProcesseur(processeur);

                    ordinateur.save();
                    res.sendRedirect("ordi");
               } catch (Exception e) {
                    throw new ServletException(e);
               }
          }
     }

     protected void doGet(HttpServletRequest req, HttpServletResponse res)
               throws ServletException, IOException {

          String action = req.getParameter("action");

          if (action != null && action.equals("modifier")) {
               try {
                    int idModifier = Integer.parseInt(req.getParameter("id"));
                    Ordinateur o = new Ordinateur();
                    o.findById(idModifier);
                    req.setAttribute("ordinateur", o);
                    req.setAttribute("modeles", new Ordinateur().getModele());
                    req.getRequestDispatcher("form.jsp").forward(req, res);
               } catch (Exception e) {
                    throw new ServletException(e);
               }
          } else {
               Ordinateur ordinateur = new Ordinateur();
               Vector<Ordinateur> liste = new Vector<Ordinateur>();
               try {
                    liste = ordinateur.findAll();
               } catch (Exception e) {
                    req.setAttribute("erreur", e.getMessage());
               }

               String pathInfo = req.getPathInfo();

               if (pathInfo != null && pathInfo.equals("/liste")) {
                    res.setHeader("Access-Control-Allow-Origin", "*");
                    res.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
                    res.setHeader("Access-Control-Allow-Headers", "Content-Type");
                    res.setContentType("application/json");
                    res.setCharacterEncoding("UTF-8");

                    Gson gson = new Gson();
                    String json = gson.toJson(liste);

                    PrintWriter out = res.getWriter();
                    out.print(json);
                    out.flush();
               } else {
                    req.setAttribute("ordinateurs", liste);
                    req.getRequestDispatcher("liste.jsp").forward(req, res);
               }
          }
     }
}