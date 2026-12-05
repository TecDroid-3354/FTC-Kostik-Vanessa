package org.firstinspires.ftc.teamcode.subsystems.pedroDrive

import com.pedropathing.algorithm.Foresight
import com.pedropathing.algorithm.ForesightConfig
import com.pedropathing.controllers.Controller
import com.pedropathing.follower.Follower
import com.pedropathing.math.Matrix
import com.pedropathing.math.Pose
import com.pedropathing.math.Vector2D
import com.pedropathing.paths.Path
import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.SubsystemBase
import com.seattlesolvers.solverslib.pedroCommand.FollowPathCommand
import org.firstinspires.ftc.teamcode.subsystems.pedroDrive.PedroDriveConstants.Tunables

class PedroDrive(hardwareMap: HardwareMap) : SubsystemBase() {

    private val drivetrain = TankDrivetrain(hardwareMap)
    private val localizer = TankLocalizer(hardwareMap, drivetrain.leftMotor, drivetrain.rightMotor)

    val follower = Follower(localizer, drivetrain, Foresight(ForesightConfig { config ->
        config.headingFeedback.set(Controller.pid(Tunables.headingP, 0.0, Tunables.headingD))
        config.forwardTranslational.set(Controller.pid(Tunables.translationalP, 0.0, 0.0))
        config.strafeTranslational.set(Controller.pid(0.0, 0.0, 0.0))
        config.brake.set(Controller.proportionalFeedforward(1.0 / Tunables.maxForwardVelocity))
        config.coast.set(Controller.proportionalFeedforward(1.0 / Tunables.maxForwardVelocity))
        config.linearBrakeCoefficients.set(Matrix.diag(Tunables.linearBrake, Tunables.linearBrake))
        config.quadraticBrakeCoefficients.set(Matrix.diag(Tunables.quadraticBrake, Tunables.quadraticBrake))
        config.headingBrakeCoefficients.set(Vector2D.cartesian(Tunables.headingLinearBrake, Tunables.headingQuadraticBrake))
        config.maxAchievableForwardVelocity.set(Tunables.maxForwardVelocity)
        config.maxAchievableStrafeVelocity.set(Tunables.maxStrafeVelocity)
        config.naturalForwardDeceleration.set(Tunables.forwardDeceleration)
        config.naturalStrafeDeceleration.set(Tunables.strafeDeceleration)
    })).also { it.holdEnd.set(false) }

    override fun periodic() {
        follower.update()
    }

    fun setPose(pose: Pose) = follower.setPose(pose)

    fun pose(): Pose = follower.pose()

    fun followPathCMD(path: Path, holdEnd: Boolean = false, maxPower: Double = 1.0): Command =
        FollowPathCommand(follower, path, holdEnd, maxPower).also { it.addRequirements(this) }
}
