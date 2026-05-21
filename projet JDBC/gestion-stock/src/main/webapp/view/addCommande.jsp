<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Créer Commande</title>

    <link href="${pageContext.request.contextPath}/webjars/bootstrap/4.6.1/css/bootstrap.min.css" rel="stylesheet">
</head>
<%@ include file="header.jsp" %>

<body>



<div class="container mt-4">

    <h3>Créer une commande</h3>

    <form action="${pageContext.request.contextPath}/commande.do" method="post">

        <!-- ❌ SUPPRIMÉ : userId -->

        <!-- AJOUT ARTICLE -->
        <div class="row">

            <div class="col-md-6">
                <label>Article</label>
                <select name="articleId" class="form-control">
                    <c:forEach items="${articles}" var="a">
                        <option value="${a.id}">
                            ${a.description} - ${a.price} DH
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div class="col-md-3">
                <label>Quantité</label>
                <input type="number" name="quantite" class="form-control" value="1" min="1">
            </div>

            <div class="col-md-3 d-flex align-items-end">
                <button type="submit" name="action" value="addItem" class="btn btn-primary w-100">
                    ➕ Ajouter
                </button>
            </div>

        </div>

        <hr>

        <!-- PANIER -->
        <h5>📦 Panier</h5>

        <table class="table table-bordered">
            <thead>
                <tr>
                    <th>Article ID</th>
                    <th>Quantité</th>
                </tr>
            </thead>

            <tbody>
                <c:if test="${empty panier}">
                    <tr>
                        <td colspan="2" class="text-center">Panier vide</td>
                    </tr>
                </c:if>

                <c:forEach items="${panier}" var="p">
                    <tr>
                        <td>${p.articleId}</td>
                        <td>${p.quantite}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>

        <button type="submit" name="action" value="valider" class="btn btn-success">
            💾 Valider la commande
        </button>

    </form>

</div>


<script src="${pageContext.request.contextPath}/webjars/jquery/3.6.0/jquery.min.js"></script>

<script src="${pageContext.request.contextPath}/webjars/bootstrap/4.6.1/js/bootstrap.bundle.min.js"></script>
</body>
</html>