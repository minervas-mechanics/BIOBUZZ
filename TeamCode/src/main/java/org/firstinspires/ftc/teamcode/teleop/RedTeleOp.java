package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.IMU;

@TeleOp(name="RedTeleOp")
public class RedTeleOp extends OpMode {
    DcMotor frontLeftDrive;
    DcMotor frontRightDrive;
    DcMotor rearLeftDrive;
    DcMotor rearRightDrive;

    IMU imu;

    @Override
    public void init() {

        frontLeftDrive  = hardwareMap.get(DcMotor.class, "fld");
        frontRightDrive = hardwareMap.get(DcMotor.class, "frd");
        rearLeftDrive   = hardwareMap.get(DcMotor.class, "rld");
        rearRightDrive  = hardwareMap.get(DcMotor.class, "rrd");

        rearRightDrive.setDirection(DcMotor.Direction.REVERSE);
        frontRightDrive.setDirection(DcMotor.Direction.REVERSE);

        frontLeftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        frontRightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rearLeftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rearRightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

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
        double frontLeftPower = y + x + rot;
        double frontRightPower = y - x - rot;
        double rearRightPower = y + x - rot;
        double rearLeftPower = y - x + rot;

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

    @Override
    public void loop() {
        drive(gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);

    }

}
