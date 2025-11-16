package ru.airline.logic;

import org.junit.Before;
import org.junit.Test;
import ru.airline.data.Flight;
import java.util.List;
import static org.junit.Assert.*;

/**
 * Unit tests for FlightService class
 */
public class FlightServiceTest {

    private FlightService flightService;

    @Before
    public void setUp() {
        flightService = new FlightService();
    }

    @Test
    public void testGetAllFlights() {
        List<Flight> flights = flightService.getAllFlights();

        assertNotNull("Flights list should not be null", flights);
        assertFalse("Flights list should not be empty", flights.isEmpty());
        assertTrue("Flights list should contain at least 5 flights", flights.size() >= 5);
    }

    @Test
    public void testGetFlightsByDestination() {
        String destination = "Москва";
        List<Flight> flights = flightService.getFlightsByDestination(destination);

        assertNotNull("Filtered flights list should not be null", flights);
        for (Flight flight : flights) {
            assertEquals("All flights should have specified destination",
                    destination, flight.getDestination());
        }
    }

    @Test
    public void testSearchFlightsByNumber() {
        String query = "SU-1001";
        List<Flight> flights = flightService.searchFlights(query);

        assertNotNull("Search results should not be null", flights);
        assertFalse("Search should return results", flights.isEmpty());
        assertEquals("Should find exactly one flight", 1, flights.size());
        assertEquals("Found flight should match query",
                query, flights.get(0).getFlightNumber());
    }

    @Test
    public void testSearchFlightsByDestination() {
        String query = "Москва";
        List<Flight> flights = flightService.searchFlights(query);

        assertNotNull("Search results should not be null", flights);
        assertFalse("Search should return results", flights.isEmpty());
        assertTrue("Should find at least 2 flights to Moscow", flights.size() >= 2);
    }

    @Test
    public void testSearchFlightsEmptyQuery() {
        List<Flight> flights = flightService.searchFlights("");

        assertNotNull("Search results should not be null", flights);
        assertFalse("Empty query should return all flights", flights.isEmpty());
    }

    @Test
    public void testGetFlightByNumber() {
        String flightNumber = "SU-1001";
        Flight flight = flightService.getFlightByNumber(flightNumber);

        assertNotNull("Flight should be found", flight);
        assertEquals("Flight number should match", flightNumber, flight.getFlightNumber());
    }

    @Test
    public void testGetFlightByNumberNotFound() {
        String nonExistentFlightNumber = "NON-EXISTENT";
        Flight flight = flightService.getFlightByNumber(nonExistentFlightNumber);

        assertNull("Non-existent flight should return null", flight);
    }

    @Test
    public void testGetUniqueDestinations() {
        List<String> destinations = flightService.getUniqueDestinations();

        assertNotNull("Destinations list should not be null", destinations);
        assertFalse("Destinations list should not be empty", destinations.isEmpty());
        assertTrue("Should contain at least 3 unique destinations", destinations.size() >= 3);
    }
}