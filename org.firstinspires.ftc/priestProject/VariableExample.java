package org.firstinspires.ftc.priestProject;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class VariableExamples extends OpMode{
    //data types
    
    @Override
    public void init(){
       int teamNumber = 36412;
       double motorSpeed = 0.75;
       boolean clawClosed = true;
       String teamName = "Knuts and Bolts";
       int motorAngle = 90;
       
       telemetry.addData("Team Name", teamName);
       telemetry.addData("Team Number", teamNumber);
       telemetry.addData("motor speed", motorSpeed);
       telemetry.addData("claw closed", clawClosed);
       telemetry.addData("Claw Angle", motorAngle);
    }

    @Override
    public void loop(){
        /*
        1. change the String variable "name" to your team name.
        
        */
    }
    // todo: write your code here
}
