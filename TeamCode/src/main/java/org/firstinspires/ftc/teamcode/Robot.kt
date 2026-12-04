package org.firstinspires.ftc.teamcode

import com.pedropathing.math.Pose
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot
import com.qualcomm.robotcore.hardware.HardwareMap
import com.qualcomm.robotcore.hardware.IMU
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.gamepad.GamepadEx
import org.firstinspires.ftc.robotcore.external.Telemetry
import org.firstinspires.ftc.teamcode.subsystems.arm.Arm
import org.firstinspires.ftc.teamcode.subsystems.intake.Intake
import org.firstinspires.ftc.teamcode.subsystems.lid.Lid
import org.firstinspires.ftc.teamcode.subsystems.tankDrive.TankDrive
import org.firstinspires.ftc.teamcode.utils.Alliance
import org.firstinspires.ftc.teamcode.utils.Angle
import org.firstinspires.ftc.teamcode.utils.TecDroidRobot
import org.firstinspires.ftc.teamcode.utils.extensions.b
import org.firstinspires.ftc.teamcode.utils.extensions.onFalse
import org.firstinspires.ftc.teamcode.utils.extensions.onTrue
import org.firstinspires.ftc.teamcode.utils.extensions.rightTrigger
import org.firstinspires.ftc.teamcode.utils.extensions.square
import org.firstinspires.ftc.teamcode.utils.extensions.triangle
import org.firstinspires.ftc.teamcode.utils.extensions.x
import java.util.function.Supplier
import kotlin.math.absoluteValue

class Robot(
    private val alliance: Alliance,
    private val hardwareMap: HardwareMap,
    private val controller: GamepadEx,
    telemetry: Telemetry
) : TecDroidRobot(telemetry, hardwareMap) {

    lateinit var lid : Lid
    lateinit var intake : Intake
    lateinit var arm : Arm

    lateinit var tankDrive : TankDrive

    lateinit var imu: IMU

    /* Initialize your subsystems and follower here */
    override fun subsystemInitialization() {
        lid = Lid(hardwareMap = hardwareMap)
        intake = Intake(hardwareMap = hardwareMap)
        arm = Arm(hardwareMap = hardwareMap)
        imu = hardwareMap.get(IMU::class.java, "imu")
        val revOrientacion = RevHubOrientationOnRobot(
            RevHubOrientationOnRobot.LogoFacingDirection.BACKWARD,
            RevHubOrientationOnRobot.UsbFacingDirection.DOWN
        )
        imu.initialize((IMU.Parameters(revOrientacion)))
        imu.resetYaw()
        TankDrive = tankDrive(hardwareMap, { getAngle() }, startingpose)
        tankDrive = TankDrive(hardwareMap = hardwareMap)
    }
    fun getAngle(): Angle {
        return Angle(fromDegrees = imu.angularOrientation.firstAngle.toDouble())
    }

    /* Runs indefinitely after the init button on the DS is pressed. Stops when play button is pressed */
    override fun initLoop() {}

    /* Initialize your teleop controller commands here */
    override fun initTeleOp() {
        // Chassis default command
        tankDrive.defaultCommand = tankDrive.driveCMD({controller.leftY}, {controller.rightX})
        // Build Commands:
        // controller.button().onTrue(Command)

        controller.x().onTrue(intake.turnOnIntakeCMD())
        controller.x().onFalse(intake.turnOffIntakeCMD())


        controller.triangle().
            .onTrue(lid.deployCMD())

        controller.square()
            .onTrue(lid.closeCMD())

        controller.b().and(controller.rightTrigger())
            .onTrue(arm.deployCMD())
            .onFalse(arm.closeCMD())
    }

    /* Initialize your auto commands here, set chassis alliance and starting pose */
    override fun initAuto(startingPose: Pose) {}

    /* When the teleop ends, declare what to do */
    override fun onEnd() {}

    /* Print telemetry using the pTelemetry object on RobotConstants.Telemetry. It will be printed on both Panels and Driver Hub */
    override fun printTelemetry() {
        pTelemetry.addData("Robot Pose", 1.0)
    }

    /**
    - @return the Pedro's Follower
     */

    /* Common method to follow any path */
    override fun followPathCMD(
        path: com.pedropathing.paths.Path,
        holdEnd: Boolean,
        maxPower: Double
    ): Command {
        return InstantCommand()
    }
}