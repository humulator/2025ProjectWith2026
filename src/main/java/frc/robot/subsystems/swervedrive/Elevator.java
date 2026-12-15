// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.swervedrive;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.MotorAlignmentValue;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;


public class Elevator extends SubsystemBase {
  /** Creates a new Elevator. */
  TalonFX leftElevator = new TalonFX(0);
  TalonFX rightElevator = new TalonFX(0);


  public Elevator() {
    TalonFXConfiguration leftElevatorConfig = new TalonFXConfiguration();
    //TalonFXConfiguration rightElevatorConfig = new TalonFXConfiguration();

    leftElevatorConfig.CurrentLimits.StatorCurrentLimit = 40;
    leftElevatorConfig.CurrentLimits.SupplyCurrentLimit = 40;
    leftElevatorConfig.CurrentLimits.StatorCurrentLimitEnable = true;
    leftElevatorConfig.CurrentLimits.SupplyCurrentLimitEnable = true;

    leftElevatorConfig.Slot0.kP = 0.1;
    leftElevatorConfig.Slot0.kI = 0;
    leftElevatorConfig.Slot0.kD = 0;
    leftElevatorConfig.Slot0.kG = 0.5;
    leftElevatorConfig.Slot0.kV = 0;
    leftElevatorConfig.Slot0.kA = 0;
    leftElevatorConfig.Slot0.kS = 0;

    leftElevatorConfig.Voltage.PeakForwardVoltage = 10;
    leftElevatorConfig.Voltage.PeakReverseVoltage = -10;
    
    leftElevatorConfig.MotionMagic.MotionMagicAcceleration = 60;
    leftElevatorConfig.MotionMagic.MotionMagicJerk = 100;

    leftElevatorConfig.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;
    
    leftElevator.getConfigurator().apply(leftElevatorConfig);
    //left elevator stuff ^^^

    //rightElevatorConfig.CurrentLimits.StatorCurrentLimit = 40;
    //rightElevatorConfig.CurrentLimits.SupplyCurrentLimit = 40;
    //rightElevatorConfig.CurrentLimits.StatorCurrentLimitEnable = true;
    //rightElevatorConfig.CurrentLimits.SupplyCurrentLimitEnable = true;

    //rightElevatorConfig.Slot0.kP = 0.1;
    //rightElevatorConfig.Slot0.kI = 0;
    //rightElevatorConfig.Slot0.kD = 0;
    //rightElevatorConfig.Slot0.kG = 0.5;
    //rightElevatorConfig.Slot0.kV = 0;
    //rightElevatorConfig.Slot0.kA = 0;
    //rightElevatorConfig.Slot0.kS = 0;
    
    //rightElevatorConfig.Voltage.PeakForwardVoltage = 10;
    //rightElevatorConfig.Voltage.PeakReverseVoltage = -10;

    //rightElevatorConfig.MotionMagic.MotionMagicAcceleration = 60;
    //rightElevatorConfig.MotionMagic.MotionMagicJerk = 100;


    //rightElevator.getConfigurator().apply(leftElevatorConfig);
    //right elevator stuff ^^^ actually might not need it because it follows leftelevator :sob:
    rightElevator.setControl(new Follower(leftElevator.getDeviceID(), MotorAlignmentValue.Opposed));
  }

  @Override
  public void periodic() {
    SmartDashboard.putNumber("MOTOR HEIGHT: ", rightElevator.getPosition().getValueAsDouble());
    // This method will be called once per scheduler run
  }

  public void goToHeight(double rotations) {
    leftElevator.setControl(new MotionMagicVoltage(rotations));

  }

}
