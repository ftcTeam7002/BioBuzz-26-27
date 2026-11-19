/* Copyright (c) 2021 FIRST. All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without modification,
 * are permitted (subject to the limitations in the disclaimer below) provided that
 * the following conditions are met:
 *
 * Redistributions of source code must retain the above copyright notice, this list
 * of conditions and the following disclaimer.
 *
 * Redistributions in binary form must reproduce the above copyright notice, this
 * list of conditions and the following disclaimer in the documentation and/or
 * other materials provided with the distribution.
 *
 * Neither the name of FIRST nor the names of its contributors may be used to endorse or
 * promote products derived from this software without specific prior written permission.
 *
 * NO EXPRESS OR IMPLIED LICENSES TO ANY PARTY'S PATENT RIGHTS ARE GRANTED BY THIS
 * LICENSE. THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS
 * "AS IS" AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO,
 * THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE
 * FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
 * DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
 * SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER
 * CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
 * OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
 * OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
// import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
//import com.pedropathing.follower.Follower;
//import com.pedropathing.geometry.BezierLine;
//import com.pedropathing.geometry.Pose;
//import com.pedropathing.paths.Path;
//import com.pedropathing.paths.PathChain;
//import com.pedropathing.util.Timer;

//import org.firstinspires.ftc.onbotjava.handlers.objbuild.LaunchBuild;

//import kotlin.math.UMathKt;


@TeleOp(name="Basic: Omni Linear OpMode")
public class OPmode extends LinearOpMode {


    // Declare OpMode members for each of the 4 motors.
    private ElapsedTime runtime = new ElapsedTime();
    private CRServo left;
    private CRServo right;
    private CRServo windmill;


    private DcMotor frontLeftDrive;
    private DcMotor backLeftDrive;
    private DcMotor frontRightDrive;
    private DcMotor backRightDrive;
    private DcMotorEx launcher;
    private DcMotorEx intake;
    //public DcMotor odometerAux;
    //public DcMotor odometerRight;

 //   double targetPosition = 0.18;
  //  double P = 8.4;
  //  double F = 16;

 //   double getX;
 //   double getY;
    //private final Pose startPose = new Pose(getX,getY);
    //private final Pose parkPose = new Pose(38.67, 33.3);


    ElapsedTime runTime = new ElapsedTime();

   //  static final double FORWARD_SPEED = 0.6;
   // static final double REVERSE_SPEED = -0.6;



    @Override

    public void runOpMode() {


        // Initialize the hardware variables. Note that the strings used here must correspond
        // to the names assigned during the robot configuration step on the DS or RC devices.
        frontLeftDrive = hardwareMap.get(DcMotor.class, "FL");
        backLeftDrive = hardwareMap.get(DcMotor.class, "BL");
        frontRightDrive = hardwareMap.get(DcMotor.class, "FR");
        backRightDrive = hardwareMap.get(DcMotor.class, "BR");
        launcher = hardwareMap.get(DcMotorEx.class, "Launch");
        // launcherRight = hardwareMap.get(DcMotorEx.class, "LR");
        intake = hardwareMap.get(DcMotorEx.class, "Intake");
        left = hardwareMap.get(CRServo.class, "Servo L");
        right = hardwareMap.get(CRServo.class, "Servo R");
        windmill = hardwareMap.get(CRServo.class, "Windmill");
         PIDFCoefficients pidfCoefficients = new PIDFCoefficients(11.9, 0, 0, 16.9);
         launcher.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        // ########################################################################################
        // !!!            IMPORTANT Drive Information. Test your motor directions.              !!!
        // ########################################################################################
        // Most robots need the motors on one side to be reversed to drive forward.
        // The motor reversals shown here are for a "direct drive" robot (the wheels turn the same direction as the motor shaft)
        // If your robot has additional gear reductions or uses a right-angled drive, it's important to ensure
        // that your motors are turning in the correct direction.  So, start out with the reversals here, BUT
        // when you first test your robot, push the left joystick forward and observe the direction the wheels turn.
        // Reverse the direction (flip FORWARD <-> REVERSE ) of any wheel that runs backward
        // Keep testing until ALL the wheels move the robot forward when you push the left joystick forward.
        // odometerAux = frontLeftDrive;
        // frontLeftDrive.getCurrentPosition();
        // frontLeftDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        // odometerRight = frontRightDrive;
        // frontRightDrive.getCurrentPosition();
        // frontRightDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        // frontLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        // frontRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        // backLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        // backRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        /* frontLeftDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontRightDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backLeftDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backRightDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
*/
        frontLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        frontRightDrive.setDirection(DcMotor.Direction.FORWARD);
        backRightDrive.setDirection(DcMotor.Direction.FORWARD);

        launcher.setDirection(DcMotorEx.Direction.FORWARD);

        left.setDirection(CRServo.Direction.REVERSE);
        right.setDirection(CRServo.Direction.FORWARD);

        // Wait for the game to start (driver presses START)
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();
        runtime.reset();

        // run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {
            double max;

            // POV Mode uses left joystick to go forward & strafe, and right joystick to rotate.
            double axial = -gamepad1.left_stick_y;  // Note: pushing stick forward gives negative value
            double lateral = gamepad1.left_stick_x;
            double yaw = gamepad1.right_stick_x;




            // Combine the joystick requests for each axis-motion to determine each wheel's power.
            // Set up a variable for each drive wheel to save the power level for telemetry.
            double frontLeftPower = axial + lateral + yaw;
            double frontRightPower = axial - lateral - yaw;
            double backLeftPower = axial - lateral + yaw;
            double backRightPower = axial + lateral - yaw;

            // Normalize the values so no wheel power exceeds 100%
            // This ensures that the robot maintains the desired motion.
            max = Math.max(Math.abs(frontLeftPower), Math.abs(frontRightPower));
            max = Math.max(max, Math.abs(backLeftPower));
            max = Math.max(max, Math.abs(backRightPower));
            if (max > 1.0) {
                frontLeftPower /= max;
                frontRightPower /= max;
                backLeftPower /= max;
                backRightPower /= max;
            }


            // Send calculated power to wheels
            frontLeftDrive.setPower(frontLeftPower);
            frontRightDrive.setPower(frontRightPower);
            backLeftDrive.setPower(backLeftPower);
            backRightDrive.setPower(backRightPower);


            if (gamepad2.right_bumper) {
                right.setPower(1);
                left.setPower(1);
            } else right.setPower(0); left.setPower(0);

            if (gamepad2.a){
                launcher.setVelocity(1210);
            }else launcher.setPower(0);

            if (gamepad2.b){
                windmill.setPower(1);
            }else windmill.setPower(0);

            if (gamepad2.x){
                intake.setPower(1);
            } else intake.setPower(0);

           /* if (gamepad1.aWasPressed()){
                if (kicker.getPosition() == 0.34 ) {
                    kicker.setPosition(0.13);
                }
                else if (kicker.getPosition() == 0.13) {
                    kicker.setPosition(0.34);
                }
            }

            */




//


            // Show the elapsed game time and wheel power.
            // telemetry.addData("Aux Odo", odometerAux.getCurrentPosition());
            // telemetry.addData("Right Odo", odometerRight.getCurrentPosition());
            telemetry.addData("LL Velocity", launcher.getVelocity());
            telemetry.addData("Status", "Run Time: " + runtime.toString());
            telemetry.addData("Front left/Right", "%4.2f, %4.2f", frontLeftPower, frontRightPower);
            telemetry.addData("Back  left/Right", "%4.2f, %4.2f", backLeftPower, backRightPower);
            telemetry.addData("Motor Power", launcher.getPower());
            telemetry.update();
        }
    }

//    public void intakeOn() {
//        intake.setPower(1);
//        left.setPower(-1);
//        right.setPower(1);
//    }





}



