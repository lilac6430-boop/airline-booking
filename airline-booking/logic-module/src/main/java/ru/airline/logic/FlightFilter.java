package ru.airline.logic;

import ru.airline.data.Flight;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Класс для фильтрации и сортировки рейсов
 */
public class FlightFilter {

    /**
     * Фильтрует рейсы по диапазону цен
     */
    public List<Flight> filterByPriceRange(List<Flight> flights, double minPrice, double maxPrice) {
        if (flights == null) {
            return List.of();
        }

        return flights.stream()
                .filter(flight -> flight.getPrice() >= minPrice && flight.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }

    /**
     * Фильтрует рейсы по количеству доступных мест
     */
    public List<Flight> filterByAvailableSeats(List<Flight> flights, int minSeats) {
        if (flights == null) {
            return List.of();
        }

        return flights.stream()
                .filter(flight -> flight.getAvailableSeats() >= minSeats)
                .collect(Collectors.toList());
    }

    /**
     * Сортирует рейсы по цене
     */
    public List<Flight> sortByPrice(List<Flight> flights, boolean ascending) {
        if (flights == null) {
            return List.of();
        }

        return flights.stream()
                .sorted((f1, f2) -> ascending ?
                        Double.compare(f1.getPrice(), f2.getPrice()) :
                        Double.compare(f2.getPrice(), f1.getPrice()))
                .collect(Collectors.toList());
    }

    /**
     * Сортирует рейсы по времени вылета
     */
    public List<Flight> sortByDepartureTime(List<Flight> flights) {
        if (flights == null) {
            return List.of();
        }

        return flights.stream()
                .sorted((f1, f2) -> f1.getDepartureTime().compareTo(f2.getDepartureTime()))
                .collect(Collectors.toList());
    }

    /**
     * Сортирует рейсы по направлению
     */
    public List<Flight> sortByDestination(List<Flight> flights) {
        if (flights == null) {
            return List.of();
        }

        return flights.stream()
                .sorted((f1, f2) -> f1.getDestination().compareTo(f2.getDestination()))
                .collect(Collectors.toList());
    }

    /**
     * Фильтрует рейсы по направлению и сортирует по цене
     */
    public List<Flight> filterByDestinationAndSortByPrice(List<Flight> flights,
                                                          String destination,
                                                          boolean ascending) {
        if (flights == null) {
            return List.of();
        }

        return flights.stream()
                .filter(flight -> flight.getDestination().equalsIgnoreCase(destination))
                .sorted((f1, f2) -> ascending ?
                        Double.compare(f1.getPrice(), f2.getPrice()) :
                        Double.compare(f2.getPrice(), f1.getPrice()))
                .collect(Collectors.toList());
    }
}