package org.firstinspires.ftc.teamcode.IntakeTransfer;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.teamcode.Core.MotorWrapper;


public class IntakeFSM {
    public enum IntakeState {
        INTAKING,
        EJECTING,
        OFF
    }

    private IntakeState state = IntakeState.INTAKING;

    private IntakeLL intakeLL = new IntakeLL();
    private MotorWrapper Intake;
    private boolean autoStop;

    public IntakeFSM(HardwareMap hardwareMap) {
        Intake = new MotorWrapper(hardwareMap.get(DcMotorEx.class, "IntakeMotor"));
    }

    public IntakeState findTargetState(boolean dpadLeft, boolean dpadRight, boolean dpadDown, PollenSensingLL.PollenSensingState pollenState) {
        if (dpadLeft){ // Ejecting
            state = IntakeState.EJECTING;
        }
        if (dpadRight){// Intaking
            state = IntakeState.INTAKING;
        }
        if (dpadDown){
            state = IntakeState.OFF;
        }
        return state;
    }
    public void updateState(PollenSensingLL.PollenSensingState pollenState){
        if (pollenState == PollenSensingLL.PollenSensingState.FOUR && state == IntakeState.INTAKING) {
            state = IntakeState.OFF;
            autoStop= true;
        }
        else if (autoStop && pollenState != PollenSensingLL.PollenSensingState.FOUR) {
            state = IntakeState.INTAKING;
            autoStop = false;
        }
        intakeLL.updateState(Intake.getPower(), Intake.getDirection());
       switch (state) {
            case INTAKING:
                Intake.setPower(0.8);
                Intake.setDirection(DcMotorSimple.Direction.FORWARD);
                break;
            case EJECTING:
                Intake.setPower(0.5);
                Intake.setDirection(DcMotorSimple.Direction.REVERSE);
                break;
           case OFF:
                Intake.setPower(0);
                break;
        }
    }


    //getters:
    public IntakeState getState() {
        return state;
    }
    // _________________________________________
    // Motor Getters
    public IntakeLL.IntakeState getIntakeState() {
        return intakeLL.getState();
    }
    public double getIntakePower() {
        return Intake.getPower();
    }
    public double getIntakeMotorDraw() {
        return Intake.getCurrent();
    }
   }
