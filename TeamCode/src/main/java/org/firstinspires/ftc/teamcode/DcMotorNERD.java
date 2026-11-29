package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.NerdMechanics;
@TeleOp
public class DcMotorNERD extends OpMode {

     NerdMechanics bench = new NerdMechanics();


    @Override
    public void init() {
        bench.init(hardwareMap);

    }
    @Override
    public void loop(){
        telemetry.addData("Status","Motor half power");

        bench.setMecanumWheelMotor0(0.5);

        bench.setMecanumWheelMotor1(0.5);

        bench.setMecanumWheelMotor2(0.5);

        bench.setMecanumWheelMotor3(0.5);

    }



}
