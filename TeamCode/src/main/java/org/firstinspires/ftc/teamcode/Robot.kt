package org.firstinspires.ftc.teamcode

import com.pedropathing.math.Pose
import com.pedropathing.paths.Path
import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.SequentialCommandGroup
import com.seattlesolvers.solverslib.gamepad.GamepadEx
import org.firstinspires.ftc.robotcore.external.Telemetry
import org.firstinspires.ftc.teamcode.subsystems.pedroDrive.PedroDrive
import org.firstinspires.ftc.teamcode.subsystems.states.ShootingStates
import org.firstinspires.ftc.teamcode.subsystems.superstructure.Superstructure
import org.firstinspires.ftc.teamcode.subsystems.tankDrive.TankDrive
import org.firstinspires.ftc.teamcode.subsystems.tankDrive.TankDriveConstants
import org.firstinspires.ftc.teamcode.utils.Alliance
import org.firstinspires.ftc.teamcode.utils.TecDroidRobot
import org.firstinspires.ftc.teamcode.utils.autonomous.PoseTracker
import org.firstinspires.ftc.teamcode.utils.extensions.b
import org.firstinspires.ftc.teamcode.utils.extensions.dpadDown
import org.firstinspires.ftc.teamcode.utils.extensions.dpadRight
import org.firstinspires.ftc.teamcode.utils.extensions.dpadUp
import org.firstinspires.ftc.teamcode.utils.extensions.leftBumper
import org.firstinspires.ftc.teamcode.utils.extensions.leftTrigger
import org.firstinspires.ftc.teamcode.utils.extensions.onFalse
import org.firstinspires.ftc.teamcode.utils.extensions.onTrue
import org.firstinspires.ftc.teamcode.utils.extensions.rightBumper
import org.firstinspires.ftc.teamcode.utils.extensions.rightTrigger
import org.firstinspires.ftc.teamcode.utils.extensions.x

class Robot(
    private val alliance: Alliance,
    private val hardwareMap: HardwareMap,
    private val controller: GamepadEx,
    val telemetry: Telemetry
) : TecDroidRobot(telemetry, hardwareMap) {

    /* Subsystems */
    lateinit var chassis: TankDrive
    lateinit var pedroDrive: PedroDrive
    lateinit var superstructure: Superstructure

    init {
        subsystemInitialization()
    }

    override fun subsystemInitialization() {
        superstructure = Superstructure(hardwareMap, telemetry)
    }

    override fun initLoop() {}

    override fun initTeleOp() {
        // --- Chasis ---
        chassis = TankDrive(hardwareMap, controller)
        chassis.defaultCommand = chassis.driveCMD()

        // --- Intake (totalmente independiente) ---
        controller.leftTrigger()
            .onTrue(superstructure.turnOnIntakeCMD())
            .onFalse(superstructure.turnOffIntakeCMD())

        // --- Outtake / Reversa independiente ---
        controller.leftBumper()
            .onTrue(superstructure.turnOuttakeCMD())
            .onFalse(superstructure.turnOffIntakeCMD())

        // --- Shooter / Disparo (totalmente independiente) ---
        controller.rightTrigger()
            .onTrue(superstructure.shootSequenceCMD())
            .onFalse(superstructure.stopCMD())

        // --- Shooter en reversa ---
        controller.rightBumper()
            .onTrue(superstructure.reverseShooterCMD())
            .onFalse(superstructure.stopCMD())

        // --- Brazo y posiciones cero ---
        controller.x()
            .onTrue(superstructure.toggleArmCMD())

        controller.b()
            .onTrue(
                SequentialCommandGroup(
                    superstructure.setHoodZeroCMD(),
                    superstructure.setArmClosedCMD()
                )
            )

        // --- Hood ---
        controller.dpadUp()
            .onTrue(superstructure.adjustHoodCMD(ShootingStates.CLOSE))

        controller.dpadRight()
            .onTrue(superstructure.adjustHoodCMD(ShootingStates.MID))

        controller.dpadDown()
            .onTrue(superstructure.adjustHoodCMD(ShootingStates.LONG))
    }

    override fun initAuto(startingPose: Pose) {
        pedroDrive = PedroDrive(hardwareMap)
        pedroDrive.setPose(startingPose)
    }

    override fun onEnd() {
        if (::pedroDrive.isInitialized) PoseTracker.lastPose = pedroDrive.pose()
    }

    override fun printTelemetry() {
        telemetry.addData("leftY", controller.leftY * TankDriveConstants.Control.FORWARD_MULTIPLIER)
        telemetry.addData("rightX", controller.rightX * TankDriveConstants.Control.TURN_MULTIPLIER)
        telemetry.addData("servoAngle", superstructure.hood.currentHoodAngle())
        telemetry.addData("armTargetAngle", superstructure.arm.currentArmAngle())
        telemetry.addData("switch", superstructure.currentSwitch())
        telemetry.addData("RPM", superstructure.shooterRPM())

        if (::pedroDrive.isInitialized) {
            val pose = pedroDrive.pose()
            pTelemetry.addData("x", pose.x())
            pTelemetry.addData("y", pose.y())
            pTelemetry.addData("heading", Math.toDegrees(pose.heading()))
        }
    }

    override fun followPathCMD(path: Path, holdEnd: Boolean, maxPower: Double): Command =
        pedroDrive.followPathCMD(path, holdEnd, maxPower)
}
