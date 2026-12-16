<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<t:pageTemplate pageTitle="Roster League">
    <h1>Roster League</h1>
    <p class="lead">Apasati "Populeaza date" pentru a (re)crea datele, apoi vedeti clasamentul sau meciurile unei echipe.</p>
    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/">Populeaza date</a>
    <a class="btn btn-primary" href="${pageContext.request.contextPath}/Standings">Clasament</a>
    <a class="btn btn-primary" href="${pageContext.request.contextPath}/TeamMatches">Meciuri echipa</a>
</t:pageTemplate>
