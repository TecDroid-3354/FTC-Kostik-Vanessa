package org.firstinspires.ftc.teamcode.subsystems.arm

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.hardware.servos.ServoEx
import org.firstinspires.ftc.teamcode.subsystems.arm.ArmConstants.Positions.deployed
import org.firstinspires.ftc.teamcode.subsystems.arm.ArmConstants.Positions.closed

class Arm(hardwareMap: HardwareMap) {

    var leftServo: ServoEx = ServoEx(hardwareMap, ArmConstants.Identification.armLeftId, 0.0, 20.0)
    var rightServo: ServoEx = ServoEx(hardwareMap, ArmConstants.Identification.armRightId, 0.0,20.0)

    init {
        leftServo.setInverted(ArmConstants.Configuration.inverted)
            .setCachingTolerance(ArmConstants.Configuration.PositionLimits.degrees)
        rightServo.setInverted(ArmConstants.Configuration.inverted)
            .setCachingTolerance(ArmConstants.Configuration.PositionLimits.degrees)
    }

    private fun deploy() {
        leftServo.set(ArmConstants.Positions.deployed.degrees)
        rightServo.set(ArmConstants.Positions.deployed.degrees)
    }

    private fun close() {
        leftServo.set(ArmConstants.Positions.closed.degrees)
        rightServo.set(ArmConstants.Positions.closed.degrees)
    }

    fun currentArmAngle(): Double {
        return leftServo.rawPosition
        return rightServo.rawPosition
    }

    fun deployCMD(): Command {
        return InstantCommand({ deploy() })
    }

    fun closeCMD(): Command {
        return InstantCommand({ close() })
    }

    fun angleZero() {
        leftServo.set(0.0)
        rightServo.set(0.0)
    }
}
