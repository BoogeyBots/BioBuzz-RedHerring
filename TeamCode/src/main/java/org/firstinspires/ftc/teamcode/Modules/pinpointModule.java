package org.firstinspires.ftc.teamcode.Modules;

import android.util.Pair;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;

public class pinpointModule {
    public static void look(Follower follower, String alliance) {
        Pose current = follower.pose();
        double currentX = current.x(), currentY = current.y();
        double targetY = (currentX <= 72 ? 57 : 87);
        double targetX = ("RED".equalsIgnoreCase(alliance) ? 59 : 85) ; //Checks robot alliance :X axis, knows if it has to aim at red or blue hive : at rear or front hive
        double heading = Math.atan2(
                targetY - current.y(),
                targetX - current.x()
        );

        follower.hold(new Pose(current.x(), current.y(), heading));
    }
}

