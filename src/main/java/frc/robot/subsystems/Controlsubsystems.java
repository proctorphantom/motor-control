// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import java.security.Key;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.PositionDutyCycle;
import com.ctre.phoenix6.controls.VelocityDutyCycle;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Controlsubsystems extends SubsystemBase {
public static TalonFX compassMotor =new TalonFX(1);


private static TalonFXConfiguration compassConfig =new TalonFXConfiguration();

private static VelocityDutyCycle VelocityDutyCycle = new VelocityDutyCycle(0);
private static PositionDutyCycle positionDutyCycle = new PositionDutyCycle(0);
/** Creates a new Controlsubsystems. */
  public Controlsubsystems() {
Configcomapass();
  }

  @Override
  public void periodic() {
    SmartDashboard.putNumber("compass motor velocity", compassMotor.getVelocity().getValueAsDouble());
    // This method will be called once per scheduler run
  }
public static void setcompassSpeed(double percent) {
percent /= 100;
compassMotor.set(percent);
  }
public static void stopcompass(){
    compassMotor.set(0);
} 

public static void setcompassvelocity(double rps){
compassMotor.setControl(VelocityDutyCycle.withVelocity(rps).withSlot(0));
}
public static void setcompassposition(double rotations){
}
private static void Configcomapass(){
  compassMotor.setPosition(0);

compassConfig.Slot0.kP = 0.01;//power / oomph
compassConfig.Slot0.kI = 0.0;//power over time
compassConfig.Slot0.kD = 0.0;//smoothening towards setpoint

compassConfig.Slot1.kP = 0.01;//power / oomph
compassConfig.Slot1.kI = 0.0;//power over time
compassConfig.Slot1.kD = 0.0;//smoothening towards setpoint

compassMotor.getConfigurator().apply(compassConfig);
}
}