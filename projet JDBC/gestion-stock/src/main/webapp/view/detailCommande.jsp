<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Détail Commande</title>

    <link href="${pageContext.request.contextPath}/webjars/bootstrap/4.6.1/css/bootstrap.min.css" rel="stylesheet">
</head>

<body>

<%@ include file="header.jsp" %>

<div class="container mt-4">

    <h3>📦 Détail de la commande</h3>

    <!-- ========================= -->
    <!-- INFO COMMANDE -->
    <!-- ========================= -->
    <div class="card mb-3">
        <div class="card-body">

            <p><strong>ID :</strong> ${commande.id}</p>

            <p><strong>Utilisateur :</strong> ${commande.userId}</p>

            <p><strong>Statut :</strong>
                <span class="badge badge-info">
                    ${commande.statut}
                </span>
            </p>

            <p><strong>Total :</strong> ${commande.total} DH</p>

        </div>
    </div>

    <!-- ========================= -->
    <!-- LIGNES COMMANDE -->
    <!-- ========================= -->
    <h5>🧾 Produits commandés</h5>

    <table class="table table-bordered table-striped">

        <thead class="thead-dark">
            <tr>
                <th>Article ID</th>
                <th>Quantité</th>
                <th>Prix unitaire</th>
                <th>Sous-total</th>
            </tr>
        </thead>

        <tbody>

            <c:forEach items="${commande.lignes}" var="l">

                <tr>
                    <td>${l.articleId}</td>

                    <td>${l.quantite}</td>

                    <td>${l.prix} DH</td>

                    <td>
                        ${l.quantite * l.prix} DH
                    </td>
                </tr>

            </c:forEach>

            <c:if test="${empty commande.lignes}">
                <tr>
                    <td colspan="4" class="text-center">
                        Aucune ligne de commande
                    </td>
                </tr>
            </c:if>

        </tbody>

    </table>

    <!-- ========================= -->
    <!-- RETOUR -->
    <!-- ========================= -->
    <a href="${pageContext.request.contextPath}/commande.do?action=list"
       class="btn btn-secondary">
        ⬅ Retour
    </a>

</div>

</body>
</html>