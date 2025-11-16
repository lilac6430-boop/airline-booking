package ru.airline.web;

import ru.airline.data.Flight;
import ru.airline.logic.FlightService;
import ru.airline.logic.FlightStatistics;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * Сервлет для генерации отчетов
 */
@WebServlet("/report")
public class ReportServlet extends HttpServlet {

    private FlightService flightService;
    private FlightStatistics statistics;

    @Override
    public void init() throws ServletException {
        this.flightService = new FlightService();
        this.statistics = new FlightStatistics();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Flight> allFlights = flightService.getAllFlights();

        // Сбор статистики для отчета
        Map<String, Long> flightsByDestination = statistics.getFlightsByDestinationCount(allFlights);
        Map<String, Double> loadFactors = statistics.getLoadFactor(allFlights);
        double overallAvgPrice = statistics.calculateAveragePrice(allFlights);
        Flight cheapestFlight = statistics.getCheapestFlight(allFlights);
        Flight mostExpensiveFlight = statistics.getMostExpensiveFlight(allFlights);
        int totalSeats = statistics.getTotalAvailableSeats(allFlights);

        request.setAttribute("flightsByDestination", flightsByDestination);
        request.setAttribute("loadFactors", loadFactors);
        request.setAttribute("overallAvgPrice", overallAvgPrice);
        request.setAttribute("cheapestFlight", cheapestFlight);
        request.setAttribute("mostExpensiveFlight", mostExpensiveFlight);
        request.setAttribute("totalSeats", totalSeats);
        request.setAttribute("totalFlights", allFlights.size());
        request.setAttribute("destinations", flightService.getUniqueDestinations());

        request.getRequestDispatcher("/report.jsp").forward(request, response);
    }
}