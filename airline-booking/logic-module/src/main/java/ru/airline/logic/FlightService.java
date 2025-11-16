package ru.airline.logic;

import ru.airline.data.Flight;
import ru.airline.data.FlightDataLoader;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Сервис для работы с рейсами
 */
public class FlightService {

    private List<Flight> flights;
    private FlightDataLoader dataLoader;

    /**
     * Конструктор инициализирует сервис и загружает данные
     */
    public FlightService() {
        this.dataLoader = new FlightDataLoader();
        this.flights = dataLoader.loadFlights();
    }

    /**
     * Возвращает все рейсы
     */
    public List<Flight> getAllFlights() {
        return flights;
    }

    /**
     * Возвращает рейсы по направлению
     */
    public List<Flight> getFlightsByDestination(String destination) {
        return flights.stream()
                .filter(flight -> flight.getDestination().equalsIgnoreCase(destination))
                .collect(Collectors.toList());
    }

    /**
     * Поиск рейсов по номеру или направлению
     */
    public List<Flight> searchFlights(String query) {
        if (query == null || query.trim().isEmpty()) {
            return flights;
        }

        String searchQuery = query.toLowerCase().trim();
        return flights.stream()
                .filter(flight -> flight.getFlightNumber().toLowerCase().contains(searchQuery) ||
                        flight.getDestination().toLowerCase().contains(searchQuery))
                .collect(Collectors.toList());
    }

    /**
     * Находит рейс по номеру
     */
    public Flight getFlightByNumber(String flightNumber) {
        return flights.stream()
                .filter(flight -> flight.getFlightNumber().equals(flightNumber))
                .findFirst()
                .orElse(null);
    }

    /**
     * Возвращает список уникальных направлений
     */
    public List<String> getUniqueDestinations() {
        return flights.stream()
                .map(Flight::getDestination)
                .distinct()
                .collect(Collectors.toList());
    }
}