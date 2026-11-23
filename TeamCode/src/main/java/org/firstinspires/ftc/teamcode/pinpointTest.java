package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

@TeleOp(name = "All Encoders Test", group = "Diagnostics")
public class pinpointTest extends LinearOpMode {
    @Override
    public void runOpMode() {
        GoBildaPinpointDriver pinpoint;

        try {
            pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");
        } catch (Exception e) {
            telemetry.addData("Error", "One or more encoders not found! Check name pinpoint.");
            telemetry.update();
            waitForStart();
            return;
        }

        pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);

        pinpoint.setEncoderDirections(
                GoBildaPinpointDriver.EncoderDirection.FORWARD,
                GoBildaPinpointDriver.EncoderDirection.FORWARD
        );

        pinpoint.resetPosAndIMU();
        pinpoint.update();
        telemetry.addLine("Calibrating don't touch the robot");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            pinpoint.update();
            Pose2D pos = pinpoint.getPosition();
            telemetry.addData("Device Status", pinpoint.getDeviceStatus());
            telemetry.addData("X Encoder", pinpoint.getEncoderX());
            telemetry.addData("Y Encoder", pinpoint.getEncoderY());
            telemetry.addData("X Inches", pos.getX(DistanceUnit.INCH));
            telemetry.addData("Y Inches", pos.getY(DistanceUnit.INCH));
            telemetry.update();
        }
    }
}