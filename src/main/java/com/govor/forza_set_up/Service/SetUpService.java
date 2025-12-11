package com.govor.forza_set_up.Service;

import com.govor.forza_set_up.Model.SetUp.BaseSetUp;
import org.springframework.stereotype.Service;

@Service
public class SetUpService {

    public BaseSetUp generateSimpleSetup(String track, String car) {

        BaseSetUp setUp = new BaseSetUp();
        setUp.setAero(5.0f);
        setUp.setCaster(3.0f);

        return setUp;
    }
}
