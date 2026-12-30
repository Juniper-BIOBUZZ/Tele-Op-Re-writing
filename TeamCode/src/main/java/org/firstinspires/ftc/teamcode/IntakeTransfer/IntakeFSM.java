package org.firstinspires.ftc.teamcode.IntakeTransfer;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Core.MotorWrapper;
import org.firstinspires.ftc.teamcode.Core.ServoWrapper;


public class IntakeFSM {
    public enum IntakeState {
        INTAKINGFB,
        INTAKINGnoFB,
        EJECTING,
        OFF
    }

    private IntakeState state = IntakeState.INTAKINGnoFB;
    private IntakeState lastIntakeState = IntakeState.INTAKINGnoFB; // <-- ADD THIS LINE

    private IntakeLL intakeLL = new IntakeLL();
    private FlowerBarLL flowerBarLL = new FlowerBarLL();
    private MotorWrapper Intake;
    private ServoWrapper FBSL;
    private ServoWrapper FBSR;
    private boolean autoStop;

    public IntakeFSM(HardwareMap hardwareMap) {
        Intake = new MotorWrapper(hardwareMap.get(DcMotorEx.class, "IntakeMotor"));
        FBSL = new ServoWrapper(hardwareMap.get(Servo.class, "FBSL"));
        FBSR = new ServoWrapper(hardwareMap.get(Servo.class, "FBSR"));
    }

    public IntakeState findTargetState(boolean cross, boolean dpadLeft, boolean dpadRight, boolean dpadDown, PollenSensingLL.PollenSensingState pollenState) {
        if (dpadLeft){ // Ejecting
            state = IntakeState.EJECTING;
        }
        if (dpadRight){// Intaking
            state = IntakeState.INTAKINGnoFB;
            lastIntakeState = state;
        }
        if (dpadDown){ //off
            state = IntakeState.OFF;
        }
        if (cross){ //intaking with flower bar
            state = IntakeState.INTAKINGFB;
            lastIntakeState = state;
        }
        return state;
    }
    public void updateState(PollenSensingLL.PollenSensingState pollenState){
        if (pollenState == PollenSensingLL.PollenSensingState.FOUR &&
                (state == IntakeState.INTAKING || state == IntakeState.INTAKINGFB || state == IntakeState.INTAKINGnoFB)) {
            state = IntakeState.OFF;
            autoStop = true;
        }
        else if (autoStop && pollenState != PollenSensingLL.PollenSensingState.FOUR) {
            state = lastIntakeState;
            autoStop = false;
        }
        intakeLL.updateState(Intake.getPower(), Intake.getDirection());
        flowerBarLL.updateState(FBSL.getPosition(), FBSR.getPosition());
       switch (state) {
            case EJECTING:
                Intake.setPower(0.5);
                Intake.setDirection(DcMotorSimple.Direction.REVERSE);
                break;
           case OFF:
                Intake.setPower(0);
                break;
           case INTAKINGFB:
               FBSL.setPosition(0.8);//Change with truth
               FBSR.setPosition(0.2);//Change with truth
               Intake.setPower(0.8);
               Intake.setDirection(DcMotorSimple.Direction.FORWARD);
               break;
           case INTAKINGnoFB:
               FBSL.setPosition(0.2); //Change with truth
               FBSR.setPosition(0.8);//Change with truth
               Intake.setPower(0.8);
               Intake.setDirection(DcMotorSimple.Direction.FORWARD);
               break;
       }
    }


    //getters:
    public IntakeState getIntakeState() {
        return state;
    }
    public IntakeLL.IntakeLLState getIntakeLLState() {
        return intakeLL.getState();
    }
    public FlowerBarLL.FlowerBarState getFlowerBarState() {return flowerBarLL.getState();}
    // _________________________________________
    // Motor Getters
    public double getIntakePower() {
        return Intake.getPower();
    }
    public double getIntakeMotorDraw() {
        return Intake.getCurrent();
    }
    //Servo Getters
    public double getFBSRposition(){return FBSR.getPosition();}
    public double getFBSLposition(){return FBSL.getPosition();}
   }
