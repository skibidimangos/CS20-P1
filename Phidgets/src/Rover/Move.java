package Rover;
//Add Phidgets Library
import com.phidget22.*;

public class Move {
	public static void main(String[] args) throws PhidgetException {
		
        DCMotor leftMotors = new DCMotor();
        DCMotor rightMotors = new DCMotor();

        try {
            System.out.println("Connecting to rover...");

            Net.addServer("", "192.168.100.1", 5661, "", 0);

            System.out.println("Creating motor connections...");

            leftMotors.setChannel(0);
            rightMotors.setChannel(1);

            System.out.println("Opening left motor...");
            leftMotors.open(5000);
            System.out.println("Left motor connected!");

            System.out.println("Opening right motor...");
            rightMotors.open(5000);
            System.out.println("Right motor connected!");

            leftMotors.setTargetVelocity(-1); // 0.5 = Moves Slower, -1 = Moves Backward
            rightMotors.setTargetVelocity(-1);

            Thread.sleep(2000); // 2000 = Longer runtime

            leftMotors.setTargetVelocity(0);
            rightMotors.setTargetVelocity(0);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                leftMotors.close();
                rightMotors.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            
        }
    }
}
  