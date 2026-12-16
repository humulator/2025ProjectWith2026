// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.swervedrive;

import edu.wpi.first.wpilibj2.command.Command;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class shootL1 extends Command {
  // Coral
  Coral coral = new Coral();

  /** Creates a new shootL1. */
  public shootL1() {
    addRequirements(getRequirements()); // Ask Humza about this.
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    coral.setLeftMotorVoltage(5.00);
    coral.setRightMotorVoltage(10.00);
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {}

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    coral.setLeftMotorVoltage(0.00);
    coral.setRightMotorVoltage(0.00);
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return !coral.getIsCoralInBot();
  }
}
