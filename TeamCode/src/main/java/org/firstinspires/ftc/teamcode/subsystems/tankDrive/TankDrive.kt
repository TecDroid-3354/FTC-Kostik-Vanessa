package org.firstinspires.ftc.teamcode.subsystems.tankDrive

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.command.RunCommand
import com.seattlesolvers.solverslib.command.SequentialCommandGroup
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
        rightMotor = OpMotorEx(hardwareMap, TankDriveConstants.Identification.RIGHT_MOTOR_ID)
        leftMotor = OpMotorEx(hardwareMap, TankDriveConstants.Identification.LEFT_MOTOR_ID)
        configureMotor()
    }

    private fun configureMotor(){
        rightMotor.applyConfigurationAndResetEncoder(TankDriveConstants.Configuration.rightConfiguration)
        leftMotor.applyConfigurationAndResetEncoder(TankDriveConstants.Configuration.leftConfiguration)
    }

    private fun drive(){
        val forward = (controller.rightX * TankDriveConstants.Control.FORWARD_MULTIPLIER)
        val turn = (controller.leftY * TankDriveConstants.Control.TURN_MULTIPLIER)

        leftMotor.setPower(forward + turn)
        rightMotor.setPower (forward - turn)

    }

    fun driveCMD(): Command{
        return RunCommand({drive()}, this)
    }

    private fun driveForward(power: Double) {
        leftMotor.setPower(-power)
        rightMotor.setPower(power)
    }

    fun driveForwardCMD(power: Double, seconds: Double): Command {
        return SequentialCommandGroup(
            RunCommand({ driveForward(power) }, this).withTimeout((seconds * 1000).toLong()),
            InstantCommand({ driveForward(0.0) }, this)
        )
    }
}