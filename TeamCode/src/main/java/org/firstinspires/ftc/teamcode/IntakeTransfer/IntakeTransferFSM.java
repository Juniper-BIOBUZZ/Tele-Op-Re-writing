package org.firstinspires.ftc.teamcode.IntakeTransfer;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.Core.MotorWrapper;
import org.firstinspires.ftc.teamcode.Core.SensorWrapper;
import org.firstinspires.ftc.teamcode.Core.ServoWrapper;

public class IntakeTransferFSM {
    public enum IntakeTransferState {
        INTAKING,
        EJECTING,
        SHOOTING,
        SHOT
    }

    private IntakeTransferState state = IntakeTransferState.INTAKING;

    private IntakeLL intakeLL = new IntakeLL();
    private EscalationLL escalationLL = new EscalationLL();
    private TransferLL transferLL = new TransferLL();
    private GateLL gateLL = new GateLL();
    private PollenSensingLL pollenSensingLL = new PollenSensingLL();
    private MotorWrapper Intake;
    private MotorWrapper Escalation;
    private ServoWrapper Gate;
    private ServoWrapper Transfer;
    private SensorWrapper DistanceSensor1;
    private SensorWrapper DistanceSensor2;
    private SensorWrapper DistanceSensor3;
    private ElapsedTime timer = new ElapsedTime();

    public IntakeTransferFSM(HardwareMap hardwareMap) {
        //change ratios based on truth - remove if ratios are not needed
        Intake = new MotorWrapper(hardwareMap.get(DcMotorEx.class, "IntakeMotor"), 10);
        Escalation = new MotorWrapper(hardwareMap.get(DcMotorEx.class, "EscalationMotor"), 10);
        Gate = new ServoWrapper(hardwareMap.get(Servo.class, "GateServo"));
        Transfer = new ServoWrapper(hardwareMap.get(Servo.class, "TransferServo"));
        DistanceSensor1 = new SensorWrapper(hardwareMap.get(DistanceSensor.class, "DistanceSensor1"));
        DistanceSensor2 = new SensorWrapper(hardwareMap.get(DistanceSensor.class, "DistanceSensor2"));
        DistanceSensor3 = new SensorWrapper(hardwareMap.get(DistanceSensor.class, "DistanceSensor3"));

    }

    public IntakeTransferState findTargetState(boolean cross, boolean triangle, boolean leftBumper, boolean rightBumper) {
        if (cross){ // Ejecting
            state = IntakeTransferState.EJECTING;
        }
        if (triangle){// Intaking
            state = IntakeTransferState.INTAKING;
        }
        if (leftBumper){//Single Shots
            state = IntakeTransferState.SHOOTING;
            shootingSingle();
        }
        if (rightBumper){//Succesive Shots
            state = IntakeTransferState.SHOOTING;
            shootingSuccesive();
        }
        updateState();
        return state;
    }
    public void updateState(){
        intakeLL.updateState(Intake.getPower(), Intake.getDirection());
        transferLL.updateState(Transfer.getPosition());
        gateLL.updateState(Gate.getPosition());
        escalationLL.updateState(Escalation.getPower());
        pollenSensingLL.updateState(DistanceSensor1.getDistance(),DistanceSensor2.getDistance(), DistanceSensor3.getDistance(), 0.0);
        //get real current draw thing-like make the thing and get it
        switch (state) {
            case INTAKING:
                Intake.setPower(1);
                Intake.setDirection(DcMotorSimple.Direction.FORWARD);
                break;
            case EJECTING:
                Intake.setPower(0.5);
                Intake.setDirection(DcMotorSimple.Direction.REVERSE);
                break;
            case SHOOTING:
                if (pollenSensingLL.getState() == PollenSensingLL.PollenSensingState.ZERO) {
                    state = IntakeTransferState.SHOT;
                }
                break;
            case SHOT:
                break;
        }
    }
    public void shootingSingle() {
            Escalation.setPower(1);
            timer.reset();
            while (timer.milliseconds() < 1500) {
                Gate.setPosition(1); //update with truth -"open"
            }
            Gate.setPosition(0); //update with truth -"closed"
            Escalation.setPower(0);
            timer.reset();
            while (timer.milliseconds()< 1500){
                Transfer.setPosition(1); //update with truth-"Engaged"
            }
            Transfer.setPosition(0); //update with truth-"disengaged"
            pollenSensingLL.updateState(DistanceSensor1.getDistance(),DistanceSensor2.getDistance(), DistanceSensor3.getDistance(), 0.0);
            //get real current draw thing-like make the thing and get it
            //escalation on, gate open and release(wait a bit), gate close, escalation off, transfer lock(engage)
            //then let balls move up and then transfer unlock(disengage)

    }
    public void shootingSuccesive(){
        Escalation.setPower(1); //update with truth
        while (pollenSensingLL.getState() != PollenSensingLL.PollenSensingState.ZERO){
            Transfer.setPosition(1); //update with truth - "engaged"
            Gate.setPosition(1); //update with truth -"open"
        }
        Gate.setPosition(0); //update with truth-"closed"
        Transfer.setPosition(0); //update with truth-"disengaged"
        Escalation.setPower(0);
        state = IntakeTransferState.SHOT;
        //escalation charges up and transfer locks, and then gate opens
    }

    //getters:
    public IntakeTransferState getState() {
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
    public EscalationLL.EscalationState getEscalationState() {
        return escalationLL.getState();
    }
    public double getEscalationPower() {
        return Escalation.getPower();
    }
    public double getEscalationMotorDraw() {
        return Escalation.getCurrent();
    }
    //____________________________________________________
    // Servo Getters
    public TransferLL.TransferState getTransferState() {
        return transferLL.getState();
    }
    public double getTransferPosition() {
        return Transfer.getPosition();
    }
    public GateLL.GateState getGateState() {
        return gateLL.getState();
    }
    public double getGatePosition() {
        return Gate.getPosition();
    }
    //___________________________________________________
    // Sensor Getters
    public PollenSensingLL.PollenSensingState getPollenSensingState() {
        return pollenSensingLL.getState();
    }
    public double getDistance1() {
        return DistanceSensor1.getDistance();
    }
    public double getDistance2() {
        return DistanceSensor2.getDistance();
    }
    public double getDistance3() {
        return DistanceSensor3.getDistance();
    }
}

