package club.bitflip.utils

import com.qualcomm.robotcore.hardware.Gamepad
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit

fun Boolean.toDouble(): Double {
    return if (this) 1.0 else 0.0
}

fun Gamepad.dpadToAxes(): Pair<Double, Double> {
    val x = (this.dpadRightWasPressed().toDouble()) - (this.dpadLeftWasPressed().toDouble())
    val y = (this.dpadUpWasPressed().toDouble()) - (this.dpadDownWasPressed().toDouble())

    return Pair(x, y)
}

/**
 * @author WPIlib i think (copied from solverslib)
 */
fun normalizeAngle(angle: Double, zeroToMax: Boolean, angleUnit: AngleUnit): Double {
    val max: Double = returnMaxForAngleUnit(angleUnit)
    val angle2 = angle % max
    if (zeroToMax && angle2 < 0) {
        return angle2 + max
    } else if (!zeroToMax) {
        if (angle2 > max / 2) {
            return angle2 - max
        } else if (angle2 < -max / 2) {
            return angle2 + max
        }
    }

    return angle2
}

fun normalizeRadians(angle: Double, zeroToFull: Boolean): Double {
    return normalizeAngle(angle, zeroToFull, AngleUnit.RADIANS)
}

fun normalizeDegrees(angle: Double, zeroToFull: Boolean): Double {
    return normalizeAngle(angle, zeroToFull, AngleUnit.DEGREES)
}

fun returnMaxForAngleUnit(angleUnit: AngleUnit): Double {
    return if (angleUnit == AngleUnit.RADIANS) {
        Math.PI * 2
    } else {
        360.0
    }
}