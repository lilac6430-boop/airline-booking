package ru.airline.logic;

import org.junit.Before;
import org.junit.Test;
import ru.airline.data.Flight;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import static org.junit.Assert.*;

/**
 * Unit tests for FlightStatistics class
 */
public class FlightStatisticsTest {

    private FlightStatistics statistics;
    private List<Flight> testFlights;

    @Before
    public void setUp() {
        statistics = new FlightStatistics();

        // Create test flights
        testFlights = Arrays.asList(
                new Flight("SU-1001", "Москва", LocalDateTime.now(), 7500.0, 150),
                new Flight("SU-1002", "Санкт-Петербург", LocalDateTime.now().plusHours(2), 6800.0, 120),
                new Flight("SU-1003", "Москва", LocalDateTime.now().plusHours(4), 9200.0, 80),
                new Flight("SU-1004", "Новосибирск", LocalDateTime.now().plusHours(6), 12500.0, 200)
        );
    }

    @Test
    public void testCalculateAveragePrice() {
        double averagePrice = statistics.calculateAveragePrice(testFlights);

        double expectedAverage = (7500.0 + 6800.0 + 9200.0 + 12500.0) / 4;
        assertEquals("Average price should be calculated correctly",
                expectedAverage, averagePrice, 0.01);
    }

    @Test
    public void testCalculateAveragePriceEmptyList() {
        double averagePrice = statistics.calculateAveragePrice(Arrays.asList());

        assertEquals("Average price for empty list should be 0",
                0.0, averagePrice, 0.01);
    }

    @Test
    public void testCalculateAveragePriceNullList() {
        double averagePrice = statistics.calculateAveragePrice(null);

        assertEquals("Average price for null list should be 0",
                0.0, averagePrice, 0.01);
    }

    @Test
    public void testGetFlightsByDestinationCount() {
        Map<String, Long> countByDestination = statistics.getFlightsByDestinationCount(testFlights);

        assertNotNull("Destination count map should not be null", countByDestination);
        assertEquals("Moscow should have 2 flights",
                Long.valueOf(2), countByDestination.get("Москва"));
        assertEquals("Saint Petersburg should have 1 flight",
                Long.valueOf(1), countByDestination.get("Санкт-Петербург"));
        assertEquals("Novosibirsk should have 1 flight",
                Long.valueOf(1), countByDestination.get("Новосибирск"));
    }

    @Test
    public void testGetTotalAvailableSeats() {
        int totalSeats = statistics.getTotalAvailableSeats(testFlights);

        int expectedTotal = 150 + 120 + 80 + 200;
        assertEquals("Total available seats should be calculated correctly",
                expectedTotal, totalSeats);
    }

    @Test
    public void testGetLoadFactor() {
        Map<String, Double> loadFactors = statistics.getLoadFactor(testFlights);

        assertNotNull("Load factors map should not be null", loadFactors);
        assertEquals("Should have load factors for all flights",
                testFlights.size(), loadFactors.size());

        // Check calculation for first flight: (200 - 150) * 100 / 200 = 25%
        double expectedLoad = (200 - 150) * 100.0 / 200;
        assertEquals("Load factor should be calculated correctly",
                expectedLoad, loadFactors.get("SU-1001"), 0.01);
    }

    @Test
    public void testGetMostExpensiveFlight() {
        Flight mostExpensive = statistics.getMostExpensiveFlight(testFlights);

        assertNotNull("Most expensive flight should not be null", mostExpensive);
        assertEquals("Most expensive flight should be SU-1004",
                "SU-1004", mostExpensive.getFlightNumber());
        assertEquals("Price should be 12500.0",
                12500.0, mostExpensive.getPrice(), 0.01);
    }

    @Test
    public void testGetCheapestFlight() {
        Flight cheapest = statistics.getCheapestFlight(testFlights);

        assertNotNull("Cheapest flight should not be null", cheapest);
        assertEquals("Cheapest flight should be SU-1002",
                "SU-1002", cheapest.getFlightNumber());
        assertEquals("Price should be 6800.0",
                6800.0, cheapest.getPrice(), 0.01);
    }
}