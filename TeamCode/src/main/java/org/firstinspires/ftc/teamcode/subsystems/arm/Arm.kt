package org.firstinspires.ftc.teamcode.subsystems.arm

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.hardware.servos.ServoEx

class Arm(hardwareMap: HardwareMap) {

    private val leftServo = ServoEx(
        hardwareMap,
        ArmConstants.Identification.armLeftId,
        0.0,
        180.0
    )
    private val rightServo = ServoEx(
        hardwareMap,
        ArmConstants.Identification.armRightId,
        0.0,
        181.0
    )

    private var isOpen = false

    init {
        leftServo.setInverted(ArmConstants.Configuration.inverted)
        rightServo.setInverted(ArmConstants.Configuration.inverted)
        close()
    }

    private fun open() {
        val angle = ArmConstants.Positions.open.degrees
        leftServo.set(angle)
        rightServo.set(angle)
        isOpen = true
    }

    private fun close() {
        val angle = ArmConstants.Positions.closed.degrees
        leftServo.set(angle)
        rightServo.set(angle)
        isOpen = false
    }

    fun currentArmAngle(): Double {
        return if (isOpen) {
            ArmConstants.Positions.open.degrees
        } else {
            ArmConstants.Positions.closed.degrees
        }
    }

    fun toggleCMD(): Command {
        return InstantCommand({
            if (isOpen) close() else open()
        })
    }

    fun closeCMD(): Command {
        return InstantCommand({ close() })
    }
}
