package com.szymong.trip_planner_api.trip.repository;

import com.szymong.trip_planner_api.trip.Trip;
import com.szymong.trip_planner_api.trip.TripStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TripRepository extends JpaRepository<Trip, Long> {
  List<Trip> findByCreatorId(Long creatorId);

  List<Trip> findByCreatorIdAndStatus(Long creatorId, TripStatus status);

  List<Trip> findTop5ByStatusOrderByCreatedAtDesc(TripStatus status);
}
