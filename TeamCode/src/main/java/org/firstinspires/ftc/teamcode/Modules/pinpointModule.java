package org.firstinspires.ftc.teamcode.Modules;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;

public class pinpointModule {
    public static void look(Follower follower, String alliance) {
        Pose current = follower.pose();
        double currentX = current.x(), currentY = current.y();
        double targetY = (currentX <= 72 ? 57 : 87);
        double targetX = 0; //Checks robot alliance :X axis, knows if it has to aim at red or blue hive : at rear or front hive
        if (alliance.equalsIgnoreCase("BLUE")) targetX = 85;
        else if (alliance.equalsIgnoreCase("RED")) targetX = 59;
        else telemetry.addLine("Alliance not found");

        double heading = Math.atan2(
                targetY - current.y(),
                targetX - current.x()
        );

        follower.hold(new Pose(current.x(), current.y(), heading));
    }
}

