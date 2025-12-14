package com.govor.forza_set_up.Controller;

import com.govor.forza_set_up.Model.Car;
import com.govor.forza_set_up.Model.SetupResponse;
import com.govor.forza_set_up.Model.Track;
import com.govor.forza_set_up.Service.SetUpService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/setup")
@RequiredArgsConstructor
public class SetUpController {

    private final SetUpService setUpService;

    @GetMapping
    public SetupResponse getSetup(
            @RequestParam Track track,
            @RequestParam Car car
    ) {
        return setUpService.generateSetup(track, car);
    }
}