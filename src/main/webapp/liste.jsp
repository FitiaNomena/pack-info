<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.Vector" %>
<%@ page import="modele.Ordinateur" %>

<%
Vector<Ordinateur> ordinateurs =
    (Vector<Ordinateur>) request.getAttribute("ordinateurs");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Liste des ordinateurs</title>
</head>
<body>
    <% String erreur = (String) request.getAttribute("erreur"); %>
    <% if (erreur != null) { %>
        <p style="color:red; font-weight:bold;">Erreur : <%= erreur %></p>
    <% } %>

    <table border="1">
        <tr>
            <th>ID</th>
            <th>Modèle</th>
            <th>Marque</th>
            <th>RAM</th>
            <th>Disque</th>
            <th>Processeur</th>
            <th>Action</th>
            <th>Action</th>
        </tr>
        <%
        if (ordinateurs != null) {
            for(Ordinateur o : ordinateurs) {
        %>
        <tr>
            <td><%= o.getId() %></td>
            <td><%= o.getNomModele() %></td>
            <td><%= o.getNomMarque() %></td>
            <td><%= o.getRam() %></td>
            <td><%= o.getDisque() %></td>
            <td><%= o.getProcesseur() %></td>
            <td><a href="ordi?action=modifier&id=<%= o.getId() %>">Modifier</a></td>
            <td>
                <form action="ordi" method="post" style="display:inline;">
                    <input type="hidden" name="action" value="supprimer">
                    <input type="hidden" name="id" value="<%= o.getId() %>">
                    <button type="submit">Supprimer</button>
                </form>
            </td>
        </tr>
        <%
            }
        } else {
        %>
        <tr><td colspan="8">Aucune donnée (ou erreur — voir message ci-dessus).</td></tr>
        <%
        }
        %>
    </table>
    <a href="http://localhost:8080/pack-info/php/ordiEtat.php" class="btn">Changer l'état d'un ordinateur</a>
</body>
</html>