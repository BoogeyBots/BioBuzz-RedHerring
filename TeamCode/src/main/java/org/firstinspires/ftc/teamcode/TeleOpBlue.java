package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.Modules.pinpointModule;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp(name = "TeleOp Blue")
public class TeleOpBlue extends OpMode {

    private Follower follower;

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);

        // Update x, y, and headingDeg to match where your robot actually sits at INIT
        follower.setPose(new Pose(0, 0, Math.toRadians(0)));
    }

    @Override
    public void loop() {
        if (gamepad1.right_trigger > 0) {
            pinpointModule.look(follower, "BLUE");
        } else if (gamepad1.b) {
            pinpointModule.reset(follower);
        } else {
            follower.manual(
                    -gamepad1.left_stick_y,
                    -gamepad1.left_stick_x,
                    -gamepad1.right_stick_x
            );
        }

        follower.update();

        Pose current = follower.pose();
        telemetry.addData("Aiming (B)", gamepad1.b);
        telemetry.addData("X", current.x());
        telemetry.addData("Y", current.y());
        telemetry.addData("Heading (deg)", Math.toDegrees(current.heading()));
        telemetry.update();
    }
}