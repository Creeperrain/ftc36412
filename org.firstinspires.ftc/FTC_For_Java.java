package org.firstinspires.ftc.FTC_For_Java;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;



@TeleOp
public class HelloWorld extends OpMode{
    
    @Override
    public void init() {
        telemetry.addData("Hello","Team");   
    }
   
    @Override 
    public void loop(){
     
    }
}
