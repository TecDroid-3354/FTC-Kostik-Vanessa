package org.firstinspires.ftc.teamcode

import com.seattlesolvers.solverslib.command.CommandOpMode
import com.seattlesolvers.solverslib.command.SequentialCommandGroup
import com.seattlesolvers.solverslib.gamepad.GamepadEx
import org.firstinspires.ftc.teamcode.opmodes.autonomous.AutonomousPaths
import org.firstinspires.ftc.teamcode.utils.Alliance

open class AutonomousBuilder(private val alliance: Alliance): CommandOpMode() {

    private lateinit var controller: GamepadEx
    private lateinit var robot: Robot
    private lateinit var paths: AutonomousPaths
    private lateinit var autonomousCommand: SequentialCommandGroup

    override fun initialize() {
        super.reset()
        controller = GamepadEx(gamepad1)
        robot = Robot(alliance, hardwareMap, controller, telemetry)
        paths = AutonomousPaths(alliance)

        robot.initAuto(paths.start)

        autonomousCommand = SequentialCommandGroup(
            *paths.segments.flatMap {
                listOf(robot.turnToCMD(it.heading), robot.followPathCMD(it.path, false, 1.0))
            }.toTypedArray()
        )

        waitForStart()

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
