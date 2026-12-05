package org.firstinspires.ftc.teamcode.subsystems.tankDrive

import com.bylazar.configurables.annotations.Configurable
import com.seattlesolvers.solverslib.hardware.motors.Motor
import org.firstinspires.ftc.teamcode.utils.configurations.OpMotorExConfiguration
import org.firstinspires.ftc.teamcode.utils.configurations.genericConfigurations.GenericMotorConfiguration
import org.firstinspires.ftc.teamcode.utils.configurations.motorControlModeConfiguration.MotorPercentageModeConfiguration

object TankDriveConstants {

    object Identification {
        const val RIGHT_MOTOR_ID = "rightMotor"
        const val LEFT_MOTOR_ID = "leftMotor"
    }

    @Configurable
    object Autonomous {
        @JvmField
        var parkPower = 0.4
        @JvmField
        var parkSeconds = 1.0
    }

    // Usado por TankDrive (TeleOp)
    object Configuration{

        private val rightMotorInverted = false
        private val leftMotorInverted = false
        private val gearRatio = 1.0/1.0
        private val zeroPowerBehavior = Motor.ZeroPowerBehavior.FLOAT


        private val rightMotorConfiguration = GenericMotorConfiguration()
            .withInverted(rightMotorInverted)
            .withGearRatio(gearRatio)
            .withZeroPowerBehavior(zeroPowerBehavior)

        private val rightControlConfiguration = MotorPercentageModeConfiguration()
            .withMaxPower(1.0)

        private val leftMotorConfiguration = GenericMotorConfiguration()
            .withInverted(leftMotorInverted)
            .withGearRatio(gearRatio)
            .withZeroPowerBehavior(zeroPowerBehavior)

        private val leftControlConfiguration = MotorPercentageModeConfiguration()
            .withMaxPower(1.0)

        val rightConfiguration = OpMotorExConfiguration(
            rightMotorConfiguration,
            rightControlConfiguration)

        val leftConfiguration = OpMotorExConfiguration(
            leftMotorConfiguration,
            leftControlConfiguration
        )
    }

    object Control {
        const val FORWARD_MULTIPLIER = 3.5
        const val TURN_MULTIPLIER = -7.0
    }
}
