package org.firstinspires.ftc.teamcode.Test;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DistanceSensor;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class sensor extends LinearOpMode {
    public DistanceSensor DS1;
    public double distance1;
    public DistanceSensor DS2;
    public double distance2;
    public DistanceSensor DS3;
    public double distance3;
    @Override
    public void runOpMode() {
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        DS1 = hardwareMap.get(DistanceSensor.class, "DS1");
        DS2 = hardwareMap.get(DistanceSensor.class, "DS2");
        DS3 = hardwareMap.get(DistanceSensor.class, "DS3");

        waitForStart();
        while (opModeIsActive()){
            distance1 = DS1.getDistance(DistanceUnit.MM);
            distance2 = DS2.getDistance(DistanceUnit.MM);
            distance3 = DS3.getDistance(DistanceUnit.MM);

            telemetry.addData("Distance 1(MM)(Lowest): ", distance1);
            telemetry.addData("Distance 2(MM)(Middle): ", distance2);
            telemetry.addData("Distance3(MM)(Highest): ", distance3);
            telemetry.update();
        }
    }
}
