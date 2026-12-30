package org.firstinspires.ftc.teamcode.IntakeTransfer;


import com.qualcomm.robotcore.hardware.DcMotorSimple;

public class IntakeLL {

    public enum IntakeLLState {
        INTAKING,
        EJECTING,
        OFF
    }
    private IntakeLLState state = IntakeLLState.INTAKING;
    public IntakeState updateState(double power, DcMotorSimple.Direction direction) {
        if (Math.abs(power) <= 0.1) {
            state = IntakeState.OFF;
        } else if (direction == DcMotorSimple.Direction.FORWARD){
            state = IntakeLLState.INTAKING;
        } else {
            state = IntakeLLState.EJECTING;
        }
        return state;
    }
    public IntakeLLState getState() {
        return state;
    }

}
