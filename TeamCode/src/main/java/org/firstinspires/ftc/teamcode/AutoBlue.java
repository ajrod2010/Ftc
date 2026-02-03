package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
//This code rocks
@Autonomous(name="AutoBlue", group="Robot")
public class AutoBlue extends LinearOpMode {

    DcMotor launcherLeft;
    DcMotor launcherRight;
    DcMotor conveyor;

    DcMotor frontLeftDrive;
    DcMotor frontRightDrive;
    DcMotor backLeftDrive;
    DcMotor backRightDrive;
    DcMotor intake;
    Limelight3A camera;

    double spinPower;


    @Override
    public void runOpMode()  {

        launcherLeft = hardwareMap.get(DcMotor.class, "launcher_left");
        launcherRight = hardwareMap.get(DcMotor.class, "launcher_right");
        conveyor = hardwareMap.get(DcMotor.class, "conveyor");
        frontLeftDrive = hardwareMap.get(DcMotor.class, "back_left_drive");
        frontRightDrive = hardwareMap.get(DcMotor.class, "back_right_drive");
        backLeftDrive = hardwareMap.get(DcMotor.class, "front_left_drive");
        backRightDrive = hardwareMap.get(DcMotor.class, "front_right_drive");
        intake = hardwareMap.get(DcMotor.class, "intake");
        camera = hardwareMap.get(Limelight3A.class, "camera");

        frontRightDrive.setDirection(DcMotor.Direction.REVERSE);
        backRightDrive.setDirection(DcMotor.Direction.REVERSE);
        //launcherLeft.setDirection(DcMotor.Direction.REVERSE);

        backLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        backRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        waitForStart();

        shooting();
        forwardDrive(20);

    }
    public void forwardDrive(double inches) {
        int ticks = (int) (inches * (1440 / 34.5));

        int newFrontLeftTarget;
        int newFrontRightTarget;
        int newBackLeftTarget;
        int newBackRightTarget;

        newFrontLeftTarget = frontLeftDrive.getCurrentPosition() + (ticks);
        newFrontRightTarget = frontRightDrive.getCurrentPosition() + (ticks);
        newBackLeftTarget = backLeftDrive.getCurrentPosition() + (ticks);
        newBackRightTarget = backRightDrive.getCurrentPosition() + (ticks);

        backLeftDrive.setTargetPosition(newBackLeftTarget);
        frontLeftDrive.setTargetPosition(newFrontLeftTarget);
        frontRightDrive.setTargetPosition(newFrontRightTarget);
        backRightDrive.setTargetPosition(newBackRightTarget);

        backLeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        frontLeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        frontRightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        backRightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        backLeftDrive.setPower(1);
        frontLeftDrive.setPower(1);
        frontRightDrive.setPower(1);
        backRightDrive.setPower(1);

        int pauseTime = (int)(inches * 100);

        sleep(pauseTime);
        backLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        backRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        backLeftDrive.setPower(0);
        frontLeftDrive.setPower(0);
        frontRightDrive.setPower(0);
        backRightDrive.setPower(0);
        sleep(500);
    }
    public void leftDrive(double inches) {
        int ticks = (int) (inches * (1440 / 34.5));

        int newFrontLeftTarget;
        int newFrontRightTarget;
        int newBackLeftTarget;
        int newBackRightTarget;

        newFrontLeftTarget = frontLeftDrive.getCurrentPosition() + (ticks);
        newFrontRightTarget = frontRightDrive.getCurrentPosition() + (ticks);
        newBackLeftTarget = backLeftDrive.getCurrentPosition() + (ticks);
        newBackRightTarget = backRightDrive.getCurrentPosition() + (ticks);

        backLeftDrive.setTargetPosition(newBackLeftTarget);
        frontLeftDrive.setTargetPosition(-newFrontLeftTarget);
        frontRightDrive.setTargetPosition(newFrontRightTarget);
        backRightDrive.setTargetPosition(-newBackRightTarget);

        backLeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        frontLeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        frontRightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        backRightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        backLeftDrive.setPower(1);
        frontLeftDrive.setPower(1);
        frontRightDrive.setPower(1);
        backRightDrive.setPower(1);

        int pauseTime = (int)(inches * 100);

        sleep(pauseTime);
        backLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        backRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        backLeftDrive.setPower(0);
        frontLeftDrive.setPower(0);
        frontRightDrive.setPower(0);
        backRightDrive.setPower(0);
        sleep(500);
    }
    public void rightDrive(double inches) {
        int ticks = (int) (inches * (1440 / 34.5));

        int newFrontLeftTarget;
        int newFrontRightTarget;
        int newBackLeftTarget;
        int newBackRightTarget;

        newFrontLeftTarget = frontLeftDrive.getCurrentPosition() + (ticks);
        newFrontRightTarget = frontRightDrive.getCurrentPosition() + (ticks);
        newBackLeftTarget = backLeftDrive.getCurrentPosition() + (ticks);
        newBackRightTarget = backRightDrive.getCurrentPosition() + (ticks);

        backLeftDrive.setTargetPosition(-newBackLeftTarget);
        frontLeftDrive.setTargetPosition(newFrontLeftTarget);
        frontRightDrive.setTargetPosition(-newFrontRightTarget);
        backRightDrive.setTargetPosition(newBackRightTarget);

        backLeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        frontLeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        frontRightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        backRightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        backLeftDrive.setPower(1);
        frontLeftDrive.setPower(1);
        frontRightDrive.setPower(1);
        backRightDrive.setPower(1);

        int pauseTime = (int)(inches * 100);

        sleep(pauseTime);
        backLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        backRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        backLeftDrive.setPower(0);
        frontLeftDrive.setPower(0);
        frontRightDrive.setPower(0);
        backRightDrive.setPower(0);
        sleep(500);
    }
    public void backDrive(double inches) {
        int ticks = (int) (inches * (1440 / 34.5));

        int newFrontLeftTarget;
        int newFrontRightTarget;
        int newBackLeftTarget;
        int newBackRightTarget;

        newFrontLeftTarget = frontLeftDrive.getCurrentPosition() + (ticks);
        newFrontRightTarget = frontRightDrive.getCurrentPosition() + (ticks);
        newBackLeftTarget = backLeftDrive.getCurrentPosition() + (ticks);
        newBackRightTarget = backRightDrive.getCurrentPosition() + (ticks);

        backLeftDrive.setTargetPosition(-newBackLeftTarget);
        frontLeftDrive.setTargetPosition(-newFrontLeftTarget);
        frontRightDrive.setTargetPosition(-newFrontRightTarget);
        backRightDrive.setTargetPosition(-newBackRightTarget);

        backLeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        frontLeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        frontRightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        backRightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        backLeftDrive.setPower(1);
        frontLeftDrive.setPower(1);
        frontRightDrive.setPower(1);
        backRightDrive.setPower(1);

        int pauseTime = (int)(inches * 100);

        sleep(pauseTime);
        backLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        backRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        backLeftDrive.setPower(0);
        frontLeftDrive.setPower(0);
        frontRightDrive.setPower(0);
        backRightDrive.setPower(0);
        sleep(500);
    }
    public void spin(double degrees) {
        int ticks = (int) (degrees * (1440 / 123.1));

        int newFrontLeftTarget;
        int newFrontRightTarget;
        int newBackLeftTarget;
        int newBackRightTarget;

        newFrontLeftTarget = frontLeftDrive.getCurrentPosition() + (int) (ticks);
        newFrontRightTarget = frontRightDrive.getCurrentPosition() + (int) (ticks);
        newBackLeftTarget = backLeftDrive.getCurrentPosition() + (int) (ticks);
        newBackRightTarget = backRightDrive.getCurrentPosition() + (int) (ticks);

        backLeftDrive.setTargetPosition(-newBackLeftTarget);
        frontLeftDrive.setTargetPosition(-newFrontLeftTarget);
        frontRightDrive.setTargetPosition(newFrontRightTarget);
        backRightDrive.setTargetPosition(newBackRightTarget);

        backLeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        frontLeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        frontRightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        backRightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        backLeftDrive.setPower(0.5);
        frontLeftDrive.setPower(0.5);
        frontRightDrive.setPower(0.5);
        backRightDrive.setPower(0.5);

        int pauseTime = (int) (Math.abs(degrees) * 22);

        sleep(pauseTime);
        backLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        backRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        backLeftDrive.setPower(0);
        frontLeftDrive.setPower(0);
        frontRightDrive.setPower(0);
        backRightDrive.setPower(0);
        sleep(1000);
    }
    public void spinToTarget() {
        LLResult result = camera.getLatestResult();
        if (result.isValid()) {
            while (Math.abs(result.getTx()) > 3) {
                spinPower = (result.getTx()/180);

                frontRightDrive.setPower(-spinPower);
                frontLeftDrive.setPower(spinPower);
                backRightDrive.setPower(spinPower);
                backLeftDrive.setPower(-spinPower);
            }
        }
        frontRightDrive.setPower(0);
        frontLeftDrive.setPower(0);
        backRightDrive.setPower(0);
        backLeftDrive.setPower(0);
    }
    public void shooting() {
        launcherLeft.setPower(-1.0);
        launcherRight.setPower(-1.0);
        sleep(3500);
        intake.setPower(0.5);
        conveyor.setPower(0.85);
        sleep(2000);
        launcherLeft.setPower(0);
        launcherRight.setPower(0);
        conveyor.setPower(0);
        intake.setPower(0);
    }
    public void intake() {
        intake.setPower(0.85);
        conveyor.setPower(0.85);
        sleep(1000);
        intake.setPower(0);
        conveyor.setPower(0);
    }
}
