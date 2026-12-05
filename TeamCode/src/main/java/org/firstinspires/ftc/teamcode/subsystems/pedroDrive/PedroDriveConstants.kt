package org.firstinspires.ftc.teamcode.subsystems.pedroDrive

import com.bylazar.configurables.annotations.Configurable
import org.firstinspires.ftc.teamcode.subsystems.tankDrive.TankDriveConstants

object PedroDriveConstants {

    object Identification {
        const val PINPOINT_ID = "pinpoint"
    }

    object PhysicalCharacteristics {
        val INCHES_PER_TICK: Double
            get() = 2.0 * Math.PI * TankDriveConstants.PhysicalCharacteristics.WHEEL_RADIUS.inches /
                (TankDriveConstants.PhysicalCharacteristics.COUNTS_PER_REV * TankDriveConstants.PhysicalCharacteristics.GEAR_RATIO)
    }

    @Configurable
    object Tunables {
        @JvmField var headingP = 1.5
        @JvmField var headingD = 0.05
        @JvmField var translationalP = 0.1
        @JvmField var maxForwardVelocity = 50.0
        @JvmField var maxStrafeVelocity = 10.0
        @JvmField var forwardDeceleration = 60.0
        @JvmField var strafeDeceleration = 500.0
        @JvmField var linearBrake = 0.02
        @JvmField var quadraticBrake = 0.002
        @JvmField var headingLinearBrake = 0.05
        @JvmField var headingQuadraticBrake = 0.01
    }
}
