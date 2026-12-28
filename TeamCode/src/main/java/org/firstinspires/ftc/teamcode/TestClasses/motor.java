package org.firstinspires.ftc.teamcode.TestClasses;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;

public class motor extends LinearOpMode {
    public DcMotorEx motor;
    public static double power;
    public  static DcMotorSimple.Direction direction;
    @Override
    public void runOpMode() {
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        motor = hardwareMap.get(DcMotorEx.class, "motor");
        power = 1.0;
        waitForStart();
        while (opModeIsActive()){
            motor.setPower(power);
            motor.setDirection(direction);

            telemetry.addData("Current Draw(Amps)", motor.getCurrent(CurrentUnit.AMPS));
            telemetry.addData("Power", power);
            telemetry.addData("Direction", motor.getDirection());
            telemetry.update();
        }
    }
}
