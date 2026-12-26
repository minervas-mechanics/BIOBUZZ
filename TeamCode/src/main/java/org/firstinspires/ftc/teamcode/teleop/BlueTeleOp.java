package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.IMU;

@TeleOp(name="BlueTeleOp")
public class BlueTeleOp extends OpMode {
    DcMotor frontLeftDrive;
    DcMotor frontRightDrive;
    DcMotor rearLeftDrive;
    DcMotor rearRightDrive;
    DcMotor leftTurret;
    DcMotor rightTurret;
    DcMotor intake;

    IMU imu;

    @Override
    public void init() {
        frontLeftDrive  = hardwareMap.get(DcMotor.class, "fld");
        frontRightDrive = hardwareMap.get(DcMotor.class, "frd");
        rearLeftDrive   = hardwareMap.get(DcMotor.class, "rld");
        rearRightDrive  = hardwareMap.get(DcMotor.class, "rrd");
        leftTurret = hardwareMap.get(DcMotor.class, "lt");
        rightTurret = hardwareMap.get(DcMotor.class, "rt");
        intake = hardwareMap.get(DcMotor.class, "int");

        rearRightDrive.setDirection(DcMotor.Direction.REVERSE);
        frontRightDrive.setDirection(DcMotor.Direction.REVERSE);
        leftTurret.setDirection(DcMotor.Direction.REVERSE);

        frontLeftDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontRightDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rearLeftDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rearRightDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        leftTurret.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER); // these are probably better to have encoders on
        rightTurret.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        imu = hardwareMap.get(IMU.class, "imu");
        RevHubOrientationOnRobot.LogoFacingDirection logoDirection =
                RevHubOrientationOnRobot.LogoFacingDirection.UP;
        RevHubOrientationOnRobot.UsbFacingDirection usbDirection =
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD;

        RevHubOrientationOnRobot orientationOnRobot = new
                RevHubOrientationOnRobot(logoDirection, usbDirection);
        imu.initialize(new IMU.Parameters(orientationOnRobot));

    }

    public void drive(double y, double x, double rot){
        double frontLeftPower = y - x - rot;
        double frontRightPower = y + x + rot;
        double rearRightPower = y - x + rot;
        double rearLeftPower = y + x - rot;

        double maxPower = 1.0;
        double maxSpeed = 1.0;

        maxPower = Math.max(maxPower, Math.abs(frontLeftPower));
        maxPower = Math.max(maxPower, Math.abs(frontRightPower));
        maxPower = Math.max(maxPower, Math.abs(rearRightPower));
        maxPower = Math.max(maxPower, Math.abs(rearLeftPower));

        frontLeftDrive.setPower(maxSpeed * (frontLeftPower/maxPower));
        frontRightDrive.setPower(maxSpeed * (frontRightPower/maxPower));
        rearLeftDrive.setPower(maxSpeed * (rearLeftPower/maxPower));
        rearRightDrive.setPower(maxSpeed * (rearRightPower/maxPower));
    }

    public void turrets(double left, double right){
        leftTurret.setPower(left);
        rightTurret.setPower(right);
    }


    @Override
    public void loop() {
        drive(gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        turrets(gamepad1.left_trigger, gamepad1.right_trigger);
        if (gamepad1.a) { // there could be a better way to do this (convert boolean to double?)
            intake.setPower(1);
        } else {
            intake.setPower(0);
        }

        telemetry.addData("left turr power:", gamepad1.left_trigger);
        telemetry.addData("right turr power:", gamepad1.right_trigger);
    }

}
