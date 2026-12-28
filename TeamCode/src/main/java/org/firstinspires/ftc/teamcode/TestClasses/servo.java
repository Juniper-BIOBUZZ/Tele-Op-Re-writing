package org.firstinspires.ftc.teamcode.TestClasses;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Servo;


public class servo extends LinearOpMode {
    public Servo servo;
    public static double position;
    @Override
    public void runOpMode() {
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        servo = hardwareMap.get(Servo.class, "servo");
        position = 0.0;
        waitForStart();
        while (opModeIsActive()){
            servo.setPosition(position);

            telemetry.addData("Current Position", position);
            telemetry.update();
        }
    }
}
