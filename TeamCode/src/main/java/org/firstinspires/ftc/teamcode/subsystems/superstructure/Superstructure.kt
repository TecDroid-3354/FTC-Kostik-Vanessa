package org.firstinspires.ftc.teamcode.subsystems.superstructure

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.command.SequentialCommandGroup
import com.seattlesolvers.solverslib.command.SubsystemBase
import com.seattlesolvers.solverslib.command.WaitCommand
import org.firstinspires.ftc.robotcore.external.Telemetry
import org.firstinspires.ftc.teamcode.subsystems.arm.Arm
import org.firstinspires.ftc.teamcode.subsystems.arm.ArmConstants
import org.firstinspires.ftc.teamcode.subsystems.hood.Hood
import org.firstinspires.ftc.teamcode.subsystems.intake.Intake
import org.firstinspires.ftc.teamcode.subsystems.shooter.Shooter
import org.firstinspires.ftc.teamcode.subsystems.states.ShootingStates
import org.firstinspires.ftc.teamcode.utils.Angle
import kotlin.time.Instant

class Superstructure(val hardwareMap: HardwareMap, val telemetry: Telemetry): SubsystemBase() {

    var shootingState = ShootingStates.LONG
    lateinit var hood: Hood
    lateinit var intake: Intake
    lateinit var shooter: Shooter
    lateinit var arm : Arm

    var armAngle = ArmConstants.Positions.closed

    init {
        subsystemInitialization()
    }

    fun subsystemInitialization(){
        hood = Hood(hardwareMap)
        intake = Intake(hardwareMap, telemetry)
        shooter = Shooter(hardwareMap)
        arm = Arm(hardwareMap)
    }
    fun change(switch: ShootingStates) {
        when (switch) {
            ShootingStates.CLOSE -> {hood.hoodAngle(switch)}
            ShootingStates.MID -> {hood.hoodAngle(switch)}
            ShootingStates.LONG -> {hood.hoodAngle(switch)}
        }
    }

    fun turnOnIntakeCMD() : Command {
        return InstantCommand({intake.turnOnIntake() })
    }
    fun turnOuttakeCMD(): Command {
        return InstantCommand({intake.turnOuttake()})
    }
    fun turnOffIntakeCMD() : Command{
        return InstantCommand({intake.turnOffIntake() })
    }

    fun shootCMD(switch: ShootingStates): Command{
        return InstantCommand({shooter.shoot(switch)})
    }

    fun stopCMD(): Command {
        return InstantCommand({shooter.stopShoot()})
    }

    fun setHoodZeroCMD(): Command{
        return InstantCommand({hood.angleZero()})
    }

    fun setArmZeroCMD(): Command {
        return InstantCommand({arm.angleZero()})
    }

    fun adjustHoodCMD(switch: ShootingStates) : Command {
        return SequentialCommandGroup(
            InstantCommand({change(switch)}),
            hood.hoodAngleCMD(shootingState)
        )
    }

    fun shootSequenceCMD(): Command{
        return SequentialCommandGroup(
            shootCMD(shootingState),
            WaitCommand(2000),
            InstantCommand({intake.turnOnIntake()})
        )
    }
    fun stopSequenceCMD(): Command{
        return SequentialCommandGroup(
            stopCMD(),
            turnOffIntakeCMD()
        )
    }

    fun toggleArmCMD(): Command{
        if (armAngle < ArmConstants.Positions.closed){
            return InstantCommand({arm.deployCMD()})
        } else {
            return InstantCommand({arm.closeCMD()})
        }
    }

    fun currentSwitch(): String{
        return shootingState.name
    }
    fun shooterRPM(): Double{
        return shooter.shooterRPM()
    }
}
