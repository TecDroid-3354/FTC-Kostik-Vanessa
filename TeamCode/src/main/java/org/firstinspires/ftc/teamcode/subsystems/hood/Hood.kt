package org.firstinspires.ftc.teamcode.subsystems.hood

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.hardware.servos.ServoEx
import org.firstinspires.ftc.teamcode.subsystems.states.ShootingStates
import org.firstinspires.ftc.teamcode.utils.Angle


class Hood(hardwareMap: HardwareMap) {

    private val servo: ServoEx = ServoEx(
        hardwareMap,
        HoodConstants.Identification.hoodId,0.0,30.0
    )
    private var setAngle = Angle.fromDegrees(0.0)
    init {
        servo
            .setInverted(HoodConstants.Configuration.isInverted)
            .setCachingTolerance(HoodConstants.Configuration.PositionLimits.degrees)
    }

    fun angleZero() {
        servo.set(0.0)
    }
    fun currentHoodAngle(): Double {
        return servo.rawPosition
    }

    fun hoodAngle(switch: ShootingStates){
        when (switch) {
            ShootingStates.CLOSE -> {setAngle = Angle.fromDegrees(HoodConstants.Configuration.hoodCloseAngle.degrees)}
            ShootingStates.MID -> {setAngle = Angle.fromDegrees(HoodConstants.Configuration.hoodMidAngle.degrees)}
            ShootingStates.LONG -> {setAngle = Angle.fromDegrees(HoodConstants.Configuration.hoodLongAngle.degrees)}
        }
    }

    fun hoodAngleCMD(switch: ShootingStates): Command{
        return InstantCommand({hoodAngle(switch)})
    }
}
