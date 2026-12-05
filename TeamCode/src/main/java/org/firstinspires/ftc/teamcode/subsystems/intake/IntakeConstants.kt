package org.firstinspires.ftc.teamcode.subsystems.intake

import com.seattlesolvers.solverslib.hardware.motors.Motor

import org.firstinspires.ftc.teamcode.utils.configurations.OpMotorExConfiguration
import org.firstinspires.ftc.teamcode.utils.configurations.motorControlModeConfiguration.MotorPercentageModeConfiguration
import org.firstinspires.ftc.teamcode.utils.configurations.genericConfigurations.GenericMotorConfiguration

object IntakeConstants {
    object Identification{

        val intakeId = "intakeMotor"
    }
    object Configuration{

        private val isMotorInverted = false
        private val zeroPowerBehavior = Motor.ZeroPowerBehavior.FLOAT
        private val gearRatio = 1.0/1.0

        private val genericConf = GenericMotorConfiguration()
            .withInverted(isMotorInverted)
            .withZeroPowerBehavior(zeroPowerBehavior)
            .withGearRatio(gearRatio)

        val controlConf = MotorPercentageModeConfiguration()
            .withMaxPower(1.0)

        val config = OpMotorExConfiguration(genericMotorConfiguration =  genericConf, controlConf)
    }
}
