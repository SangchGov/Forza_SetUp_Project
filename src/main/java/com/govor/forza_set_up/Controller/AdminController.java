package com.govor.forza_set_up.Controller;

import com.govor.forza_set_up.Model.Car;
import com.govor.forza_set_up.Model.Track;
import com.govor.forza_set_up.Repository.CarRepository;
import com.govor.forza_set_up.Repository.TrackRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final CarRepository carRepository;
    private final TrackRepository trackRepository;

    @PostMapping("/car")
    public Car addCar(@RequestBody Car car) {
        return carRepository.save(car);
    }

    @PostMapping("/track")
    public Track addTrack(@RequestBody Track track) {
        return trackRepository.save(track);
    }
}