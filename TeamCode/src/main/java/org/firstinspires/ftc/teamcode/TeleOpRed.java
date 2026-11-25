package org.firstinspires.ftc.teamcode;
import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.pedro.Constants;
//HIVE COORDS 85,57 ; 85,87
@TeleOp(name = "TeleOp Red")
public class TeleOpRed extends OpMode {

    private Follower follower;

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
    }

    @Override
    public void loop() {
        if (gamepad1.b) {
            aimBasket.aim(follower, 0, 0); //Placeholder magic numbers, e hive-ul rosu, unul dintre basketuri nus
        } else {
            follower.manual(-gamepad1.left_stick_y, -gamepad1.left_stick_x, gamepad1.right_stick_x);
        }

        follower.update();
    }
}