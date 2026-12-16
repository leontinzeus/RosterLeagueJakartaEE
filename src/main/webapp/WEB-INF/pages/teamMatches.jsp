<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<t:pageTemplate pageTitle="Meciuri echipa">
    <h1>Meciurile unei echipe</h1>

    <form class="row g-2 mb-4" method="get" action="${pageContext.request.contextPath}/TeamMatches">
        <div class="col-auto">
            <select class="form-select" name="teamId">
                <c:forEach var="tm" items="${teams}">
                    <option value="${tm.id}" ${tm.id == teamId ? 'selected' : ''}>${tm.id} - ${tm.name}</option>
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
        <h4>${team.name} (${team.city})</h4>
        <table class="table table-striped">
            <thead>
            <tr>
                <th>Meci</th>
                <th>Gazde</th>
                <th>Scor</th>
                <th>Oaspeti</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="m" items="${matches}">
                <tr>
                    <td>${m.id}</td>
                    <td>${m.homeTeamName}</td>
                    <td>${m.homeScore} - ${m.awayScore}</td>
                    <td>${m.awayTeamName}</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:if>
</t:pageTemplate>
