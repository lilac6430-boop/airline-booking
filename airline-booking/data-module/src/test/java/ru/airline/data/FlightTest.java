package ru.airline.data;

import org.junit.Test;
import java.time.LocalDateTime;
import static org.junit.Assert.*;

/**
 * Unit tests for Flight class
 */
public class FlightTest {

    @Test
    public void testFlightCreation() {
        LocalDateTime departureTime = LocalDateTime.of(2024, 1, 15, 10, 30);
        Flight flight = new Flight("SU-1001", "Москва", departureTime, 7500.0, 150);

        assertEquals("SU-1001", flight.getFlightNumber());
        assertEquals("Москва", flight.getDestination());
        assertEquals(departureTime, flight.getDepartureTime());
        assertEquals(7500.0, flight.getPrice(), 0.01);
        assertEquals(150, flight.getAvailableSeats());
    }

    @Test
    public void testSetters() {
        Flight flight = new Flight();
        LocalDateTime departureTime = LocalDateTime.of(2024, 1, 15, 12, 0);

        flight.setFlightNumber("SU-2001");
        flight.setDestination("Сочи");
        flight.setDepartureTime(departureTime);
        flight.setPrice(8500.0);
        flight.setAvailableSeats(100);

        assertEquals("SU-2001", flight.getFlightNumber());
        assertEquals("Сочи", flight.getDestination());
        assertEquals(departureTime, flight.getDepartureTime());
        assertEquals(8500.0, flight.getPrice(), 0.01);
        assertEquals(100, flight.getAvailableSeats());
    }

    @Test
    public void testToString() {
        LocalDateTime departureTime = LocalDateTime.of(2024, 1, 15, 10, 30);
        Flight flight = new Flight("SU-1001", "Москва", departureTime, 7500.0, 150);

        String result = flight.toString();
        assertTrue(result.contains("SU-1001"));
        assertTrue(result.contains("Москва"));
        assertTrue(result.contains("7500.00"));
    }
}