package org.firstinspires.ftc.teamcode.subsystems.hood

import org.firstinspires.ftc.teamcode.utils.Angle

object HoodConstants {
    object Identification {
        const val hoodId = "hoodServo"
    }

    object Configuration {
        val isInverted = false
        val hoodCloseAngle = Angle.fromDegrees(30.0)
        val hoodMidAngle = Angle.fromDegrees(40.0)
        val hoodLongAngle = Angle.fromDegrees(50.0)
    }
}
