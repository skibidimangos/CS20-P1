package Rover;
//Add Phidgets Library
import com.phidget22.*;

import java.util.concurrent.TimeUnit;

public class Turn {
	
	public static void rotate(DCMotor lMotor, DCMotor rMotor, boolean clockwise, double degrees) throws PhidgetException, InterruptedException {
		
		double Duration =  1.65 / (360 / degrees);
		
		if (clockwise) {
			
			lMotor.setTargetVelocity(-1);
			rMotor.setTargetVelocity(1);
		
		} else {
			
			lMotor.setTargetVelocity(1);
			rMotor.setTargetVelocity(-1);
			
		}
		
		TimeUnit.MILLISECONDS.sleep((long) (Duration * 1000));
		
		lMotor.setTargetVelocity(0);
		rMotor.setTargetVelocity(0);
		
		TimeUnit.SECONDS.sleep(1);
        
	}
	
	public static void move(
			DCMotor lMotor, 
			DCMotor rMotor, 
			double Velocity, 
			long Duration
			) throws PhidgetException, InterruptedException {
		
		lMotor.setTargetVelocity(Velocity);
		rMotor.setTargetVelocity(Velocity);
		
		TimeUnit.MILLISECONDS.sleep((long) (Duration * 1000));
		
		lMotor.setTargetVelocity(0);
		rMotor.setTargetVelocity(0);
		
		TimeUnit.SECONDS.sleep(1);
		
	}
	
    public static void main(String[] args) throws PhidgetException, InterruptedException {
    	
    	System.out.println("running");

        //Connect to wireless rover
        Net.addServer("", "192.168.100.1", 5661, "", 0);

        //Create
        DCMotor leftMotors = new DCMotor();
        DCMotor rightMotors = new DCMotor();

        //Address
        leftMotors.setChannel(0);
        rightMotors.setChannel(1);

        //Open
        leftMotors.open(5000);
        rightMotors.open(5000);
        
        move(leftMotors, rightMotors, 0.5, 1);
        
        rotate(leftMotors, rightMotors, true, 180.0);
        
        move(leftMotors, rightMotors, 0.5, 1);

        
    }
}
  