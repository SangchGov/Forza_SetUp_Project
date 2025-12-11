package com.govor.forza_set_up.Controller;

import com.govor.forza_set_up.Model.SetUp.BaseSetUp;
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
    public BaseSetUp getSetup(
            @RequestParam String track,
            @RequestParam String car
    ) {
        return setUpService.generateSimpleSetup(track, car);
    }
}