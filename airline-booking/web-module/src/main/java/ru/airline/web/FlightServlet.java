package ru.airline.web;

import ru.airline.data.Flight;
import ru.airline.logic.FlightService;
import ru.airline.logic.FlightFilter;
import ru.airline.logic.FlightStatistics;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Сервлет для обработки запросов связанных с рейсами
 */
@WebServlet("/flights")
public class FlightServlet extends HttpServlet {

    private FlightService flightService;
    private FlightFilter flightFilter;
    private FlightStatistics statistics;

    @Override
    public void init() throws ServletException {
        this.flightService = new FlightService();
        this.flightFilter = new FlightFilter();
        this.statistics = new FlightStatistics();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        List<Flight> flights;

        if ("search".equals(action)) {
            String query = request.getParameter("query");
            flights = flightService.searchFlights(query);
            request.setAttribute("searchQuery", query);
        } else if ("filter".equals(action)) {
            String destination = request.getParameter("destination");
            flights = flightService.getFlightsByDestination(destination);
            request.setAttribute("selectedDestination", destination);
        } else if ("sort".equals(action)) {
            String sortBy = request.getParameter("sortBy");
            flights = flightService.getAllFlights();
            if ("price".equals(sortBy)) {
                flights = flightFilter.sortByPrice(flights, true);
            } else if ("time".equals(sortBy)) {
                flights = flightFilter.sortByDepartureTime(flights);
            } else if ("destination".equals(sortBy)) {
                flights = flightFilter.sortByDestination(flights);
            } else {
                flights = flightService.getAllFlights();
            }
        } else {
            flights = flightService.getAllFlights();
        }

        // Расчет статистики
        double avgPrice = statistics.calculateAveragePrice(flights);
        int totalSeats = statistics.getTotalAvailableSeats(flights);
        Flight cheapestFlight = statistics.getCheapestFlight(flights);
        Flight mostExpensiveFlight = statistics.getMostExpensiveFlight(flights);

        request.setAttribute("flights", flights);
        request.setAttribute("averagePrice", avgPrice);
        request.setAttribute("totalSeats", totalSeats);
        request.setAttribute("flightsCount", flights.size());
        request.setAttribute("cheapestFlight", cheapestFlight);
        request.setAttribute("mostExpensiveFlight", mostExpensiveFlight);
        request.setAttribute("destinations", flightService.getUniqueDestinations());

        request.getRequestDispatcher("/flights.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}