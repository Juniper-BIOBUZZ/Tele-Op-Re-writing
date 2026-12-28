package org.firstinspires.ftc.teamcode.Core;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;

public class MotorWrapper {
    private final DcMotorEx DcMotor;

    public MotorWrapper(DcMotorEx DcMotor) {
        this.DcMotor = DcMotor;

    }

    public void setDirection(DcMotorEx.Direction direction) {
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
    public double getCurrent(){
        return DcMotor.getCurrent(CurrentUnit.AMPS);
    }
    public void setZeroPowerBehavior(DcMotor.ZeroPowerBehavior zeroPowerBehavior) {
        DcMotor.setZeroPowerBehavior(zeroPowerBehavior);
    }
}