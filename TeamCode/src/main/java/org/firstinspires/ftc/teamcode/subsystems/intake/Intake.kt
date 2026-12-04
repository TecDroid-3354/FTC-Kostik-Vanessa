package org.firstinspires.ftc.teamcode.subsystems.intake

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import org.firstinspires.ftc.robotcore.external.Telemetry
import org.firstinspires.ftc.teamcode.utils.AngularVelocity
import org.firstinspires.ftc.teamcode.utils.devices.OpMotorEx

class Intake(hardwareMap: HardwareMap, val telemetry: Telemetry) {
    val motor : OpMotorEx

    init {
        motor = OpMotorEx(hardwareMap, IntakeConstants.Identification.intakeId)
        configureMotor()
    }

    fun configureMotor(){
        motor.applyConfigurationAndResetEncoder(IntakeConstants.Configuration.config)
    }

    fun turnOnIntake(){
        motor.setVelocity(IntakeConstants.Configuration.targetRPM)
        telemetry.addData("currentRPM", motor.getVelocity())
    }

    fun turnOffIntake(){
        motor.setVelocity(AngularVelocity.fromRpm(0.0))
    }

    fun turnOnIntakeCMD() : Command {
        return InstantCommand({ turnOnIntake() })
    }

    fun turnOffIntakeCMD() : Command{
        return InstantCommand({ turnOffIntake() })
    }
}