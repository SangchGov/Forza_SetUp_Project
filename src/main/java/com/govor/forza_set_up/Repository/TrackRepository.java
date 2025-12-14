package com.govor.forza_set_up.Repository;

import com.govor.forza_set_up.Model.Track;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TrackRepository extends JpaRepository<Track, Long> {

    Optional<Track> findByName(String name);

}