//package org.firstinspires.ftc.teamcode;
//
//import com.pedropathing.revhub.drivetrains.Mecanum;
//import com.pedropathing.revhub.drivetrains.MecanumConfig;
//import com.pedropathing.tuning.autotune.Procedure;
//import com.pedropathing.tuning.autotune.Tuner;
//import com.qualcomm.robotcore.hardware.DcMotorSimple;
//
//public class Tuning {
//    @Tuner
//    public static Procedure mecanumTuner() {
////
//    public static MecanumConfig driveConfig = new MecanumConfig(
//            c -> {
//                c.frontLeftName.set("FL");
//                c.backLeftName.set("BL");
//                c.frontRightName.set("FR");
//                c.backRightName.set("BR");
//
//                c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
//                c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
//                c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
//                c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
//            }
//    );
//    @Tuner
//    public static Procedure tests() {
//        return new Tests(hardwareMap -> new Mecanum(hardwareMap, org.firstinspires.ftc.teamcode.Constants.drivetrainConfig), null, null);
//    }
//    // Tuners go here
//}