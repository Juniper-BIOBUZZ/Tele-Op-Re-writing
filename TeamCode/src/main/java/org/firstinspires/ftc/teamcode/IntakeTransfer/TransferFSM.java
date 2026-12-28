package org.firstinspires.ftc.teamcode.IntakeTransfer;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Core.MotorWrapper;
import org.firstinspires.ftc.teamcode.Core.SensorWrapper;
import org.firstinspires.ftc.teamcode.Core.ServoWrapper;

public class TransferFSM {
    public enum TransferState {
        INTAKINGNOBALL,
        INTAKINGGEN,
        EJECTING,
        SHOOTINGSINGLE,
        SHOOTINGSUCCESIVE,
        SHOT,
        AlLSHOT
    }

    private TransferState state = TransferState.INTAKINGNOBALL;

    private EscalationLL escalationLL = new EscalationLL();
    private TransferLL transferLL = new TransferLL();
    private GateLL gateLL = new GateLL();
    private PollenSensingLL pollenSensingLL = new PollenSensingLL();
    private MotorWrapper Escalation;
    private ServoWrapper Gate;
    private ServoWrapper Transfer;
    private SensorWrapper DistanceSensor1;
    private SensorWrapper DistanceSensor2;
    private SensorWrapper DistanceSensor3;
    private ElapsedTime timer = new ElapsedTime();
    private ElapsedTime drawTimer = new ElapsedTime();
    private boolean oneball = false;
    private boolean isTimerStarted = false;
    private double transferEngageed = 1;
    private double transferDisengageed = 0;
    private double gateDown = 0.25;
    private double gateUp = 0.05;
    private double escalating = 0.8;




    public TransferFSM(HardwareMap hardwareMap) {
        Escalation = new MotorWrapper(hardwareMap.get(DcMotorEx.class, "EscalationMotor"));
        Escalation.setDirection(DcMotorSimple.Direction.FORWARD);
        Gate = new ServoWrapper(hardwareMap.get(Servo.class, "GateServo"));
        Transfer = new ServoWrapper(hardwareMap.get(Servo.class, "TransferServo"));
        DistanceSensor1 = new SensorWrapper(hardwareMap.get(DistanceSensor.class, "DistanceSensor1"));
        DistanceSensor2 = new SensorWrapper(hardwareMap.get(DistanceSensor.class, "DistanceSensor2"));
        DistanceSensor3 = new SensorWrapper(hardwareMap.get(DistanceSensor.class, "DistanceSensor3"));

    }

    public TransferState findTargetState(boolean leftBumper, boolean rightBumper, boolean dpadLeft, boolean dpadRight, boolean dPadUp) {
        if (dPadUp){//Intaking(1 Ball Already Intake)
            state = TransferState.INTAKINGGEN; //transfer motor on , gen is it not on(for other balls, thus "gen")
        }
        if (dpadRight){// Intaking(0 ball intake)
            state = TransferState.INTAKINGNOBALL;
        }
        if (leftBumper){ //Single Shots
            state = TransferState.SHOOTINGSINGLE;
        }
        if (rightBumper){ //Succesive Shots
            state = TransferState.SHOOTINGSUCCESIVE;
            shootingSuccesive();
        }
        if (dpadLeft){//ejecting
            state = TransferState.EJECTING;
        }
        return state;
    }
    public void CurrentDrawDetection(){
        oneball = false;
        if (Escalation.getCurrent() > pollenSensingLL.threshold) {
            if (!isTimerStarted) {
                drawTimer.reset();
                isTimerStarted = true;
            }

            if (drawTimer.seconds() >= 0.5) {
                oneball = true;
            }
        } else {
            isTimerStarted = false;
            oneball = false;
        }

    }
    public void updateState(){
        transferLL.updateState(Transfer.getPosition());
        gateLL.updateState(Gate.getPosition());
        escalationLL.updateState(Escalation.getPower());
        pollenSensingLL.updateState(DistanceSensor1.getDistance(),DistanceSensor2.getDistance(), DistanceSensor3.getDistance(), Escalation.getCurrent());

        switch (state) {
            case INTAKINGNOBALL:
                Escalation.setPower(escalating);
                Transfer.setPosition(transferDisengageed);
                CurrentDrawDetection();
                if (oneball){
                  state = TransferState.INTAKINGGEN;
                }
                break;
            case SHOOTINGSUCCESIVE:
                shootingSuccesive();
                if (pollenSensingLL.getState() == PollenSensingLL.PollenSensingState.ZERO) {
                    state = TransferState.AlLSHOT;
                }
                break;
            case SHOOTINGSINGLE:
                shootingSingle();
                state = TransferState.SHOT;
                break;
            case INTAKINGGEN:
                Escalation.setPower(0);
                Transfer.setPosition(transferDisengageed);
                CurrentDrawDetection();
                if (!oneball){
                    state = TransferState.INTAKINGNOBALL;
                }
                break;
            case EJECTING:
                Escalation.setPower(-0.8);
                Transfer.setPosition(transferEngageed);
                break;
            case SHOT:
            case AlLSHOT:
                break;
        }
    }
    public void shootingSingle() {
            Escalation.setPower(escalating);
            timer.reset();
            while (timer.milliseconds() < 1500) {
                Gate.setPosition(gateUp);
            }
            Gate.setPosition(gateDown);
            Escalation.setPower(0);
            timer.reset();
            while (timer.milliseconds()< 1500){
                Transfer.setPosition(transferEngageed);
            }
            Transfer.setPosition(transferDisengageed);
            pollenSensingLL.updateState(DistanceSensor1.getDistance(),DistanceSensor2.getDistance(), DistanceSensor3.getDistance(), Escalation.getCurrent());


            //escalation on, gate open and release(wait a bit), gate close, escalation off, transfer lock(engage)
            //then let balls move up and then transfer unlock(disengage)

    }

    public void shootingSuccesive(){
        Escalation.setPower(escalating);
        while (pollenSensingLL.getState() != PollenSensingLL.PollenSensingState.ZERO){
            Transfer.setPosition(transferEngageed);
            Gate.setPosition(gateUp);
            pollenSensingLL.updateState(DistanceSensor1.getDistance(), DistanceSensor2.getDistance(), DistanceSensor3.getDistance(), Escalation.getCurrent());
        }
        Gate.setPosition(gateDown);
        Transfer.setPosition(transferDisengageed);
        Escalation.setPower(0);
        state = TransferState.SHOT;
        //escalation charges up and transfer locks, and then gate opens
    }

    //getters:
    public TransferState getState() {
        return state;
    }
    // _________________________________________
    // Motor Getters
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

