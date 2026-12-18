package org.firstinspires.ftc.teamcode.IntakeTransfer;

import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

public class IntakeLL {

    public enum IntakeState {
        INTAKING,
        EJECTING,
        OFF
    }
    private IntakeState state = IntakeState.INTAKING;
    private double tolerance = 0.1;
    public IntakeState updateState(double power, DcMotorSimple.Direction direction) {
        if (Math.abs(power) <= tolerance) {
            state = IntakeState.OFF;
        } else if (direction == DcMotorSimple.Direction.FORWARD){ //Edit this based of truth
            state = IntakeState.INTAKING;
        } else {
            state = IntakeState.EJECTING;
        }
        return state;
    }
    public IntakeState getState() {
        return state;
    }

}
