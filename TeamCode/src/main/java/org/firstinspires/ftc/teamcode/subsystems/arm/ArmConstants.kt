package org.firstinspires.ftc.teamcode.subsystems.arm

import org.firstinspires.ftc.teamcode.utils.Angle

object ArmConstants {

    object Identification {
        const val armLeftId = "leftArmServo"
        const val armRightId = "rightArmServo"
    }

    object Configuration {
        const val inverted = false
    }

    object Positions {
        val closed = Angle.fromDegrees(120.0)
        val open = Angle.fromDegrees(0.0)
    }
}
