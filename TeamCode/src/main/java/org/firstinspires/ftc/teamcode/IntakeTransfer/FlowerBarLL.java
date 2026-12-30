package org.firstinspires.ftc.teamcode.IntakeTransfer;

public class FlowerBarLL {
    public enum FlowerBarState {
            UP,
            DOWN
    }
    private FlowerBarState state = FlowerBarState.UP;
    private double LupPosition = 0.2; //change with truth
    private double RupPosition = 0.8; //change with truth
    private double tolerance = 0.05;

    public FlowerBarState updateState(double FBSLpos, double FBSRpos) {
        if ((Math.abs(FBSLpos-LupPosition) < tolerance) && (Math.abs(FBSRpos-RupPosition) < tolerance)) {
                state = FlowerBarState.UP;
            } else {
                state = FlowerBarState.DOWN;
            }
            return state;
        }
    public FlowerBarState getState() {
            return state;
        }
}
