package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp(name = "Strafe Encoder Test", group = "Diagnostics")
public class strafeEncoderTest extends LinearOpMode {
    @Override
    public void runOpMode() {
        DcMotorEx strafeEncoderMotor;

        try {

            strafeEncoderMotor = hardwareMap.get(DcMotorEx.class, "MDS");
        } catch (Exception e) {
            telemetry.addData("Error", "Motor not found in HardwareMap! Check name.");
            telemetry.update();
            waitForStart();
            return;
        }

        telemetry.addData("Status", "Ready. Push the robot strictly sideways to test.");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            int currentPosition = strafeEncoderMotor.getCurrentPosition();

            telemetry.addData("Configured Motor Port", "MDS");
            telemetry.addData("Encoder Ticks", currentPosition);
            telemetry.update();
        }
    }
}