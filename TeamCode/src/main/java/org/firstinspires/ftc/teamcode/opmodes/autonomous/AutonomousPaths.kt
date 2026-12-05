package org.firstinspires.ftc.teamcode.opmodes.autonomous

import com.pedropathing.api.Paths
import com.pedropathing.math.Pose
import com.pedropathing.paths.Path
import org.firstinspires.ftc.teamcode.constants.FieldConstants
import org.firstinspires.ftc.teamcode.utils.Alliance
import kotlin.math.atan2

class AutonomousPaths(alliance: Alliance) {

    private val rotated = alliance == Alliance.BLUE

    private val startPoint = point(56.0, 8.0)
    private val parkPoint = point(16.0, 108.0)

    private val controlPoints = listOf(
        startPoint,
        point(56.0, 30.0),
        point(20.0, 40.0),
        point(24.0, 108.0),
        parkPoint
    )

    val toPark: Path = Paths.curve(*controlPoints.toTypedArray()).tangent()

    val start: Pose = Pose(
        startPoint.x(),
        startPoint.y(),
        atan2(controlPoints[1].y() - startPoint.y(), controlPoints[1].x() - startPoint.x())
    )

    private fun point(x: Double, y: Double) =
        if (rotated) Pose(FieldConstants.FIELD_WIDTH.inches - x, FieldConstants.FIELD_LENGTH.inches - y)
        else Pose(x, y)
}
