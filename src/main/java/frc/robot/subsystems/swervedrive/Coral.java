// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.swervedrive;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.ControlRequest;
import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Coral extends SubsystemBase {
  /** Creates a new Coral. */

  // Motors
  TalonFX leftCoral = new TalonFX(0, "");
  TalonFX rightCoral = new TalonFX(1, "");

  TalonFXConfiguration leftCoralConfig = new TalonFXConfiguration();
  TalonFXConfiguration rightCoralConfig = new TalonFXConfiguration();

  // Initialization
  public Coral() {

    // Set motor configurations
    leftCoralConfig.Voltage.PeakForwardVoltage = 10;
    leftCoralConfig.CurrentLimits.StatorCurrentLimit = 40;
    leftCoralConfig.CurrentLimits.SupplyCurrentLimit = 40;

    rightCoralConfig.Voltage.PeakForwardVoltage = 10;
    rightCoralConfig.CurrentLimits.StatorCurrentLimit = 40;
    rightCoralConfig.CurrentLimits.SupplyCurrentLimit = 40;

    leftCoral.getConfigurator().apply(leftCoralConfig);
    rightCoral.getConfigurator().apply(rightCoralConfig);
  }

  
  public void setLeftMotorVoltage(Double voltage) {
    leftCoral.setVoltage(voltage);
  }
  

  public void setRightMotorVoltage(Double voltage) {
    rightCoral.setVoltage(voltage);
  }


  @Override
  public void periodic() {
    // This method will be called once per scheduler run

    // Smart Dashboard
    SmartDashboard.putBoolean("isCoralInBot", false); // Double check if this is it???
  }
}
