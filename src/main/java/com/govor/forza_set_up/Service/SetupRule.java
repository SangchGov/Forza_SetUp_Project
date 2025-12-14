package com.govor.forza_set_up.Service;

import com.govor.forza_set_up.Model.Car;
import com.govor.forza_set_up.Model.Track;

public interface SetupRule<T> {
    T calculate(Car car, Track track);
}
