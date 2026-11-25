package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;

public class aimBasket {
    public static void aim(Follower follower, double targetX, double targetY) {
        Pose current = follower.pose();

        double heading = Math.atan2(
                targetY - current.y(),
                targetX - current.x()
        );

        follower.hold(new Pose(current.x(), current.y(), heading));
    }
}

