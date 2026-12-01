package org.firstinspires.ftc.teamcode.Modules;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;

public class pinpointModule {
    public static void look(Follower follower, String alliance) {
        if (follower == null) return;

        Pose current = follower.pose();
        double currentX = current.x();
        double currentY = current.y();

        double targetY = (currentX <= 72.0) ? 57.0 : 87.0;
        double targetX;

        if ("BLUE".equalsIgnoreCase(alliance)) {
            targetX = 85.0;
        } else if ("RED".equalsIgnoreCase(alliance)) {
            targetX = 59.0;
        } else {
            if (telemetry != null) {
                telemetry.addLine("Alliance not found");
            }
            return;
        }

        double heading = Math.atan2(
                targetY - currentY,
                targetX - currentX
        );

        follower.hold(new Pose(currentX, currentY, heading));
    }
}