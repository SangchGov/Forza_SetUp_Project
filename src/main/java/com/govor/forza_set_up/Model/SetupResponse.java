package com.govor.forza_set_up.Model;

import com.govor.forza_set_up.Model.SetUp.*;
import lombok.Data;

@Data
public class SetupResponse {

    private WheelsSetUp wheels;
    private GearingSetup gearing;
    private AlignmentSetup alignment;
    private AntiRollbarSetup antiRollbar;
    private SpringsSetup springs;
    private DampingSetup damping;
    private SuspensionGeometrySetup suspensionGeometry;
    private AeroSetup aero;
    private BrakesSetup brakes;
    private EngineSetup engine;

    public SetupResponse() {
        this.wheels = new WheelsSetUp();
        this.gearing = new GearingSetup();
        this.alignment = new AlignmentSetup();
        this.antiRollbar = new AntiRollbarSetup();
        this.springs = new SpringsSetup();
        this.damping = new DampingSetup();
        this.suspensionGeometry = new SuspensionGeometrySetup();
        this.aero = new AeroSetup();
        this.brakes = new BrakesSetup();
        this.engine = new EngineSetup();
    }
}