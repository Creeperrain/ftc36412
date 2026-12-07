// package org.firstinspires.ftc.teamcode.mechanisms;
// 
// import com.qualcomm.robotcore.hardware.IMU;
// import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
// import com.qualcomm.hardware.rev.RevHubOrientationOnRobot.UsbFacingDirection;
// import com.qualcomm.hardware.rev.RevHubOrientationOnRobot.LogoFacingDirection;
// import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
// import com.qualcomm.robotcore.hardware.HardwareMap;
// 
// 
// public class TestBenchIMU {
//  
//  private IMU imu;
//  
//  public void init(HardwareMap hwMap){
//   imu = hwMap.get(IMU.class,"imu");
//   
//   RevHubOrientationOnRobot RevOrientation = new RevHubOrientationOnRobot(
//    RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
//    RevHubOrientationOnRobot.UsbFacingDirection.DOWN
//    );
//    
//    imu.initialize(new IMU.Parameters(RevOrientation));
//  }
//  
//  public double getHeading(){
//   return imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
//  }
//  
// }
// 
