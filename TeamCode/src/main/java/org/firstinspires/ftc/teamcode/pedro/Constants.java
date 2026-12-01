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
        c.xPodOffset.set(-1.6407098544864205);
        c.yPodOffset.set(-4.8461511566882995);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            Constants::configure
    );

    private static void configure(ForesightConfig c) {
        Controller primaryTranslationalForward = Controller.proportional(0.2419886389857471);
        Controller secondaryTranslationalForward = Controller.proportional(0.08940833604971281);
        Controller primaryTranslationalLateral = Controller.proportional(186.91455600634234);
        Controller secondaryTranslationalLateral = Controller.proportional(69.05993399542292);

        c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
        c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

        c.coast.set(Controller.proportionalFeedforward(0.016938695601337376));
        c.brake.set(Controller.proportionalFeedforward(0.01439789126113677));

        c.headingFeedback.set(Controller.proportional(4.469030816310196));
        c.headingBrakeCoefficients.set(Vector2D.cartesian(0.04625032313404327, 0.01431959303468622));

        c.linearBrakeCoefficients.set(Matrix.diag(0.08498368581628875, 0.03596270767946249));
        c.quadraticBrakeCoefficients.set(Matrix.diag(0.002053015432134374, 0.003927306248642929));

        c.maxAchievableForwardVelocity.set(57.36712715055662);
        c.maxAchievableStrafeVelocity.set(39.55646090718744);
        c.naturalForwardDeceleration.set(37.3338273221683);
        c.naturalStrafeDeceleration.set(57.658801699354754);
    }

}