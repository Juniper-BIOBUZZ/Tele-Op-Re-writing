package org.firstinspires.ftc.teamcode.TestClasses;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;


public class sensing extends LinearOpMode {
    public DistanceSensor DS1;
    public double distance1;
    public DistanceSensor DS2;
    public double distance2;
    public DistanceSensor DS3;
    public double distance3;
    public Servo servo;
    public static double position;
    public DcMotorEx motor;
    public static double power;
    public  static DcMotorSimple.Direction direction;

    public double distanceThreshold = 20;
    //get from teniola(if he has his stuff done), add a built-in tolerance into this threshold
    public double ampsThreshold = 5;
    //need to get actual thresholds, add a built-in tolerance into this threshold.
    public double currentAmps;

    public boolean ball1 = false;
    public boolean ball2 = false;
    public boolean ball3 = false;
    public boolean ball4 = false;

    public String state = "Zero";
    @Override
    public void runOpMode(){
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        DS1 = hardwareMap.get(DistanceSensor.class, "DS1");
        DS2 = hardwareMap.get(DistanceSensor.class, "DS2");
        DS3 = hardwareMap.get(DistanceSensor.class, "DS3");
        servo = hardwareMap.get(Servo.class, "servo");
        position = 0.0;
        motor = hardwareMap.get(DcMotorEx.class, "motor");
        power = 1.0;
        waitForStart();
        while (opModeIsActive()){
            distance1 = DS1.getDistance(DistanceUnit.MM);
            distance2 = DS2.getDistance(DistanceUnit.MM);
            distance3 = DS3.getDistance(DistanceUnit.MM);
            motor.setPower(power);
            motor.setDirection(direction);
            servo.setPosition(position);
            currentAmps = motor.getCurrent(CurrentUnit.AMPS);

            ball1 = currentAmps > ampsThreshold;
            ball2 = distance3 < distanceThreshold;
            ball3 = distance2 < distanceThreshold;
            ball4 = distance1 < distanceThreshold;

            if(ball1){
                state = "One";
                if (ball2){
                    state = "Two";
                    if (ball3){
                        state = "Three";
                        if (ball4){
                            state = "Four";
                        }
                    }
                }
            } else {
                state = "Zero";
            }


            telemetry.addData("# of Balls", state);
            telemetry.addData("Current Draw(Amps)", currentAmps);
            telemetry.addData("Power", power);
            telemetry.addData("Direction", motor.getDirection());
            telemetry.addData("Current Position", position);


        }
    }
}
