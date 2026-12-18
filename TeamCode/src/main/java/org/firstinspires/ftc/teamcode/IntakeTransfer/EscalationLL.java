package org.firstinspires.ftc.teamcode.IntakeTransfer;

public class EscalationLL {

    public enum EscalationState {
        ON,
        OFF
    }
    private EscalationState state = EscalationState.OFF;
    private double tolerance = 0.1;
    public EscalationState updateState(double power) {
        if (Math.abs(power) <= tolerance) {
            state = EscalationState.OFF;
        } else { //Edit this based of truth
            state = EscalationState.ON;
        }
        return state;
    }
    public EscalationState getState() {
        return state;
    }
}
