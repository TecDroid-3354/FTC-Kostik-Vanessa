package org.firstinspires.ftc.teamcode.opmodes.autonomous

import com.pedropathing.api.Paths
import com.pedropathing.math.Pose
import com.pedropathing.paths.Path
import org.firstinspires.ftc.teamcode.constants.FieldConstants
import org.firstinspires.ftc.teamcode.utils.Alliance
import kotlin.math.PI
import kotlin.math.atan2

class AutonomousPaths(alliance: Alliance) {

    class Segment(val heading: Double, val path: Path)

    private val mirrored = alliance == Alliance.BLUE

    private val startPoint = point(56.0, 8.0)
    private val point1 = point(56.0, 36.0)
    private val point2 = point(29.5321, 36.6553)
    private val point3 = point(30.385, 93.8024)
    private val point4 = point(6.8668, 107.5691)

    val segments: List<Segment> = listOf(
        line(startPoint, point1, reversed = false),
        line(point1, point2, reversed = true),
        line(point2, point3, reversed = true),
        line(point3, point4, reversed = true)
    )

    val start: Pose = Pose(startPoint.x(), startPoint.y(), segments.first().heading)

    private fun point(x: Double, y: Double) =
        Pose(if (mirrored) FieldConstants.FIELD_WIDTH.inches - x else x, y)

    private fun line(from: Pose, to: Pose, reversed: Boolean): Segment {
        val travel = atan2(to.y() - from.y(), to.x() - from.x())
        val path = Paths.line(from, to)
        return if (reversed) Segment(travel + PI, path.reverseTangent()) else Segment(travel, path.tangent())
    }
}
