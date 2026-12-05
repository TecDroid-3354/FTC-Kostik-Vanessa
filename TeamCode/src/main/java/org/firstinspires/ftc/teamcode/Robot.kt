package org.firstinspires.ftc.teamcode

import com.pedropathing.math.Pose
import com.pedropathing.paths.Path
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot
import com.qualcomm.robotcore.hardware.HardwareMap
import com.qualcomm.robotcore.hardware.IMU
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.gamepad.GamepadEx
import com.seattlesolvers.solverslib.geometry.Pose2d
import com.seattlesolvers.solverslib.pedroCommand.TurnToCommand
import org.firstinspires.ftc.robotcore.external.Telemetry
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit
import org.firstinspires.ftc.teamcode.subsystems.exampleSubsystem.ExampleSubsystem
import org.firstinspires.ftc.teamcode.subsystems.pedroDrive.PedroDrive
import org.firstinspires.ftc.teamcode.subsystems.tankDrive.TankDrive
import org.firstinspires.ftc.teamcode.utils.Alliance
import org.firstinspires.ftc.teamcode.utils.Angle
import org.firstinspires.ftc.teamcode.utils.TecDroidRobot
import org.firstinspires.ftc.teamcode.utils.autonomous.PoseTracker
import org.firstinspires.ftc.teamcode.utils.extensions.circle
import org.firstinspires.ftc.teamcode.utils.extensions.onFalse
import org.firstinspires.ftc.teamcode.utils.extensions.onTrue

class Robot(
    private val alliance: Alliance,
    private val hardwareMap: HardwareMap,
    private val controller: GamepadEx,
    telemetry: Telemetry
): TecDroidRobot(telemetry, hardwareMap) {

    private lateinit var exampleSubsystem: ExampleSubsystem
    lateinit var imu: IMU
    lateinit var chassis: TankDrive
    lateinit var pedroDrive: PedroDrive

    init {
        subsystemInitialization()
    }

    override fun subsystemInitialization() {}

    private fun teleOpSubsystemInitialization() {
        exampleSubsystem = ExampleSubsystem(hardwareMap)
        imu = hardwareMap.get(IMU::class.java, "imu")
        imu.initialize(IMU.Parameters(RevHubOrientationOnRobot(
            RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
            RevHubOrientationOnRobot.UsbFacingDirection.UP
        )))
        imu.resetYaw()
        chassis = TankDrive(hardwareMap, { getAngle() }, Pose2d())
    }

    fun getAngle(): Angle =
        Angle.fromDegrees(AngleUnit.normalizeDegrees(imu.robotYawPitchRollAngles.getYaw(AngleUnit.DEGREES)))

    override fun initLoop() {}

    override fun initTeleOp() {
        teleOpSubsystemInitialization()

        controller.circle()
            .onTrue(InstantCommand({ exampleSubsystem.enableMotor() }))
            .onFalse(InstantCommand({ exampleSubsystem.disableMotor() }))
    }

    override fun initAuto(startingPose: Pose) {
        pedroDrive = PedroDrive(hardwareMap)
        pedroDrive.setPose(startingPose)
    }

    override fun onEnd() {
        if (::pedroDrive.isInitialized) PoseTracker.lastPose = pedroDrive.pose()
    }

    override fun printTelemetry() {
        if (::pedroDrive.isInitialized) {
            val pose = pedroDrive.pose()
            pTelemetry.addData("x", pose.x())
            pTelemetry.addData("y", pose.y())
            pTelemetry.addData("heading", Math.toDegrees(pose.heading()))
        }
    }

    override fun followPathCMD(path: Path, holdEnd: Boolean, maxPower: Double): Command =
        pedroDrive.followPathCMD(path, holdEnd, maxPower)

    fun turnToCMD(heading: Double): Command =
        TurnToCommand(pedroDrive.follower, heading).also { it.addRequirements(pedroDrive) }
}
