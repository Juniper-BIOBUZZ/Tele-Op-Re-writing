package org.firstinspires.ftc.teamcode.Core;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

public class MotorWrapper {
    private final DcMotor DcMotor;
    private double ratio;

    public MotorWrapper(DcMotor DcMotor, double ratio) {
        this.DcMotor = DcMotor;
        this.ratio = ratio;
    }

    public void setDirection(DcMotor.Direction direction) {
        DcMotor.setDirection(direction);
    }

    public DcMotorSimple.Direction getDirection(){
        return DcMotor.getDirection();
    }

    public void setPower(double power) {
        DcMotor.setPower(power);
    }
    public double getPower() {
        return DcMotor.getPower();
    }

    public void setZeroPowerBehavior(DcMotor.ZeroPowerBehavior zeroPowerBehavior) {
        DcMotor.setZeroPowerBehavior(zeroPowerBehavior);
    }
}