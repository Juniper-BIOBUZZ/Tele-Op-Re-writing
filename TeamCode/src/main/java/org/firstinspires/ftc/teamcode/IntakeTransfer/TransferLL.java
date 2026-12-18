package org.firstinspires.ftc.teamcode.IntakeTransfer;

public class TransferLL {

    public enum TransferState {
        Engaged,
        Disengaged
    }
    private TransferState state = TransferState.Disengaged;
    private double tolerance = 0.1;

    public TransferState updateState(double position) {
        if (position < tolerance) {
            state = TransferState.Disengaged; //Edit this based of truth
        } else {
            state = TransferState.Engaged;//Edit this based of truth
        }
        return state;
    }
    public TransferState getState() {
        return state;
    }
}
