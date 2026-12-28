package org.firstinspires.ftc.teamcode.IntakeTransfer;

public class GateLL {

    public enum GateState {
        CLOSED,
        OPEN
    }
    private GateState state = GateState.CLOSED;
    private double tolerance = 0.03;

    public GateState updateState(double position) {
        if (Math.abs(position-0.25) < tolerance) {
            state = GateState.CLOSED;
        } else {
            state = GateState.OPEN;
        }
        return state;
    }
    public GateState getState() {
        return state;
    }
}