package org.firstinspires.ftc.teamcode

import com.seattlesolvers.solverslib.command.CommandOpMode
import com.seattlesolvers.solverslib.command.SequentialCommandGroup
import com.seattlesolvers.solverslib.gamepad.GamepadEx
import org.firstinspires.ftc.teamcode.subsystems.tankDrive.TankDriveConstants
import org.firstinspires.ftc.teamcode.utils.Alliance

open class AutonomousBuilder(private val alliance: Alliance): CommandOpMode() {

    private lateinit var controller: GamepadEx
    private lateinit var robot: Robot
    private lateinit var autonomousCommand: SequentialCommandGroup

    override fun initialize() {
        super.reset()
        controller = GamepadEx(gamepad1)
        robot = Robot(alliance, hardwareMap, controller, telemetry)

        robot.initAuto()

        autonomousCommand = SequentialCommandGroup(
            robot.chassis.driveForwardCMD(
                TankDriveConstants.Autonomous.parkPower,
                TankDriveConstants.Autonomous.parkSeconds
            )
        )

        autonomousCommand.schedule()
    }

    override fun initialize_loop() {
        robot.initLoop()
    }

    override fun run() {
        robot.run()
    }

    override fun end() {
        robot.onEnd()
    }
}
