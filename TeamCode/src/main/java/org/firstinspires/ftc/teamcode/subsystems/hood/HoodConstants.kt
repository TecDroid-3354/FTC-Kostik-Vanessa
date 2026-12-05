package org.firstinspires.ftc.teamcode.subsystems.hood

import org.firstinspires.ftc.teamcode.utils.Angle

object HoodConstants {
    object Identification {
        const val hoodId = "hoodServo"
    }
    object Configuration{
        val isInverted = false
        val PositionLimits = Angle.fromDegrees(180.0)
        var hoodCloseAngle = Angle.fromDegrees(30.0)
        var hoodMidAngle = Angle.fromDegrees(40.0)
        var hoodLongAngle = Angle.fromDegrees(50.0)
    }
}
