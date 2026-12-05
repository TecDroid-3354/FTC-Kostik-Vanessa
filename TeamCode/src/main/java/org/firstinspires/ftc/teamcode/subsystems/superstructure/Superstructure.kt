package org.firstinspires.ftc.teamcode.subsystems.superstructure

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.command.SubsystemBase
import org.firstinspires.ftc.robotcore.external.Telemetry
import org.firstinspires.ftc.teamcode.subsystems.arm.Arm
import org.firstinspires.ftc.teamcode.subsystems.hood.Hood
import org.firstinspires.ftc.teamcode.subsystems.intake.Intake
import org.firstinspires.ftc.teamcode.subsystems.shooter.Shooter
import org.firstinspires.ftc.teamcode.subsystems.states.ShootingStates

class Superstructure(val hardwareMap: HardwareMap, val telemetry: Telemetry): SubsystemBase() {

    var shootingState = ShootingStates.LONG
    lateinit var hood: Hood
    lateinit var intake: Intake
    lateinit var shooter: Shooter
    lateinit var arm : Arm

    init {
        subsystemInitialization()
    }

    fun subsystemInitialization(){
        hood = Hood(hardwareMap)
        intake = Intake(hardwareMap, telemetry)
        shooter = Shooter(hardwareMap)
        arm = Arm(hardwareMap)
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

    fun setArmClosedCMD(): Command {
        return arm.closeCMD()
    }

    fun adjustHoodCMD(switch: ShootingStates): Command {
        return InstantCommand({
            shootingState = switch
            hood.hoodAngle(switch)
        })
    }

    fun shootSequenceCMD(): Command{
        return shootCMD(shootingState)

    }
    fun toggleArmCMD(): Command {
        return arm.toggleCMD()
    }

    fun currentSwitch(): String{
        return shootingState.name
    }
    fun shooterRPM(): Double{
        return shooter.shooterRPM()
    }
    fun reverseShooterCMD(): Command {
        return InstantCommand({ shooter.reverse(shootingState) })
    }
}
