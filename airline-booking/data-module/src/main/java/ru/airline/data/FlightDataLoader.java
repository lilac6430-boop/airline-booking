package ru.airline.data;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import java.io.File;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Класс для загрузки данных о рейсах из XML файла
 */
public class FlightDataLoader {

    private static final String XML_FILE = "flights.xml";

    /**
     * Загружает список рейсов из XML файла
     */
    public List<Flight> loadFlights() {
        try {
            InputStream inputStream = getClass().getClassLoader().getResourceAsStream(XML_FILE);
            if (inputStream == null) {
                System.out.println("XML file not found, creating sample data");
                return createSampleData();
            }

            JAXBContext context = JAXBContext.newInstance(FlightList.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();
            FlightList flightList = (FlightList) unmarshaller.unmarshal(inputStream);
            return flightList.getFlights();

        } catch (JAXBException e) {
            System.err.println("Error loading flights from XML: " + e.getMessage());
            return createSampleData();
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            return createSampleData();
        }
    }

    /**
     * Создает тестовые данные, если XML файл не найден
     */
    private List<Flight> createSampleData() {
        List<Flight> flights = new ArrayList<>();

        flights.add(new Flight("SU-1001", "Москва",
                LocalDateTime.of(2024, 1, 15, 8, 0), 7500.0, 150));
        flights.add(new Flight("SU-1002", "Санкт-Петербург",
                LocalDateTime.of(2024, 1, 15, 10, 30), 6800.0, 120));
        flights.add(new Flight("SU-1003", "Сочи",
                LocalDateTime.of(2024, 1, 15, 14, 15), 9200.0, 80));
        flights.add(new Flight("SU-1004", "Новосибирск",
                LocalDateTime.of(2024, 1, 15, 16, 45), 12500.0, 200));
        flights.add(new Flight("SU-1005", "Москва",
                LocalDateTime.of(2024, 1, 15, 20, 0), 7100.0, 90));

        return flights;
    }

    /**
     * Сохраняет список рейсов в XML файл
     */
    public void saveFlights(List<Flight> flights, String filePath) {
        try {
            JAXBContext context = JAXBContext.newInstance(FlightList.class);
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

            FlightList flightList = new FlightList();
            flightList.setFlights(flights);

            File file = new File(filePath);
            marshaller.marshal(flightList, file);
            System.out.println("Flights saved to: " + file.getAbsolutePath());

        } catch (JAXBException e) {
            System.err.println("Error saving flights to XML: " + e.getMessage());
        }
    }
}