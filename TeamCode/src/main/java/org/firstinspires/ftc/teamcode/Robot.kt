package org.firstinspires.ftc.teamcode

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.SequentialCommandGroup
import com.seattlesolvers.solverslib.gamepad.GamepadEx
import org.firstinspires.ftc.robotcore.external.Telemetry
import org.firstinspires.ftc.teamcode.subsystems.hood.Hood
import org.firstinspires.ftc.teamcode.subsystems.superstructure.Superstructure
import org.firstinspires.ftc.teamcode.subsystems.tankDrive.TankDrive
import org.firstinspires.ftc.teamcode.subsystems.tankDrive.TankDriveConstants
import org.firstinspires.ftc.teamcode.utils.Alliance
import org.firstinspires.ftc.teamcode.utils.TecDroidRobot
import org.firstinspires.ftc.teamcode.utils.extensions.a
import org.firstinspires.ftc.teamcode.utils.extensions.b
import org.firstinspires.ftc.teamcode.utils.extensions.dpadUp
import org.firstinspires.ftc.teamcode.utils.extensions.leftBumper
import org.firstinspires.ftc.teamcode.utils.extensions.leftTrigger
import org.firstinspires.ftc.teamcode.utils.extensions.onFalse
import org.firstinspires.ftc.teamcode.utils.extensions.onTrue
import org.firstinspires.ftc.teamcode.utils.extensions.rightBumper
import org.firstinspires.ftc.teamcode.utils.extensions.rightTrigger
import org.firstinspires.ftc.teamcode.utils.extensions.start
import org.firstinspires.ftc.teamcode.utils.extensions.whileTrue
import org.firstinspires.ftc.teamcode.utils.extensions.x

class Robot(
    private val alliance: Alliance,
    private val hardwareMap: HardwareMap,
    private val controller: GamepadEx,
    val telemetry: Telemetry):
    TecDroidRobot(telemetry, hardwareMap) {

    /* Declare your subsystems here */
    lateinit var chassis : TankDrive
    lateinit var superstructure: Superstructure
    lateinit var hood: Hood
    init {
        subsystemInitialization()
    }

    /* Initialize your subsystems here */
    override fun subsystemInitialization() {
        chassis = TankDrive(hardwareMap, controller)
        superstructure = Superstructure(hardwareMap, telemetry)
        hood = Hood(hardwareMap)
    }

    /* Initialize your teleop controller commands here */
    override fun initTeleOp() {
        chassis.defaultCommand = chassis.driveCMD()

        controller.leftTrigger()
            .onTrue(superstructure.turnOnIntakeCMD())
            .onFalse(superstructure.turnOffIntakeCMD())

        controller.rightTrigger()
            .onTrue(superstructure.shootSequenceCMD())
            .onFalse(superstructure.stopSequenceCMD())

        controller.leftBumper()
            .onTrue(superstructure.turnOuttakeCMD())
            .onFalse(superstructure.turnOffIntakeCMD())

        controller.rightBumper()
            .onTrue(superstructure.adjustHoodCMD(superstructure.shootingState))

        controller.b()
            .onTrue(SequentialCommandGroup(
                superstructure.setHoodZeroCMD(),
                superstructure.setArmZeroCMD()
            ))

        controller.x()
            .onTrue(superstructure.toggleArmCMD())

    }

    /* Initialize your auto commands here, set chassis alliance and starting pose */
    override fun initAuto() {}

    /* When the teleop ends, declare what to do */
    override fun onEnd() {}

    // Print telemetry using the pTelemetry object on RobotConstants.Telemetry. It will be printed on both Panels and Driver Hub.
    override fun printTelemetry() {
        telemetry.addData("leftY", controller.leftY * TankDriveConstants.Control.FORWARD_MULTIPLIER)
        telemetry.addData("rightX", controller.rightX * TankDriveConstants.Control.TURN_MULTIPLIER)
        telemetry.addData("servoAngle", hood.currentHoodAngle())
        telemetry.addData("switch", superstructure.currentSwitch())
        telemetry.addData("RPM",superstructure.shooterRPM())
    }
}