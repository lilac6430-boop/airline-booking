package ru.airline.data;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Класс, представляющий информацию о рейсе
 */
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Flight {

    @XmlElement
    private String flightNumber;

    @XmlElement
    private String destination;

    @XmlElement
    private String departureTime;

    @XmlElement
    private double price;

    @XmlElement
    private int availableSeats;

    /**
     * Конструктор по умолчанию (требуется для JAXB)
     */
    public Flight() {
    }

    /**
     * Конструктор с параметрами
     */
    public Flight(String flightNumber, String destination, LocalDateTime departureTime,
                  double price, int availableSeats) {
        this.flightNumber = flightNumber;
        this.destination = destination;
        setDepartureTime(departureTime);
        this.price = price;
        this.availableSeats = availableSeats;
    }

    // Getters and Setters
    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public LocalDateTime getDepartureTime() {
        return LocalDateTime.parse(departureTime, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    /**
     * Возвращает строковое представление объекта
     */
    @Override
    public String toString() {
        return String.format("Flight{number='%s', destination='%s', time=%s, price=%.2f, seats=%d}",
                flightNumber, destination, getDepartureTime(), price, availableSeats);
    }
}