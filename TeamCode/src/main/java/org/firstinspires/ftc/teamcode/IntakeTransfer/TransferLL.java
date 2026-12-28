package org.firstinspires.ftc.teamcode.IntakeTransfer;

public class TransferLL {

    public enum TransferState {
        Engaged,
        Disengaged
    }
    private TransferState state = TransferState.Disengaged;
    private double threshold = 0.1; //edit based of truth

    public TransferState updateState(double position) {
        if (position < threshold) { //Edit this based of truth
            state = TransferState.Disengaged;
        } else {
            state = TransferState.Engaged;
        }
        return state;
    }
    public TransferState getState() {
        return state;
    }
}
