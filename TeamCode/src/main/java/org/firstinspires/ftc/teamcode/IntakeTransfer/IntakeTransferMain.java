package org.firstinspires.ftc.teamcode.IntakeTransfer;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

public class IntakeTransferMain extends LinearOpMode {
    private TransferFSM transferFSM;
    private IntakeFSM intakeFSM;
    @Override
    public void runOpMode(){
        transferFSM = new TransferFSM(hardwareMap);
        intakeFSM = new IntakeFSM(hardwareMap);
        waitForStart();
        while(opModeIsActive()){
            telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

            transferFSM.findTargetState(gamepad1.left_bumper, gamepad1.right_bumper, gamepad1.dpad_left, gamepad1.dpad_right, gamepad1.dpad_up);
            transferFSM.updateState();

            PollenSensingLL.PollenSensingState pollenState = transferFSM.getPollenSensingState();
            intakeFSM.findTargetState(gamepad1.dpad_left, gamepad1.dpad_right, gamepad1.dpad_down, pollenState);
            intakeFSM.updateState(pollenState);

            /* CONTROLS:
            DpadLeft = Intake -> Ejecting + Transfer -> Ejecting
            DpadRight = Intake -> Intaking + Transfer -> No Ball Intake
            DpadUp = Transfer -> General Intake(already 1 ball)
            DpadDown = Intake -> Off
            LeftBumper = Single Shooting
            RightBumper = Successive Shooting

             */
            telemetry.addData("Intake FSM State", intakeFSM.getState());
            telemetry.addData("Transfer FSM State", transferFSM.getState());

            telemetry.addLine("________INTAKE TELEMETRY________");
            telemetry.addData("Intake State", intakeFSM.getIntakeState());
            telemetry.addData("Intake Power", intakeFSM.getIntakePower());
            telemetry.addData("Intake Motor Current Draw:", intakeFSM.getIntakeMotorDraw());

            telemetry.addLine("________TRANSFER TELEMETRY________");
            telemetry.addData("Escalation State", transferFSM.getEscalationState());
            telemetry.addData("Escalation Power", transferFSM.getEscalationPower());
            telemetry.addData("Escalation Motor Current Draw:", transferFSM.getEscalationMotorDraw() );
            telemetry.addData("Transfer State", transferFSM.getTransferState());
            telemetry.addData("Transfer Position", transferFSM.getTransferPosition());

            telemetry.addLine("________SHOOTING TELEMETRY________");
            telemetry.addData("Gate State", transferFSM.getGateState());
            telemetry.addData("Gate Position", transferFSM.getGatePosition());
            telemetry.addData("Pollen Sensing State", transferFSM.getPollenSensingState());
            telemetry.addData("Distance 1 (mm)", transferFSM.getDistance1());
            telemetry.addData("Distance 2 (mm)", transferFSM.getDistance2());
            telemetry.addData("Distance 3 (mm)", transferFSM.getDistance3());

            telemetry.update();
        }
    }
}
