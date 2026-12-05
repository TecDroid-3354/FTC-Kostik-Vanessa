package org.firstinspires.ftc.teamcode.subsystems.shooter

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.SubsystemBase
import org.firstinspires.ftc.teamcode.subsystems.states.ShootingStates
import org.firstinspires.ftc.teamcode.utils.AngularVelocity
import org.firstinspires.ftc.teamcode.utils.devices.OpMotorEx

class Shooter(hardwareMap: HardwareMap) : SubsystemBase() {

    private val motor = OpMotorEx(hardwareMap, ShooterConstants.Identification.SHOOTER_MOTOR_ID)

    private var targetVelocity = AngularVelocity.fromRpm(0.0)

    init {
        motor.applyConfigurationAndResetEncoder(ShooterConstants.Configuration.motorConfiguration)
    }

    override fun periodic() {
        if (targetVelocity.rotPerSec == 0.0) {
            motor.stopMotor()
        } else {
            motor.setVelocity(targetVelocity)
        }
    }

    fun shoot(switch: ShootingStates) {
        setTargetVelocity(rpmFor(switch))
    }

    fun stopShoot() {
        targetVelocity = AngularVelocity.fromRpm(0.0)
        motor.stopMotor()
    }

    fun shooterRPM(): Double = motor.getVelocity().get().rpm

    fun reverse(switch: ShootingStates) {
        setTargetVelocity(-rpmFor(switch))
    }

    private fun setTargetVelocity(rpm: Double) {
        targetVelocity = AngularVelocity.fromRpm(rpm)
    }

    private fun rpmFor(switch: ShootingStates): Double = when (switch) {
        ShootingStates.CLOSE -> ShooterConstants.Tunables.shootingCloseRPM
        ShootingStates.MID -> ShooterConstants.Tunables.shootingMidRPM
        ShootingStates.LONG -> ShooterConstants.Tunables.shootingLongRPM
    }
}