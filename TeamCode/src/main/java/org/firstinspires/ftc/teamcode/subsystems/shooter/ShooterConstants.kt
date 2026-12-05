package org.firstinspires.ftc.teamcode.subsystems.shooter

import com.bylazar.configurables.annotations.Configurable
import com.qualcomm.robotcore.hardware.PIDCoefficients
import com.seattlesolvers.solverslib.controller.wpilibcontroller.SimpleMotorFeedforward
import com.seattlesolvers.solverslib.hardware.motors.Motor
import org.firstinspires.ftc.teamcode.utils.AngularVelocity
import org.firstinspires.ftc.teamcode.utils.configurations.OpMotorExConfiguration
import org.firstinspires.ftc.teamcode.utils.configurations.controlModeConfigurations.PercentageModeConfiguration
import org.firstinspires.ftc.teamcode.utils.configurations.controlModeConfigurations.VelocityModeConfiguration
import org.firstinspires.ftc.teamcode.utils.configurations.genericConfigurations.GenericMotorConfiguration

object ShooterConstants {

    object Identification {
        const val SHOOTER_MOTOR_ID = "shooterMotor"
    }

    object PhysicalCharacteristics {
        const val GEAR_RATIO = 1.0
        const val COUNTS_PER_REV = 28.0
    }

    @Configurable
    object Tunables {
        @JvmField
        var velocityCoefficients = PIDCoefficients(2.5, 0.0, 0.0)
        @JvmField
        var feedforward = SimpleMotorFeedforward(7.0, 0.0, 0.0)
        @JvmField
        var toleranceRpm = 100.0
        @JvmField
        var inverted = false
        var shootingCloseRPM = 3000.0
        var shootingMidRPM = 4000.0
        var shootingLongRPM = AngularVelocity.fromRpm(6000.0)
    }

    object Configuration {
        private val zeroPowerBehavior = Motor.ZeroPowerBehavior.FLOAT

        private val genericConfiguration = GenericMotorConfiguration()
            .withInverted(Tunables.inverted)
            .withGearRatio(PhysicalCharacteristics.GEAR_RATIO)
            .withTicksPerRev(PhysicalCharacteristics.COUNTS_PER_REV)
            .withZeroPowerBehavior(zeroPowerBehavior)


//        val modeConfiguration: VelocityModeConfiguration
//            get() = VelocityModeConfiguration()
//                .withVelocityCoefficients(Tunables.velocityCoefficients)
//                .withFeedforwardCoefficients(Tunables.feedforward)
        val modeConfiguration = PercentageModeConfiguration().withMaxPower(1.0)

        val motorConfiguration = OpMotorExConfiguration()
            .withGenericMotorConfiguration(genericConfiguration)
            .withControlModeConfiguration(modeConfiguration)
    }
}
