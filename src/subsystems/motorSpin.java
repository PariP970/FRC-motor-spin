package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.RelativeEncoder;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.Constants.DriveConstants;
import frc.robot.Constants.ModuleConstants;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.


public class motorSpin extends SubsystemBase {
  /** Creates a new IntakeSubsystem. */
  private final TalonFX motor;
  private final TalonFXConfiguration driveMotorConfig = new TalonFXConfiguration();
  private final TalonFXConfiguration motorConfig;

	public Command out() {
		
    return Commands.runOnce(() -> spinOut());// calls the spinOut() method
    
     // 'Commands.runOnce()' means "create a command that will do something one time and then finish."
     // '() -> spinOut()' is a short way of saying "when this command runs, call the 'spinOut()' method."
	}
    
  public Command stopCommand(){ 
    return Commands.runOnce(() -> stop()); // Calls stop() method
}
  
  public ShooterSubsytem() {
    
    motor = new TalonFX(14,"*");
    motorConfig = new TalonFXConfiguration();
    motorConfig.smartCurrentLimit(40);
    motor.configure(motorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  public void spinOut(){
    motor.set(0.5);
  //makes motor spin outward
  }
  // makes shooter spin in
  
 
  
  //-1 makes motor spin inwards
  
 
  public void stop(){
    motor.set(0);
  } 
  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}