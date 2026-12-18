package org.firstinspires.ftc.teamcode.Core;

import com.qualcomm.robotcore.hardware.DistanceSensor;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class SensorWrapper {
    private final DistanceSensor distanceSensor;

    public SensorWrapper(DistanceSensor distanceSensor) {
        this.distanceSensor = distanceSensor;
    }
    public double getDistance(){
       return distanceSensor.getDistance(DistanceUnit.MM);
    }
}
