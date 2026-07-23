<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.Vector" %>
<%@ page import="modele.Ordinateur" %>
<%@ page import="modele.Modele" %>
<%
    Ordinateur ordinateur = (Ordinateur) request.getAttribute("ordinateur");
    boolean modification = (ordinateur != null);
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title><%= modification ? "Modifier" : "Ajouter" %> un ordinateur</title>
</head>
<body>

    <h1>ETU-4330</h1>
    <p>Formulaire d'insertion</p>


    <form action="ordi" method="post">

        <% if(modification) { %>
            <input type="hidden" name="action" value="modifier">
            <input type="hidden" name="id" value="<%= ordinateur.getId() %>">
        <% } %>

        <label>Modèle :</label>
        <select name="idModele" required>
        <%
        Vector<Modele> modeles = (Vector<Modele>) request.getAttribute("modeles");
        if(modeles != null) {
            for(Modele m : modeles) {
                boolean isSelected = modification && (m.getId() == ordinateur.getIdModele());
        %>
            <option value="<%= m.getId() %>" <%= isSelected ? "selected" : "" %>>
                <%= m.getLibelle() %>
            </option>
        <%
            }
        }
        %>
        </select>

        <br><br>

        <label>RAM (Go) :</label><br>
         
        <input type="number" value="<%= modification ? ordinateur.getRam() : "" %>" name="ram" required><br><br>

        <label>Disque (Go) :</label><br>
        <input type="number" value="<%= modification ? ordinateur.getDisque() : "" %>" name="disqueDur" required><br><br>

        <label>Processeur :</label><br>
        <input type="text" value="<%= modification ? ordinateur.getProcesseur() : "" %>" name="processeur" required><br><br>

        <button type="submit">
            <%= modification ? "Enregistrer la modification" : "Ajouter" %>
        </button>

    </form>

    <br>
    <a href="ordi">Voir la liste</a>

</body>
</html>