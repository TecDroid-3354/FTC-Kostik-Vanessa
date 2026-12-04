package org.firstinspires.ftc.teamcode.subsystems.tankDrive

import com.bylazar.configurables.annotations.Configurable
import com.qualcomm.robotcore.hardware.PIDCoefficients
import com.qualcomm.robotcore.hardware.PIDFCoefficients
import com.seattlesolvers.solverslib.controller.wpilibcontroller.SimpleMotorFeedforward
import com.seattlesolvers.solverslib.hardware.motors.Motor
import com.seattlesolvers.solverslib.trajectory.TrajectoryConfig
import org.firstinspires.ftc.teamcode.utils.AngularVelocity
import org.firstinspires.ftc.teamcode.utils.Distance
import org.firstinspires.ftc.teamcode.utils.LinearVelocity
import org.firstinspires.ftc.teamcode.utils.configurations.OpMotorExConfiguration
import org.firstinspires.ftc.teamcode.utils.configurations.controlModeConfigurations.VelocityModeConfiguration
import org.firstinspires.ftc.teamcode.utils.configurations.genericConfigurations.GenericMotorConfiguration

object TankDriveConstants {

    object Identification {
        const val rightMotorId = "rightMotor"
        const val leftMotorId = "leftMotor"
    }

    object Configuration{

        private val rightMotorInverted = false
        private val leftMotorInverted = false
        private val gearRatio = 1.0/1.0
        private val zeroPowerBehavior = Motor.ZeroPowerBehavior.FLOAT
        private val rightPID = PIDCoefficients(2.0,0.0,0.0)
        private val rightFeedforward = SimpleMotorFeedforward(2.0,0.0)
        private val leftPID = PIDCoefficients(2.0,0.0,0.0)
        private val leftFeedforward = SimpleMotorFeedforward(2.0,0.0)

        private val rightMotorConfiguration = GenericMotorConfiguration()
            .withInverted(rightMotorInverted)
            .withGearRatio(gearRatio)
            .withZeroPowerBehavior(zeroPowerBehavior)

        private val rightControlConfiguration = VelocityModeConfiguration()
            .withVelocityCoefficients(rightPID)
            .withFeedforwardCoefficients(rightFeedforward)

        private val leftMotorConfiguration = GenericMotorConfiguration()
            .withInverted(leftMotorInverted)
            .withGearRatio(gearRatio)
            .withZeroPowerBehavior(zeroPowerBehavior)

        private val leftControlConfiguration = VelocityModeConfiguration()
            .withVelocityCoefficients(leftPID)
            .withFeedforwardCoefficients(leftFeedforward)

        val rightConfiguration = OpMotorExConfiguration(
            rightMotorConfiguration,
            rightControlConfiguration)

        val leftConfiguration = OpMotorExConfiguration(
            leftMotorConfiguration,
            leftControlConfiguration
        )
    }

    object Control {
        const val FORWARD_MULTIPLIER = 7.0
        const val TURN_MULTIPLIER = -7.0
        val threshold = 0.1
        val maxVelocity = AngularVelocity.fromRpm(400.0)
    }
}
