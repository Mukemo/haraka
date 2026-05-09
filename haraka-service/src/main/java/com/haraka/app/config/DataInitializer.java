package com.haraka.app.config;

import com.haraka.app.entity.*;
import com.haraka.app.repository.*;
import com.haraka.app.state.DayOfWeek;
import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
@Component
@RequiredArgsConstructor
public class DataInitializer {

    private final BusRepository busRepository;
    private final CityRepository cityRepository;
    private final BusStopRepository busStopRepository;
    private final ScheduleRepository scheduleRepository;
    private final AmenityRepository amenityRepository;
    private final TripRepository tripRepository;


    @PostConstruct
    @Transactional
    public void init() {
        // 1. Create Amenities
        Amenity wifi = createAmenity("WiFi", "High speed internet");
        Amenity ac = createAmenity("AC", "Air Conditioning");
        Amenity power = createAmenity("USB Port", "Charging ports for devices");
        //List<Amenity> allAmenities = List.of(wifi, ac, power);
        //List<Amenity> amenities = amenityRepository.saveAll(allAmenities);


        // 2. Create Cities
        List<String> cityNames = List.of("Nairobi", "Mombasa", "Nakuru", "Kisumu", "Eldoret");
        List<City> cities = new ArrayList<>();
        for (String name : cityNames) {
            City city = new City();
            city.setName(name);
            cities.add(cityRepository.save(city));
        }

        // 3. Create Bus Stops for each city
        List<BusStop> stops = new ArrayList<>();
        for (City city : cities) {
            for (int i = 1; i <= 2; i++) {
                BusStop stop = new BusStop();
                stop.setName(city.getName() + " Terminal " + i);
                stop.setCity(city);

                stops.add(busStopRepository.save(stop));
            }
        }

        // 4. Create 100 Buses
        List<Bus> buses = new ArrayList<>();
        Random random = new Random();
        for (int i = 1; i <= 100; i++) {
            Bus bus = new Bus();
            bus.setBusNumber("KBX-" + (1000 + i) + "Z");
            bus.setType(i % 2 == 0 ? "Luxury" : "Economy");
            // Assign random amenities
            //bus.setAmenities(new ArrayList<>(allAmenities));
            // Logic to generate a 40-seat layout (10 rows x 4 columns)
            List<Seat> busSeats = new ArrayList<>();
            for (int row = 1; row <= 10; row++) {
                for (int col = 1; col <= 4; col++) {
                    Seat seat = new Seat();
                    // Create a label like 1A, 1B, 1C, 1D...
                    char colLetter = (char) ('A' + (col - 1));
                    seat.setSeatNumber(row + "" + colLetter);

                    seat.setRow(row);
                    seat.setCol(col);
                    seat.setBus(bus);
//                    seat.setCompany(bus.getCompany()); // Inherit the tenant ID

                    busSeats.add(seat);
                }
            }

            bus.setSeats(busSeats);
            buses.add(busRepository.save(bus));
        }

        // 5. Create Schedules (Various times)
        List<Schedule> schedules = new ArrayList<>();
        // Get all values from your Enum
        DayOfWeek[] days = DayOfWeek.values();

        for (DayOfWeek day : days) {
            // Create a morning and an evening schedule for each day

            // Morning Route
            Schedule morning = new Schedule();
            morning.setDepartureTime(LocalTime.of(8, 0));
            morning.setArrivalTime(LocalTime.of(12, 0));
            morning.setDayOfWeek(day);
            schedules.add(scheduleRepository.save(morning));

            // Evening Route
            Schedule evening = new Schedule();
            evening.setDepartureTime(LocalTime.of(18, 0));
            evening.setArrivalTime(LocalTime.of(22, 0));
            evening.setDayOfWeek(day);
            schedules.add(scheduleRepository.save(evening));
        }

        // 6. Create 150 Trips using the new Enum-based schedules
        for (int i = 0; i < 150; i++) {
            Trip trip = new Trip();

            // Random City Selection
            City origin = cities.get(random.nextInt(cities.size()));
            City destination;
            do {
                destination = cities.get(random.nextInt(cities.size()));
            } while (origin.equals(destination));

            trip.setOriginCity(origin);
            trip.setDestinationCity(destination);

            trip.setCreatedAt(LocalDateTime.now()); // Manual set
            trip.setUpdatedAt(LocalDateTime.now()); // Manual set
            // Assign random Bus and one of our new Enum-based Schedules
            trip.setBus(buses.get(random.nextInt(buses.size())));
            trip.setSchedule(schedules.get(random.nextInt(schedules.size())));

//            trip.setFare(1200.0 + (random.nextDouble() * 800));
            tripRepository.save(trip);
        }

        System.out.println(">>> Data Initialization Complete: 100 Buses and 150 Trips created.");
    }

    private Amenity createAmenity(String name, String desc) {
        Amenity a = new Amenity();
        a.setName(name);
        a.setDescription(desc);
        return a;
    }
}
