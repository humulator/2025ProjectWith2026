// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.swervedrive;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;

import au.grapplerobotics.ConfigurationFailedException;
import au.grapplerobotics.LaserCan;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Coral extends SubsystemBase {
  // Sensor
  LaserCan sensor;

  // Motors
  TalonFX leftCoral = new TalonFX(0, "");
  TalonFX rightCoral = new TalonFX(1, "");

  TalonFXConfiguration leftCoralConfig = new TalonFXConfiguration();
  TalonFXConfiguration rightCoralConfig = new TalonFXConfiguration();

  /** Creates a new Coral. */
  public Coral() {

    // Set sensor
    sensor = new LaserCan(0);
    try {
      sensor.setRangingMode(LaserCan.RangingMode.SHORT);
      sensor.setRegionOfInterest(new LaserCan.RegionOfInterest(8, 8, 16, 16));
      sensor.setTimingBudget(LaserCan.TimingBudget.TIMING_BUDGET_33MS);
    } catch (ConfigurationFailedException e) {
      System.out.println("Configuration failed! " + e);
    }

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

  public void setBothMotorVoltage(Double voltage) {
    leftCoral.setVoltage(voltage);
    rightCoral.setVoltage(voltage);
  }

  public boolean getIsCoralInBot() {
    LaserCan.Measurement measurement = sensor.getMeasurement();

    // Check if the data is valid
    if (measurement != null && measurement.status == LaserCan.LASERCAN_STATUS_VALID_MEASUREMENT) {
      return measurement.distance_mm < 75.0;
    } else {
      return false;
    }
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run

    // Smart Dashboard
    SmartDashboard.putBoolean("isCoralInBot", getIsCoralInBot());
  }
}
