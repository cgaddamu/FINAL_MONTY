



package frc.robot.subsystems.intake;

import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;

import edu.wpi.first.wpilibj.PneumaticHub;
import edu.wpi.first.wpilibj.Solenoid;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import static frc.robot.Constants.IntakeConstants.*;
public class Intake extends SubsystemBase {
  
  TalonSRX frontRoller = new TalonSRX(frontRollerID);
  TalonSRX leftIndexer = new TalonSRX(leftIndexerID);
  TalonSRX rightIndexer = new TalonSRX(rightIndexerID);

  
  Solenoid intake;

  
  public Intake(PneumaticHub hub) {
    
    intake = hub.makeSolenoid(feederSolenoid);

    
    frontRoller.configFactoryDefault();
    leftIndexer.configFactoryDefault();
    rightIndexer.configFactoryDefault();

    
    leftIndexer.follow(frontRoller);
    rightIndexer.follow(frontRoller);

    
    intake.set(false);
  }

  
  public void setSpeed(double speed) {
    SmartDashboard.putNumber("Intake Speed", speed * maxIntakeSpeed);
    frontRoller.set(ControlMode.PercentOutput, speed * maxIntakeSpeed);
  }

  
  public double getSpeed() {
    return frontRoller.getMotorOutputPercent();
  }

  
  public void setState(boolean state) {
    SmartDashboard.putString("Intake State", state ? "Open" : "Closed");

    intake.set(state);
  }

  
  public boolean getState() {
    return intake.get();
  }
}
