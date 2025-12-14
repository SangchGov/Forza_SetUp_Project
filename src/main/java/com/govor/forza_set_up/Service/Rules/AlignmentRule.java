package com.govor.forza_set_up.Service.Rules;

import com.govor.forza_set_up.Model.Car;
import com.govor.forza_set_up.Model.SetUp.AlignmentSetup;
import com.govor.forza_set_up.Model.Track;
import com.govor.forza_set_up.Service.SetupRule;
import org.springframework.stereotype.Service;

@Service
public class AlignmentRule implements SetupRule<AlignmentSetup> {

    @Override
    public AlignmentSetup calculate(Car car, Track track) {
        AlignmentSetup a = new AlignmentSetup();

        switch (car.getWheelDrive()) {
            case "RWD" -> {
                a.setCamberFront(-1.6f);
                a.setCamberRear(-1.3f);
            }
            case "FWD" -> {
                a.setCamberFront(-1.3f);
                a.setCamberRear(-1.6f);
            }
            case "AWD" -> {
                a.setCamberFront(-1.4f);
                a.setCamberRear(-1.4f);
            }
        }

        return a;
    }
}
