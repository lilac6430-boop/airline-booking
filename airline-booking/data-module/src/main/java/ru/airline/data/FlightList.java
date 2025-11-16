package ru.airline.data;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import java.util.ArrayList;
import java.util.List;

/**
 * Класс-обертка для списка рейсов (требуется для JAXB)
 */
@XmlRootElement
public class FlightList {

    private List<Flight> flights = new ArrayList<>();

    @XmlElement(name = "flight")
    public List<Flight> getFlights() {
        return flights;
    }

    public void setFlights(List<Flight> flights) {
        this.flights = flights;
    }

    public void addFlight(Flight flight) {
        flights.add(flight);
    }
}