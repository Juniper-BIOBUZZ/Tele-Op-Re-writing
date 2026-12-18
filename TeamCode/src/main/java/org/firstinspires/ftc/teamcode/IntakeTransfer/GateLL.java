package org.firstinspires.ftc.teamcode.IntakeTransfer;

public class GateLL {

    public enum GateState {
        CLOSED,
        OPEN
    }
    private GateState state = GateState.CLOSED;
    private double tolerance = 0.1;

    public GateState updateState(double position) {
        if (position < tolerance) {
            state = GateState.CLOSED; //Edit this based of truth
        } else {
            state = GateState.OPEN;//Edit this based of truth
        }
        return state;
    }
    public GateState getState() {
        return state;
    }
}