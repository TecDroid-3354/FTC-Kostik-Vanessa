package org.firstinspires.ftc.teamcode.subsystems.shooter

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.SubsystemBase
import org.firstinspires.ftc.teamcode.subsystems.states.ShootingStates
import org.firstinspires.ftc.teamcode.utils.AngularVelocity
import org.firstinspires.ftc.teamcode.utils.devices.OpMotorEx

class Shooter(hardwareMap: HardwareMap): SubsystemBase() {

    private val motor = OpMotorEx(hardwareMap, ShooterConstants.Identification.SHOOTER_MOTOR_ID)

    private var targetVelocity = AngularVelocity.fromRpm(0.0)

    init {
        motor.applyConfigurationAndResetEncoder(ShooterConstants.Configuration.motorConfiguration)
    }

    override fun periodic() {
        motor.applyModeConfiguration(ShooterConstants.Configuration.modeConfiguration)
        //if (targetVelocity.rpm == 0.0) motor.stopMotor() else motor.setVelocity(targetVelocity)
    }

    fun shoot(switch: ShootingStates){
//        when (switch) {
//            ShootingStates.CLOSE -> {targetVelocity = AngularVelocity.fromRpm(ShooterConstants.Tunables.shootingCloseRPM)}
//            ShootingStates.MID -> {targetVelocity = AngularVelocity.fromRpm(ShooterConstants.Tunables.shootingMidRPM)}
//            ShootingStates.LONG -> {targetVelocity = ShooterConstants.Tunables.shootingLongRPM}
//        }
        motor.setPower(1.0)
    }
    fun stopShoot(){
        motor.setPower(0.0)
        //targetVelocity = AngularVelocity.fromRpm(0.0)
    }
    fun shooterRPM(): Double{
        return motor.getVelocity().get().rpm
    }
}

