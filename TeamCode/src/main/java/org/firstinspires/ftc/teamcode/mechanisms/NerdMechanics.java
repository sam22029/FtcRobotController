package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class NerdMechanics {

    private DcMotor MecanumWheelMotor0;
    private DcMotor MecanumWheelMotor1;
    private DcMotor MecanumWheelMotor2;
    private DcMotor MecanumWheelMotor3;

    public void init(HardwareMap hwMap) {
        //0
        MecanumWheelMotor0 = hwMap.get(DcMotor.class,"linearSlideMotor0");
        MecanumWheelMotor0.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        //1
        MecanumWheelMotor1 = hwMap.get(DcMotor.class,"linearSlideMotor1");
        MecanumWheelMotor1.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        //2
        MecanumWheelMotor2 = hwMap.get(DcMotor.class,"linearSlideMotor2");
        MecanumWheelMotor2.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        //3
        MecanumWheelMotor3 = hwMap.get(DcMotor.class,"linearSlideMotor3");
        MecanumWheelMotor3.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);


    }

public void setMecanumWheelMotor0(double speed){

    MecanumWheelMotor0.setPower(speed);


}

    public void setMecanumWheelMotor1(double speed){

        MecanumWheelMotor1.setPower(speed);


    }

    public void setMecanumWheelMotor2(double speed){

        MecanumWheelMotor2.setPower(speed);


    }

    public void setMecanumWheelMotor3(double speed){

        MecanumWheelMotor3.setPower(speed);


    }
}
