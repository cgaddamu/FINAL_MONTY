



package frc.robot.subsystems.hood;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.shooter.Shooter;

public class HoodState extends Command {

  public final Shooter shooterSub;


  
  public HoodState(Shooter hood) {
    this.shooterSub = hood;
  }

  
  @Override
  public void initialize() {
    shooterSub.setHood(!shooterSub.getHood());
  }

  
  @Override
  public boolean isFinished() {
    return true;
  }
}