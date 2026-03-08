package com.location.service.serviceimpl;

import com.location.service.dto.DistanceResponseDTO;
import com.location.service.dto.PlaceRequestDTO;
import com.location.service.dto.PlaceResponseDTO;
import com.location.service.model.Place;
import com.location.service.repository.PlaceRepository;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import static com.location.service.util.InputSanitizer.sanitize;

@Service
public class PlaceService {

    private final PlaceRepository repository;
    private final GeometryFactory geometryFactory = new GeometryFactory();

    public PlaceService(PlaceRepository repository) {
        this.repository = repository;
    }

    public PlaceResponseDTO save(PlaceRequestDTO dto) {
        Point point = geometryFactory.createPoint(
                new Coordinate(dto.lon(), dto.lat())
        );
        point.setSRID(4326);

        Place place = new Place();
        place.setName(sanitize(dto.name()));
        place.setType(sanitize(dto.type()));
        place.setLocation(point);

        return toDto(repository.save(place));
    }

    public List<PlaceResponseDTO> findNearby(double lat, double lon, double radius) {
        return repository.findNearby(lat, lon, radius)
                .stream()
                .map(this::toDto)
                .toList();
    }

    public PlaceResponseDTO findNearest(double lat, double lon) {
        return toDto(repository.findNearest(lat, lon));
    }

    public DistanceResponseDTO calculateDistanceWithUnits(
            double lat1, double lon1,
            double lat2, double lon2) {

        // Distance from PostGIS (meters)
        double meters = repository.calculateDistance(lat1, lon1, lat2, lon2);

        // Convert to kilometers
        double kilometers = meters / 1000;

        // Round values
        double roundedMeters = round(meters, 2);
        double roundedKilometers = round(kilometers, 2);

        return new DistanceResponseDTO(
                roundedMeters,
                roundedKilometers
        );
    }

    private double round(double value, int scale) {
        return BigDecimal.valueOf(value)
                .setScale(scale, RoundingMode.HALF_UP)
                .doubleValue();
    }

    private PlaceResponseDTO toDto(Place place) {
        return new PlaceResponseDTO(
                place.getName(),
                place.getType(),
                place.getLocation().getY(), // lat
                place.getLocation().getX()  // lon
        );
    }

}

