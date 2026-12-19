package org.firstinspires.ftc.teamcode.IntakeTransfer;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

public class IntakeTransferMain extends LinearOpMode {
    private IntakeTransferFSM intakeTransferFSM;
    @Override
    public void runOpMode(){
        intakeTransferFSM = new IntakeTransferFSM(hardwareMap);
        waitForStart();
        while(opModeIsActive()){
            telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
            intakeTransferFSM.findTargetState(gamepad1.cross, gamepad1.triangle, gamepad1.left_bumper, gamepad1.right_bumper);
            intakeTransferFSM.updateState();

            telemetry.addData("FSM State", intakeTransferFSM.getState());

            telemetry.addLine("________INTAKE TELEMETRY________");
            telemetry.addData("Intake State", intakeTransferFSM.getIntakeState());
            telemetry.addData("Intake Power", intakeTransferFSM.getIntakePower());
            telemetry.addData("Escalation Motor Current Draw:",intakeTransferFSM.getIntakeMotorDraw());

            telemetry.addLine("________TRANSFER TELEMETRY________");
            telemetry.addData("Escalation State", intakeTransferFSM.getEscalationState());
            telemetry.addData("Escalation Power", intakeTransferFSM.getEscalationPower());
            telemetry.addData("Escalation Motor Current Draw:",intakeTransferFSM.getEscalationMotorDraw() );
            telemetry.addData("Transfer State", intakeTransferFSM.getTransferState());
            telemetry.addData("Transfer Position", intakeTransferFSM.getTransferPosition());

            telemetry.addLine("________SHOOTING TELEMETRY________");
            telemetry.addData("Gate State", intakeTransferFSM.getGateState());
            telemetry.addData("Gate Position", intakeTransferFSM.getGatePosition());
            telemetry.addData("Pollen Sensing State", intakeTransferFSM.getPollenSensingState());
            telemetry.addData("Distance 1 (mm)", intakeTransferFSM.getDistance1());
            telemetry.addData("Distance 2 (mm)", intakeTransferFSM.getDistance2());
            telemetry.addData("Distance 3 (mm)", intakeTransferFSM.getDistance3());

            telemetry.update();
        }
    }
}
