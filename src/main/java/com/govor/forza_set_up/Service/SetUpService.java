package com.govor.forza_set_up.Service;

import com.govor.forza_set_up.Model.Car;
import com.govor.forza_set_up.Model.SetupResponse;
import com.govor.forza_set_up.Model.Track;
import com.govor.forza_set_up.Service.Rules.AlignmentRule;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SetUpService {

    private final AlignmentRule alignmentRules;

    public SetupResponse generateSetup(Track track, Car car) {

        SetupResponse response = new SetupResponse();

        response.setAlignment(alignmentRules.calculate(car, track));

        return response;
    }
}
