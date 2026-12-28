package org.firstinspires.ftc.teamcode.IntakeTransfer;

public class PollenSensingLL {

    public enum PollenSensingState {
        ZERO,
        ONE,
        TWO,
        THREE,
        FOUR,
        //just number of pollen in robot
    }
    private PollenSensingState state = PollenSensingState.ZERO;
    private double distanceTolerance = 5.0; //mm, change this based of truth
    //Edit all these distances based of truth

    private double D1 = 01;
    private double D2 = 02;
    private double D3 = 03;
    public double threshold = 1.0;



    public PollenSensingState updateState(double Distance1, double Distance2, double Distance3, double currentDraw) {
        if (currentDraw < threshold) {
            state = PollenSensingState.ZERO;
        }
        if (currentDraw > threshold) {
            state = PollenSensingState.ONE;
        }
        if (Math.abs(Distance1-D1) < distanceTolerance) {
            state = PollenSensingState.TWO;
        }
        if (Math.abs(Distance2-D2) < distanceTolerance) {
            state = PollenSensingState.THREE;
        }
        if (Math.abs(Distance3-D3) < distanceTolerance) {
            state = PollenSensingState.FOUR;
        }
        return state;
    }
    public PollenSensingState getState() {
        return state;
    }

}