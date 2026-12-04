package org.firstinspires.ftc.teamcode.subsystems.arm

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.command.SubsystemBase
import org.firstinspires.ftc.teamcode.subsystems.arm.ArmConstants.Positions.closed
import org.firstinspires.ftc.teamcode.subsystems.arm.ArmConstants.Positions.deployed
import org.firstinspires.ftc.teamcode.utils.devices.OpServoEx

class Arm(hardwareMap: HardwareMap) : SubsystemBase() {

    private val servo: OpServoEx = OpServoEx(
        hardwareMap,
        ArmConstants.Identification.armId
    )

    init {
        servo.applyConfiguration(ArmConstants.Configuration.servoConfig)
    }

    private fun deploy() {
        servo.runToPosition(deployed)
    }

    private fun close() {
        servo.runToPosition(closed)
    }

    fun deployCMD(): Command {
        return InstantCommand({ deploy() }, this)
    }

    fun closeCMD(): Command {
        return InstantCommand({ close() }, this)
    }
}