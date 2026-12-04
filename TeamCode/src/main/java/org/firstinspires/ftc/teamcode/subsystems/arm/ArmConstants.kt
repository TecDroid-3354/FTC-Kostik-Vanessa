package org.firstinspires.ftc.teamcode.subsystems.arm

import com.qualcomm.robotcore.hardware.PIDFCoefficients
import org.firstinspires.ftc.teamcode.utils.Angle
import org.firstinspires.ftc.teamcode.utils.configurations.servoControlModeConfiguration.ServoRunToPositionModeConfiguration

object ArmConstants {

    object Identification {
        const val armId = "arm"
    }

    object Configuration {
        private const val inverted = false
        private const val gearRatio = 3.0 / 5.0
        private val positionLimits = Angle.fromDegrees(0.0)..Angle.fromDegrees(90.0)
        private val pidfCoefficients = PIDFCoefficients(2.0, 0.0, 0.5, 0.2)
        private val positionTolerance = Angle.fromDegrees(1.0)
        private const val absoluteId = Identification.armId

        val servoConfig: ServoRunToPositionModeConfiguration = ServoRunToPositionModeConfiguration()
            .withInverted(inverted)
            .withGearRatio(gearRatio)
            .withPositionLimits(positionLimits)
            .withPIDFCoefficients(pidfCoefficients)
            .withPositionTolerance(positionTolerance)
            .withAbsoluteId(absoluteId)
    }

    object Positions {
        val closed = Angle.fromDegrees(0.0)
        val deployed = Angle.fromDegrees(90.0)
    }
}