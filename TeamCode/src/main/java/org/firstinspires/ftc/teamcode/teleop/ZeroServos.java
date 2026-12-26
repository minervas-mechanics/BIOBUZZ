package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name="Zero Servos")
public class ZeroServos extends OpMode {
    private Servo servoZero = null;
    private Servo servoOne = null;
    private Servo servoTwo = null;
    private Servo servoThree = null;
    private Servo servoFour = null;
    private Servo servoFive = null;

    private Servo servoZeroE = null; // E for extension
    private Servo servoOneE = null;
    private Servo servoTwoE = null;
    private Servo servoThreeE = null;
    private Servo servoFourE = null;
    private Servo servoFiveE = null;

    @Override
    public void init() {
        servoZero = hardwareMap.get(Servo.class, "szero");
        servoOne = hardwareMap.get(Servo.class, "sone");
        servoTwo = hardwareMap.get(Servo.class, "stwo");
        servoThree = hardwareMap.get(Servo.class, "sthree");
        servoFour = hardwareMap.get(Servo.class, "sfour");
        servoFive = hardwareMap.get(Servo.class, "sfive");

        servoZeroE = hardwareMap.get(Servo.class, "szeroe");
        servoOneE = hardwareMap.get(Servo.class, "sonee");
        servoTwoE = hardwareMap.get(Servo.class, "stwoe");
        servoThreeE = hardwareMap.get(Servo.class, "sthreee");
        servoFourE = hardwareMap.get(Servo.class, "sfoure");
        servoFiveE = hardwareMap.get(Servo.class, "sfivee");
    }

    @Override
    public void loop() {
        servoZero.setPosition(0);
        servoOne.setPosition(0);
        servoTwo.setPosition(0);
        servoThree.setPosition(0);
        servoFour.setPosition(0);
        servoFive.setPosition(0);

        servoZeroE.setPosition(0);
        servoOneE.setPosition(0);
        servoTwoE.setPosition(0);
        servoThreeE.setPosition(0);
        servoFourE.setPosition(0);
        servoFiveE.setPosition(0);
    }
}
