package org.firstinspires.ftc.teamcode.subsystems.tankDrive

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.command.RunCommand
import com.seattlesolvers.solverslib.command.SubsystemBase
import com.seattlesolvers.solverslib.gamepad.GamepadEx
import org.firstinspires.ftc.teamcode.utils.AngularVelocity
import org.firstinspires.ftc.teamcode.utils.devices.OpMotorEx
import java.util.function.DoubleSupplier
import kotlin.math.abs

class TankDrive(hardwareMap: HardwareMap, val controller: GamepadEx): SubsystemBase() {

    lateinit var rightMotor: OpMotorEx
    lateinit var leftMotor: OpMotorEx

    init {
        rightMotor = OpMotorEx(hardwareMap, TankDriveConstants.Identification.rightMotorId)
        leftMotor = OpMotorEx(hardwareMap, TankDriveConstants.Identification.leftMotorId)
        configureMotor()
    }

    private fun configureMotor(){
        rightMotor.applyConfigurationAndResetEncoder(TankDriveConstants.Configuration.rightConfiguration)
        leftMotor.applyConfigurationAndResetEncoder(TankDriveConstants.Configuration.leftConfiguration)
    }

    private fun drive(){
        val forward = (controller.rightX * TankDriveConstants.Control.FORWARD_MULTIPLIER)
        val turn = (controller.leftY * TankDriveConstants.Control.TURN_MULTIPLIER)

        leftMotor.setVelocity(TankDriveConstants.Control.maxVelocity * (forward + turn))
        rightMotor.setVelocity(TankDriveConstants.Control.maxVelocity * (forward - turn))

    }

    fun driveCMD(): Command{
        return RunCommand({drive()}, this)
    }
}