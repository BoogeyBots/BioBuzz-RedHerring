package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

import java.util.OptionalDouble;

public class Constants {


    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );    }
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("MSF");
        c.frontRightName.set("MDF");
        c.backLeftName.set("MSS");
        c.backRightName.set("MDS");
        c.frontLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.frontRightDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backRightDirection.set(DcMotorSimple.Direction.REVERSE);
    });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(-1.146256754717489);
        c.yPodOffset.set(3.9922834381343812);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            Constants::configure
    );

    private static void configure(ForesightConfig c) {
        Controller primaryTranslationalForward = Controller.proportional(0.21338330561139762);
        Controller secondaryTranslationalForward = Controller.proportional(0.07883942971647563);
        Controller primaryTranslationalLateral = Controller.proportional(0.5678480058941489);
        Controller secondaryTranslationalLateral = Controller.proportional(0.20980466499972208);

        c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
        c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

        c.coast.set(Controller.proportionalFeedforward(0.016199718640830803));
        c.brake.set(Controller.proportionalFeedforward(0.013769760844706182));

        c.headingFeedback.set(Controller.proportional(3.985094158896095));
        c.headingBrakeCoefficients.set(Vector2D.cartesian(0.053128020056849364, 0.014529128674707112));

        c.linearBrakeCoefficients.set(Matrix.diag(0.037260649434609175, 0.013932786601648976));
        c.quadraticBrakeCoefficients.set(Matrix.diag(0.0034210477692197543, -2.104233255124314E-5));

        c.maxAchievableForwardVelocity.set(61.0218385045349);
        c.maxAchievableStrafeVelocity.set(40.10030759257195);
        c.naturalForwardDeceleration.set(64.89686353215936);
        c.naturalStrafeDeceleration.set(62.56431604138941);
    }
}