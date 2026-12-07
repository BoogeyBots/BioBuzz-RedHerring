package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.Encoder;
import com.pedropathing.revhub.localizers.RevHubIMU;
import com.pedropathing.revhub.localizers.TwoWheelConfig;
import com.pedropathing.revhub.localizers.TwoWheelLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

import java.util.OptionalDouble;

public class Constants {


    public static Follower create(HardwareMap h) {

        return new Follower(
                new TwoWheelLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );    }
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("MSF");
        c.frontRightName.set("MDF");
        c.backLeftName.set("MSS");
        c.backRightName.set("MDS");
        c.frontLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.REVERSE);
    });

    public static TwoWheelConfig localizerConfig = new TwoWheelConfig(c -> {
        c.xPodName.set("MSF");
        c.yPodName.set("MDS");
        c.imuName.set("imu");
        c.xPodOffset.set(-2.05810028371732);
        c.yPodOffset.set(1.6753285909538196);
        c.forwardTicksToInches.set(0.0019429835844231112);
        c.strafeTicksToInches.set(0.007325252637199169);
        c.xPodDirection.set(Encoder.REVERSE);
        c.yPodDirection.set(Encoder.REVERSE);
        c.imu.set(new RevHubIMU(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
                RevHubOrientationOnRobot.UsbFacingDirection.UP
        )));
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.24034472608512003);
                Controller secondaryTranslationalForward = Controller.proportional(0.0888009541590928);
                Controller primaryTranslationalLateral = Controller.proportional(0.3184149305985624);
                Controller secondaryTranslationalLateral = Controller.proportional(0.11764580865252537);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.0167597274402004));
                c.brake.set(Controller.proportionalFeedforward(0.014245768324170339));

                c.headingFeedback.set(Controller.proportional(44.5716282362957));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.04704849706578848, 0.014116758084212378));

                c.linearBrakeCoefficients.set(Matrix.diag(0.03406659428977237, -0.003405932457825839));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.00415724797816256, 0.0015415777560956784));

                c.maxAchievableForwardVelocity.set(56.22750738695223);
                c.maxAchievableStrafeVelocity.set(73.45841970012981);
                c.naturalForwardDeceleration.set(35.81848179904165);
                c.naturalStrafeDeceleration.set(87.3698868674901);
            }
    );

}