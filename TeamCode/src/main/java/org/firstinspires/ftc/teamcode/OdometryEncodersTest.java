package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp(name = "Odometry Encoders Test")
public class OdometryEncodersTest extends LinearOpMode {
    @Override
    public void runOpMode() {
        DcMotorEx leftEncoderMotor;
        DcMotorEx rightEncoderMotor;
        DcMotorEx strafeEncoderMotor;

        try {
            leftEncoderMotor = hardwareMap.get(DcMotorEx.class, "MDF");
            rightEncoderMotor = hardwareMap.get(DcMotorEx.class, "MSF");
            strafeEncoderMotor = hardwareMap.get(DcMotorEx.class, "MDS");
        } catch (Exception e) {
            telemetry.addData("Error", "One or more encoder ports not found in HardwareMap! Check MDF, MSF, MDS.");
            telemetry.addData("Details", e.getMessage());
            telemetry.update();
            waitForStart();
            return;
        }

        telemetry.addData("Status", "Ready. Push the robot forward, sideways, and rotate to test.");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            int leftTicks = leftEncoderMotor.getCurrentPosition();
            int rightTicks = rightEncoderMotor.getCurrentPosition();
            int strafeTicks = strafeEncoderMotor.getCurrentPosition();

            telemetry.addData("Left Encoder (MDF)", leftTicks);
            telemetry.addData("Right Encoder (MSF)", rightTicks);
            telemetry.addData("Strafe Encoder (MDS)", strafeTicks);
            telemetry.update();
        }
    }
}