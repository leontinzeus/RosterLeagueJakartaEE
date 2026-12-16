package org.rosterleague.servlet;

import java.io.IOException;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.rosterleague.common.Request;

@WebServlet(name = "TeamMatchesServlet", value = "/TeamMatches")
public class TeamMatchesServlet extends HttpServlet {
    @Inject
    Request ejbRequest;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String teamId = request.getParameter("teamId");
        if (teamId == null || teamId.isBlank()) {
            teamId = "T1";
        }
        request.setAttribute("teams", ejbRequest.getAllTeams());
        request.setAttribute("teamId", teamId);
        try {
            request.setAttribute("team", ejbRequest.getTeam(teamId));
            request.setAttribute("matches", ejbRequest.getMatchesOfTeam(teamId));
        } catch (Exception ex) {
            request.setAttribute("error", "Echipa " + teamId + " nu exista. Accesati mai intai pagina principala pentru a popula datele.");
        }
        request.getRequestDispatcher("/WEB-INF/pages/teamMatches.jsp").forward(request, response);
    }
}
