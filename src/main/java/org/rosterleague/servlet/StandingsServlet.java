package org.rosterleague.servlet;

import java.io.IOException;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.rosterleague.common.Request;

@WebServlet(name = "StandingsServlet", value = "/Standings")
public class StandingsServlet extends HttpServlet {
    @Inject
    Request ejbRequest;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String leagueId = request.getParameter("leagueId");
        if (leagueId == null || leagueId.isBlank()) {
            leagueId = "L1";
        }
        request.setAttribute("leagues", ejbRequest.getAllLeagues());
        request.setAttribute("leagueId", leagueId);
        try {
            request.setAttribute("league", ejbRequest.getLeague(leagueId));
            request.setAttribute("standings", ejbRequest.getLeagueStandings(leagueId));
        } catch (Exception ex) {
            request.setAttribute("error", "Liga " + leagueId + " nu exista. Accesati mai intai pagina principala pentru a popula datele.");
        }
        request.getRequestDispatcher("/WEB-INF/pages/standings.jsp").forward(request, response);
    }
}
