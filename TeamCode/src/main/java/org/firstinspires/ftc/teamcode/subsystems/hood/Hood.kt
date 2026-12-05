package org.firstinspires.ftc.teamcode.subsystems.hood

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.hardware.servos.ServoEx
import org.firstinspires.ftc.teamcode.subsystems.states.ShootingStates

class Hood(hardwareMap: HardwareMap) {

    private val servo: ServoEx = ServoEx(
        hardwareMap,
        HoodConstants.Identification.hoodId,
        0.0,
        180.0
    )

    init {
        servo.setInverted(HoodConstants.Configuration.isInverted)
    }

    fun angleZero() {
        servo.set(0.0)
    }

    fun currentHoodAngle(): Double {
        return servo.rawPosition
    }

    fun hoodAngle(switch: ShootingStates) {
        val angle = when (switch) {
            ShootingStates.CLOSE -> HoodConstants.Configuration.hoodCloseAngle
            ShootingStates.MID -> HoodConstants.Configuration.hoodMidAngle
            ShootingStates.LONG -> HoodConstants.Configuration.hoodLongAngle
        }
        servo.set(angle.degrees)
    }

    fun hoodAngleCMD(switch: ShootingStates): Command {
        return InstantCommand({ hoodAngle(switch) })
    }
}
