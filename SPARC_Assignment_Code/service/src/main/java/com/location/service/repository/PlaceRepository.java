package com.location.service.repository;

import com.location.service.model.Place;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlaceRepository extends JpaRepository<Place, Long> {

    // Find places within radius (meters)
    @Query(value = """
        SELECT *
        FROM places
        WHERE ST_DWithin(
            location,
            ST_SetSRID(ST_MakePoint(:lon, :lat), 4326)::geography,
            :radius
        )
        """, nativeQuery = true)
    List<Place> findNearby(
            double lat,
            double lon,
            double radius
    );

    // Find nearest place
    @Query(value = """
        SELECT *
        FROM places
        ORDER BY
        ST_Distance(
            location,
            ST_SetSRID(ST_MakePoint(:lon, :lat), 4326)::geography
        )
        LIMIT 1
        """, nativeQuery = true)
    Place findNearest(double lat, double lon);

    @Query(value = """
        SELECT ST_Distance(
            ST_SetSRID(ST_MakePoint(:lon1, :lat1), 4326)::geography,
            ST_SetSRID(ST_MakePoint(:lon2, :lat2), 4326)::geography
        )
        """, nativeQuery = true)
    double calculateDistance(
            double lat1,
            double lon1,
            double lat2,
            double lon2
    );
}

