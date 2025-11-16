package ru.airline.logic;

import ru.airline.data.Flight;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Класс для расчета статистики по рейсам
 */
public class FlightStatistics {

    /**
     * Рассчитывает среднюю цену билетов
     */
    public double calculateAveragePrice(List<Flight> flights) {
        if (flights == null || flights.isEmpty()) {
            return 0.0;
        }

        return flights.stream()
                .mapToDouble(Flight::getPrice)
                .average()
                .orElse(0.0);
    }

    /**
     * Рассчитывает среднюю цену по направлению
     */
    public double calculateAveragePriceByDestination(List<Flight> flights, String destination) {
        if (flights == null || destination == null) {
            return 0.0;
        }

        List<Flight> filtered = flights.stream()
                .filter(flight -> flight.getDestination().equalsIgnoreCase(destination))
                .collect(Collectors.toList());

        return calculateAveragePrice(filtered);
    }

    /**
     * Подсчитывает количество рейсов по направлениям
     */
    public Map<String, Long> getFlightsByDestinationCount(List<Flight> flights) {
        if (flights == null) {
            return Map.of();
        }

        return flights.stream()
                .collect(Collectors.groupingBy(
                        Flight::getDestination,
                        Collectors.counting()
                ));
    }

    /**
     * Рассчитывает общее количество доступных мест
     */
    public int getTotalAvailableSeats(List<Flight> flights) {
        if (flights == null) {
            return 0;
        }

        return flights.stream()
                .mapToInt(Flight::getAvailableSeats)
                .sum();
    }

    /**
     * Рассчитывает коэффициент загрузки рейсов (в процентах)
     */
    public Map<String, Double> getLoadFactor(List<Flight> flights) {
        if (flights == null) {
            return Map.of();
        }

        final int maxCapacity = 200; // Предполагаемая максимальная вместимость

        return flights.stream()
                .collect(Collectors.toMap(
                        Flight::getFlightNumber,
                        flight -> (maxCapacity - flight.getAvailableSeats()) * 100.0 / maxCapacity
                ));
    }

    /**
     * Находит самый дорогой рейс
     */
    public Flight getMostExpensiveFlight(List<Flight> flights) {
        if (flights == null || flights.isEmpty()) {
            return null;
        }

        return flights.stream()
                .max((f1, f2) -> Double.compare(f1.getPrice(), f2.getPrice()))
                .orElse(null);
    }

    /**
     * Находит самый дешевый рейс
     */
    public Flight getCheapestFlight(List<Flight> flights) {
        if (flights == null || flights.isEmpty()) {
            return null;
        }

        return flights.stream()
                .min((f1, f2) -> Double.compare(f1.getPrice(), f2.getPrice()))
                .orElse(null);
    }
}