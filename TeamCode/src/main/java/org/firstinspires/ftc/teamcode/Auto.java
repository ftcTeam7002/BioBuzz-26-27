package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.linearOpMode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.util.ElapsedTime;

import java.util.Timer;
@Autonomous (name = "Auto", group = "Robot")

public class Auto extends LinearOpMode {
    public DcMotor frontLeftDrive, frontRightDrive, backLeftDrive, backRightDrive;
    public DcMotorEx launcher;
    public CRServo windmill;
    double startTime;
    ElapsedTime runTime = new ElapsedTime();


    public void runOpMode() {

        frontLeftDrive = hardwareMap.get(DcMotor.class, "FL");
        frontRightDrive = hardwareMap.get(DcMotor.class, "FR");
        backLeftDrive = hardwareMap.get(DcMotor.class, "BL");
        backRightDrive = hardwareMap.get(DcMotor.class, "BR");
        windmill = hardwareMap.get(CRServo.class, "Windmill");
        launcher = hardwareMap.get(DcMotorEx.class, "Launch");


        // -------------------- Motor Direction --------------------
        frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        frontRightDrive.setDirection(DcMotor.Direction.FORWARD);

        //--------------------BRAKE---------------------------
        frontRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(11.9, 0, 0, 16.9);
        launcher.setPIDFCoefficients(DcMotorEx.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        // AUTO

        waitForStart();
        connorIsABully();
        sleep(7000);
        rotateL(0.3, 400);
        sleep(100);
        forward(0.5, 3000);
        Idle();
        //--------------------------------------
    }

    private void forward(double driveSpeed, double sleepyTime){
        frontLeftDrive.setPower(-driveSpeed);
        frontRightDrive.setPower(-driveSpeed);
        backLeftDrive.setPower(-driveSpeed);
        backRightDrive.setPower(-driveSpeed);
        sleep((long) sleepyTime);
    }
    private void rotateR(double driveSpeed, double sleepyTime){
        frontLeftDrive.setPower(driveSpeed);
        frontRightDrive.setPower(-driveSpeed);
        backLeftDrive.setPower(driveSpeed);
        backRightDrive.setPower(-driveSpeed);
        sleep((long) sleepyTime);
    }
    private void rotateL(double driveSpeed, double sleepyTime){
        frontLeftDrive.setPower(-driveSpeed);
        frontRightDrive.setPower(driveSpeed);
        backLeftDrive.setPower(-driveSpeed);
        backRightDrive.setPower(driveSpeed);
        sleep((long) sleepyTime);
    }

    private void Idle(){
        frontLeftDrive.setPower(0);
        frontRightDrive.setPower(0);
        backLeftDrive.setPower(0);
        backRightDrive.setPower(0);
    }
    private void connorIsABully(){
        launcher.setVelocity(1180);
        sleep(2000);
        windmill.setPower(0.5);
    }
    }

