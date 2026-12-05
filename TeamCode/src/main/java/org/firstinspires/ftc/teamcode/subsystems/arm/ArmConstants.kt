package org.firstinspires.ftc.teamcode.subsystems.arm

import org.firstinspires.ftc.teamcode.utils.Angle

object ArmConstants {

    object Identification{
        val armLeftId = "leftArmServo"
        val armRightId = "rightArmServo"
    }
    object Configuration {
        val inverted = false
        val PositionLimits = Angle.fromDegrees(90.0)
    }
    object Positions{
        val closed = Angle.fromDegrees(0.0)
        val deployed = Angle.fromDegrees(90.0)
    }
}
