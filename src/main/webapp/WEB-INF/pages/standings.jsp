<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<t:pageTemplate pageTitle="Clasament">
    <h1>Clasament</h1>

    <form class="row g-2 mb-4" method="get" action="${pageContext.request.contextPath}/Standings">
        <div class="col-auto">
            <select class="form-select" name="leagueId">
                <c:forEach var="l" items="${leagues}">
                    <option value="${l.id}" ${l.id == leagueId ? 'selected' : ''}>${l.id} - ${l.name} (${l.sport})</option>
                </c:forEach>
            </select>
        </div>
        <div class="col-auto">
            <button class="btn btn-primary" type="submit">Afiseaza</button>
        </div>
    </form>

    <c:if test="${not empty error}">
        <div class="alert alert-warning">${error}</div>
    </c:if>

    <c:if test="${empty error}">
        <h4>${league.name} (${league.sport})</h4>
        <table class="table table-striped">
            <thead>
            <tr>
                <th>#</th>
                <th>Echipa</th>
                <th>Meciuri jucate</th>
                <th>Puncte</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="s" items="${standings}" varStatus="st">
                <tr class="${st.index < 3 ? 'fw-bold' : ''}">
                    <td>${st.index + 1}</td>
                    <td>${s.teamName}</td>
                    <td>${s.matchesPlayed}</td>
                    <td>${s.points}</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:if>
</t:pageTemplate>
