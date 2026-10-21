package club.bitflip.utils.hardware

import club.bitflip.utils.OpModeManager
import com.qualcomm.robotcore.hardware.PwmControl
import com.qualcomm.robotcore.hardware.ServoImplEx
import kotlin.math.abs

/**
 * @param servoName the configured name of the servo on the RobotController
 * @param cacheTolerance the range in which a new position won't be sent
 */
class ServoEx(
    servoName: String,
    var cacheTolerance: Double = 0.004
) {
    private val servo: ServoImplEx =
        OpModeManager.hardwareMap.get(ServoImplEx::class.java, servoName).apply {
            pwmRange = PwmControl.PwmRange(500.0, 2500.0)
        }

    private var lastSetPosition = -1.0

    /**
     * @param position the position to set the servo to
     *
     *
     * Returns -1.0 if the position hasn't been set yet on this servo.
     */
    var position: Double
        get() = lastSetPosition
        set(position) {
            if (abs(position - lastSetPosition) > cacheTolerance) {
                servo.position = position
                lastSetPosition = position
            }
        }

    fun scaleRange(min: Double, max: Double) = servo.scaleRange(min, max)
}