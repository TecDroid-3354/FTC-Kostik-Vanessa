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
        val closed = Angle.fromDegrees(118.5)
        val open = Angle.fromDegrees(-20.0)
    }
}
