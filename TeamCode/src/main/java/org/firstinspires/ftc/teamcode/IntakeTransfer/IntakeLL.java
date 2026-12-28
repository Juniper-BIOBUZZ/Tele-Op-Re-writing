package org.firstinspires.ftc.teamcode.IntakeTransfer;


import com.qualcomm.robotcore.hardware.DcMotorSimple;

public class IntakeLL {

    public enum IntakeState {
        INTAKING,
        EJECTING,
        OFF
    }
    private IntakeState state = IntakeState.INTAKING;
    public IntakeState updateState(double power, DcMotorSimple.Direction direction) {
        if (Math.abs(power) <= 0.1) {
            state = IntakeState.OFF;
        } else if (direction == DcMotorSimple.Direction.FORWARD){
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
