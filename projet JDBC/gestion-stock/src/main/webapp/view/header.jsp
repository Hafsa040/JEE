<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<nav class="navbar navbar-expand-lg navbar-light bg-light">

    <button class="navbar-toggler"
            type="button"
            data-toggle="collapse"
            data-target="#navbarSupportedContent"
            aria-controls="navbarSupportedContent"
            aria-expanded="false"
            aria-label="Toggle navigation">

        <span class="navbar-toggler-icon"></span>

    </button>

    <div class="collapse navbar-collapse"
         id="navbarSupportedContent">

        <!-- ADMIN -->
        <c:if test="${sessionScope.role == 'ADMIN'}">

            <ul class="navbar-nav mr-auto">

                <li class="nav-item dropdown">

                    <a class="nav-link dropdown-toggle"
                       href="#"
                       id="navbarDropdownArticle"
                       role="button"
                       data-toggle="dropdown">

                        Gestion des articles

                    </a>

                    <div class="dropdown-menu">

                        <a class="dropdown-item"
                           href="${pageContext.request.contextPath}/article.do?action=list">

                            Consulter

                        </a>

                    </div>

                </li>

            </ul>

        </c:if>

        <!-- USER -->
        <c:if test="${sessionScope.role == 'USER'}">

            <ul class="navbar-nav mr-auto">

                <li class="nav-item dropdown">

                    <a class="nav-link dropdown-toggle"
                       href="#"
                       id="navbarDropdownCommande"
                       role="button"
                       data-toggle="dropdown">

                        Gestion des commandes

                    </a>

                    <div class="dropdown-menu">

                        <a class="dropdown-item"
                           href="${pageContext.request.contextPath}/commande.do?action=create">

                            Ajouter commande

                        </a>

                        <a class="dropdown-item"
                           href="${pageContext.request.contextPath}/commande.do?action=list">

                            Liste des commandes

                        </a>

                    </div>

                </li>

            </ul>

        </c:if>

        <!-- LOGOUT -->
        <ul class="navbar-nav ml-auto">

            <li class="nav-item">

                <a class="nav-link"
                   href="${pageContext.request.contextPath}/logout.do">

                    Logout

                </a>

            </li>

        </ul>

    </div>

</nav>

