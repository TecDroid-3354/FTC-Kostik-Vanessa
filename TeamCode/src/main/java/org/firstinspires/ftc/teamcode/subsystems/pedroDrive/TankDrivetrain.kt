package org.firstinspires.ftc.teamcode.subsystems.pedroDrive

import com.pedropathing.drivetrain.DrivePowers
import com.pedropathing.drivetrain.Drivetrain
import com.qualcomm.robotcore.hardware.DcMotor
import com.qualcomm.robotcore.hardware.DcMotorEx
import com.qualcomm.robotcore.hardware.DcMotorSimple
import com.qualcomm.robotcore.hardware.HardwareMap
import org.firstinspires.ftc.teamcode.subsystems.tankDrive.TankDriveConstants
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.sin

class TankDrivetrain(hardwareMap: HardwareMap) : Drivetrain {

    val leftMotor: DcMotorEx = hardwareMap.get(DcMotorEx::class.java, TankDriveConstants.Identification.LEFT_MOTOR_ID)
    val rightMotor: DcMotorEx = hardwareMap.get(DcMotorEx::class.java, TankDriveConstants.Identification.RIGHT_MOTOR_ID)
    private val motors = listOf(leftMotor, rightMotor)
    private var drivePowers = DrivePowers.zero()

    init {
        leftMotor.direction = direction(TankDriveConstants.Tunables.leftMotorInverted)
        rightMotor.direction = direction(TankDriveConstants.Tunables.rightMotorInverted)
        motors.forEach { it.mode = DcMotor.RunMode.RUN_WITHOUT_ENCODER }
        setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE)
    }

    private fun direction(inverted: Boolean) =
        if (inverted) DcMotorSimple.Direction.REVERSE else DcMotorSimple.Direction.FORWARD

    private fun wheelPowers(powers: DrivePowers) =
        doubleArrayOf(powers.forward() - powers.turn(), powers.forward() + powers.turn())

    override fun drive(powers: DrivePowers, manual: Boolean) {
        drivePowers = powers
        val wheels = wheelPowers(powers)
        val scale = max(1.0, wheels.maxOf { abs(it) })
        motors.forEachIndexed { i, motor -> motor.power = wheels[i] / scale }
    }

    override fun maxScaling(current: DrivePowers, delta: DrivePowers): Double {
        val a = wheelPowers(current)
        val b = wheelPowers(delta)
        var lambda = 1.0
        for (i in a.indices) {
            if (abs(b[i]) < 1e-9) continue
            val t1 = (1.0 - a[i]) / b[i]
            val t2 = (-1.0 - a[i]) / b[i]
            if (t1 >= 0.0 && t1 < lambda) lambda = t1
            if (t2 >= 0.0 && t2 < lambda) lambda = t2
        }
        return lambda.coerceIn(0.0, 1.0)
    }

    override fun stop() = stop(true)

    override fun stop(brake: Boolean) {
        setZeroPowerBehavior(if (brake) DcMotor.ZeroPowerBehavior.BRAKE else DcMotor.ZeroPowerBehavior.FLOAT)
        motors.forEach { it.power = 0.0 }
    }

    override fun debug(): MutableMap<String, Any> = mutableMapOf(
        "forward" to drivePowers.forward(),
        "turn" to drivePowers.turn(),
        "leftPower" to leftMotor.power,
        "rightPower" to rightMotor.power
    )

    override fun interpolateVelocity(xRadius: Double, yRadius: Double, theta: Double): Double =
        1.0 / (abs(cos(theta)) / xRadius + abs(sin(theta)) / yRadius)

    private fun setZeroPowerBehavior(behavior: DcMotor.ZeroPowerBehavior) {
        motors.forEach { it.zeroPowerBehavior = behavior }
    }
}
