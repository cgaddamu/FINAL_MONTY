



package frc.robot;

import org.littletonrobotics.junction.LoggedRobot;
import org.littletonrobotics.junction.Logger;
import org.littletonrobotics.junction.networktables.NT4Publisher;
import org.littletonrobotics.junction.wpilog.WPILOGWriter;

import edu.wpi.first.wpilibj.PowerDistribution;
import edu.wpi.first.wpilibj.PowerDistribution.ModuleType;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;


public class Robot extends LoggedRobot {
  private Command m_autonomousCommand;

  private final RobotContainer m_robotContainer;

  
  public Robot() {
    Logger.recordMetadata("ProjectName", "MyProject"); 

    if (isReal()) {
      Logger.addDataReceiver(new WPILOGWriter("/media/sda1/")); 
      Logger.addDataReceiver(new NT4Publisher()); 
      new PowerDistribution(1, ModuleType.kRev); 
    } else {
      Logger.addDataReceiver(new NT4Publisher()); 
    }

    
    
    Logger.start(); 
                    
    m_robotContainer = new RobotContainer(isReal());
  }

  
  @Override
  public void robotPeriodic() {
    
    
    
    
    
    
    
    CommandScheduler.getInstance().run();
  }

  
  @Override
  public void disabledInit() {
  }

  @Override
  public void disabledPeriodic() {
  }

  
  @Override
  public void autonomousInit() {
    m_autonomousCommand = m_robotContainer.getAutonomousCommand();

    
    if (m_autonomousCommand != null) {
      m_autonomousCommand.schedule();
    }
  }

  
  @Override
  public void autonomousPeriodic() {
  }

  @Override
  public void teleopInit() {
    
    
    
    
    if (m_autonomousCommand != null) {
      m_autonomousCommand.cancel();
    }
  }

  
  @Override
  public void teleopPeriodic() {
  }

  @Override
  public void testInit() {
    
    CommandScheduler.getInstance().cancelAll();
  }

  
  @Override
  public void testPeriodic() {
  }

  
  @Override
  public void simulationInit() {
  }

  
  @Override
  public void simulationPeriodic() {
  }
}
