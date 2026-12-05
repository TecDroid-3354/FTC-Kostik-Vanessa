package org.firstinspires.ftc.teamcode.subsystems.intake

import com.qualcomm.robotcore.hardware.HardwareMap
import org.firstinspires.ftc.robotcore.external.Telemetry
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
        motor.setPower(0.7) }

    fun turnOuttake(){
        motor.setPower(-1.0)
    }
    fun turnOffIntake(){
        motor.setPower(0.0)
    }

}