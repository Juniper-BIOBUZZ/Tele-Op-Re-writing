package org.firstinspires.ftc.teamcode.IntakeTransferTest;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DistanceSensor;

import org.firstinspires.ftc.teamcode.Core.MotorWrapper;
import org.firstinspires.ftc.teamcode.Core.SensorWrapper;
import org.firstinspires.ftc.teamcode.IntakeTransfer.IntakeLL;
import org.firstinspires.ftc.teamcode.IntakeTransfer.IntakeTransferFSM;

public class Intake extends LinearOpMode {
        private MotorWrapper intakeMotor;
        private boolean intakeOn;
        private SensorWrapper distanceSensor;
    @Override
    public void runOpMode() {
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        intakeMotor = new MotorWrapper(hardwareMap.get(DcMotor.class, "Intake"), 10); //get reaal ratio
        distanceSensor = new SensorWrapper(hardwareMap.get(DistanceSensor.class, "DistanceSensor"));
        waitForStart();
        while(opModeIsActive()){
            intakeMotor.setPower(1);
            intakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

            //Automated
            //if sensing less than threshold = 4 balls = stop intaking = stop intake
            if (distanceSensor.getDistance()<=20) { //MM btw, also this is a placeholder
                intakeMotor.setPower(0);
            } else {
                intakeMotor.setDirection(DcMotorSimple.Direction.FORWARD);
                intakeMotor.setPower(1);
            }


            //Manuals
            //toggle ejecting and intaking
            if (gamepad1.cross){
                if(intakeMotor.getDirection() == DcMotorSimple.Direction.FORWARD){
                    intakeMotor.setDirection(DcMotorSimple.Direction.REVERSE);
                } else {
                    intakeMotor.setDirection(DcMotorSimple.Direction.FORWARD);
                }
            }
            //toggle intake on and off
            if (gamepad1.circle){
                if(intakeMotor.getPower() != 0){
                    intakeMotor.setPower(0);
                    intakeOn = false;
                } else {
                    intakeMotor.setPower(1);
                    intakeOn = true;
                }
            }





            telemetry.addData("Intake On:", intakeOn);
            telemetry.addData("Intake Direction", intakeMotor.getDirection());
            telemetry.addData("Intake Power", intakeMotor.getPower());
            telemetry.update();

        }
    }
}