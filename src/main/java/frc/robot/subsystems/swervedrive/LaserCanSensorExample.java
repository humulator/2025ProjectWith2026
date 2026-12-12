// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.swervedrive;

import au.grapplerobotics.ConfigurationFailedException;
import au.grapplerobotics.LaserCan;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class LaserCanSensorExample extends SubsystemBase {
  /** Creates a new LaserCanSensorExample. */
  LaserCan sensor;

  public LaserCanSensorExample() {
    sensor = new LaserCan(0);
    try {
      sensor.setRangingMode(LaserCan.RangingMode.SHORT);
      sensor.setRegionOfInterest(new LaserCan.RegionOfInterest(8, 8, 16, 16));
      sensor.setTimingBudget(LaserCan.TimingBudget.TIMING_BUDGET_33MS);
    } catch (ConfigurationFailedException e) {
      System.out.println("Configuration failed! " + e);
    }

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
  }
}
