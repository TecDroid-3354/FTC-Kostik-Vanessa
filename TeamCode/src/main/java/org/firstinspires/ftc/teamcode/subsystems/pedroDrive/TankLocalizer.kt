package org.firstinspires.ftc.teamcode.subsystems.pedroDrive

import com.pedropathing.localization.Localizer
import com.pedropathing.localization.MotionState
import com.pedropathing.math.Pose
import com.pedropathing.math.Twist
import com.qualcomm.robotcore.hardware.DcMotorEx
import com.qualcomm.robotcore.hardware.HardwareMap
import com.qualcomm.robotcore.hardware.IMU
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit
import kotlin.math.cos
import kotlin.math.sin

class TankLocalizer(
    hardwareMap: HardwareMap,
    private val leftMotor: DcMotorEx,
    private val rightMotor: DcMotorEx
) : Localizer {

    private val imu: IMU = hardwareMap.get(IMU::class.java, PedroDriveConstants.Identification.IMU_ID)
    private val inchesPerTick = PedroDriveConstants.PhysicalCharacteristics.INCHES_PER_TICK
    private var x = 0.0
    private var y = 0.0
    private var heading = 0.0
    private var lastRawHeading = 0.0
    private var lastLeft = 0
    private var lastRight = 0
    private var motionState = MotionState.zero()

    init {
        require(inchesPerTick > 0.0) { "Set TankDriveConstants.PhysicalCharacteristics.WHEEL_RADIUS to the real wheel radius" }
        imu.initialize(IMU.Parameters(PedroDriveConstants.Configuration.HUB_ORIENTATION))
        imu.resetYaw()
        reset()
    }

    override fun setPose(pose: Pose) {
        x = pose.x()
        y = pose.y()
        heading = pose.heading()
        lastRawHeading = rawHeading()
        lastLeft = leftMotor.currentPosition
        lastRight = rightMotor.currentPosition
        motionState = MotionState.ofTwist(pose, Twist.zero())
    }

    override fun update() {
        val left = leftMotor.currentPosition
        val right = rightMotor.currentPosition
        val distance = ((left - lastLeft) + (right - lastRight)) / 2.0 * inchesPerTick
        lastLeft = left
        lastRight = right

        val raw = rawHeading()
        val newHeading = heading + AngleUnit.normalizeRadians(raw - lastRawHeading)
        lastRawHeading = raw
        val midHeading = (heading + newHeading) / 2.0
        x += distance * cos(midHeading)
        y += distance * sin(midHeading)
        heading = newHeading

        val forwardVelocity = (leftMotor.velocity + rightMotor.velocity) / 2.0 * inchesPerTick
        val angularVelocity = imu.getRobotAngularVelocity(AngleUnit.RADIANS).zRotationRate.toDouble()
        motionState = MotionState.ofTwist(Pose(x, y, heading), Twist(forwardVelocity, 0.0, angularVelocity))
    }

    override fun state(): MotionState = motionState

    override fun reset() = setPose(Pose.zero())

    private fun rawHeading() = imu.robotYawPitchRollAngles.getYaw(AngleUnit.RADIANS)
}
