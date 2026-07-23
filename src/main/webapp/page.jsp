<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.Map" %>
<%@ page import="java.util.Map" %>

<%
    String erreur = (String) request.getAttribute("erreur");
    String dateAffichee = (String) request.getAttribute("dateAffichee");
    Integer nbFonctionnel = (Integer) request.getAttribute("nbFonctionnel");
    Integer nbNonFonctionnel = (Integer) request.getAttribute("nbNonFonctionnel");
    Map<String, Integer> repartition = (Map<String, Integer>) request.getAttribute("repartition");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Statistiques des ordinateurs</title>
</head>
<body>
    <h1>ETU004330</h1>

    <% if (erreur != null) { %>
        <p style="color:red;"><%= erreur %></p>
    <% } else { %>

        <p>Fonctionnelle:<%= nbFonctionnel %> </p>
        <p>Non Fonctionnelle:<%= nbNonFonctionnel %> </p>
        
        <p>Alimentation:</p>
        
            
        
        <table border="1">
            <tr><th>Type de problème</th><th>Nombre</th></tr>
            <%
            if (repartition != null && !repartition.isEmpty()) {
                for (Map.Entry<String, Integer> entry : repartition.entrySet()) {
            %>
                <tr>
                    <td><%= entry.getKey() %></td>
                    <td><%= entry.getValue() %></td>
                </tr>
            <%
                }
            } else {
            %>
                <tr><td colspan="2">Aucune panne</td></tr>
            <%
            }
            %>
        </table>

    <% } %>
</body>
</html>