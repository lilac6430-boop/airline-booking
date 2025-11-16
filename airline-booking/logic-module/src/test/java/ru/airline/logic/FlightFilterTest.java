package ru.airline.logic;

import org.junit.Before;
import org.junit.Test;
import ru.airline.data.Flight;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import static org.junit.Assert.*;

/**
 * Unit tests for FlightFilter class
 */
public class FlightFilterTest {

    private FlightFilter flightFilter;
    private List<Flight> testFlights;

    @Before
    public void setUp() {
        flightFilter = new FlightFilter();

        testFlights = Arrays.asList(
                new Flight("SU-1001", "Москва", LocalDateTime.now(), 7500.0, 150),
                new Flight("SU-1002", "Санкт-Петербург", LocalDateTime.now().plusHours(2), 6800.0, 120),
                new Flight("SU-1003", "Москва", LocalDateTime.now().plusHours(4), 9200.0, 80),
                new Flight("SU-1004", "Новосибирск", LocalDateTime.now().plusHours(6), 12500.0, 200)
        );
    }

    @Test
    public void testFilterByPriceRange() {
        List<Flight> filtered = flightFilter.filterByPriceRange(testFlights, 7000.0, 10000.0);

        assertNotNull("Filtered list should not be null", filtered);
        assertEquals("Should find 2 flights in price range", 2, filtered.size());

        for (Flight flight : filtered) {
            assertTrue("Flight price should be within range",
                    flight.getPrice() >= 7000.0 && flight.getPrice() <= 10000.0);
        }
    }

    @Test
    public void testFilterByAvailableSeats() {
        List<Flight> filtered = flightFilter.filterByAvailableSeats(testFlights, 100);

        assertNotNull("Filtered list should not be null", filtered);
        assertEquals("Should find 3 flights with at least 100 seats", 3, filtered.size());

        for (Flight flight : filtered) {
            assertTrue("Flight should have at least 100 seats",
                    flight.getAvailableSeats() >= 100);
        }
    }

    @Test
    public void testSortByPriceAscending() {
        List<Flight> sorted = flightFilter.sortByPrice(testFlights, true);

        assertNotNull("Sorted list should not be null", sorted);
        assertEquals("Should have same number of flights", testFlights.size(), sorted.size());

        for (int i = 1; i < sorted.size(); i++) {
            assertTrue("Flights should be sorted by price ascending",
                    sorted.get(i-1).getPrice() <= sorted.get(i).getPrice());
        }
    }

    @Test
    public void testSortByPriceDescending() {
        List<Flight> sorted = flightFilter.sortByPrice(testFlights, false);

        assertNotNull("Sorted list should not be null", sorted);
        assertEquals("Should have same number of flights", testFlights.size(), sorted.size());

        for (int i = 1; i < sorted.size(); i++) {
            assertTrue("Flights should be sorted by price descending",
                    sorted.get(i-1).getPrice() >= sorted.get(i).getPrice());
        }
    }

    @Test
    public void testSortByDestination() {
        List<Flight> sorted = flightFilter.sortByDestination(testFlights);

        assertNotNull("Sorted list should not be null", sorted);
        assertEquals("Should have same number of flights", testFlights.size(), sorted.size());

        for (int i = 1; i < sorted.size(); i++) {
            assertTrue("Flights should be sorted by destination",
                    sorted.get(i-1).getDestination().compareTo(sorted.get(i).getDestination()) <= 0);
        }
    }

    @Test
    public void testFilterByDestinationAndSortByPrice() {
        List<Flight> filtered = flightFilter.filterByDestinationAndSortByPrice(testFlights, "Москва", true);

        assertNotNull("Filtered list should not be null", filtered);
        assertEquals("Should find 2 flights to Moscow", 2, filtered.size());

        // Check sorting
        assertTrue("Flights should be sorted by price ascending",
                filtered.get(0).getPrice() <= filtered.get(1).getPrice());

        // Check filtering
        for (Flight flight : filtered) {
            assertEquals("All flights should be to Moscow", "Москва", flight.getDestination());
        }
    }

    @Test
    public void testFilterNullList() {
        List<Flight> result = flightFilter.filterByPriceRange(null, 1000, 2000);

        assertNotNull("Result should not be null", result);
        assertTrue("Result should be empty for null input", result.isEmpty());
    }
}