package org.firstinspires.ftc.teamcode.interfaces;

import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.Servo;

public class _Stopper {
    // Stopper as iin shooter stopper

    protected Servo stopperServo;

    protected double REST_POSITION = 0;
    protected double OPEN_POSITION = 90;

    public _Stopper(Servo stopperServo) {

        this.stopperServo = stopperServo;
        stopperServo.setPosition(REST_POSITION);
    }

    public void setPosition(double pos) {
        stopperServo.setPosition(pos);
    }
    public void setPositionDegrees(double deg) {
        stopperServo.setPosition(deg/180);
    }

    public double getCurrentPosition() {
        return stopperServo.getPosition();
    }

    public Command open = Command.build()
                .setStart(() -> {
                    setPositionDegrees(OPEN_POSITION);
                })
                .setDone(() -> {
                    return true;
                });
    public Command rest = Command.build()
            .setStart(() -> {
                setPositionDegrees(REST_POSITION);
            })
            .setDone(() -> {
                return true;
            });

    public Command openFor(double ms) {
        return sequential(
                open,
                waitMs(ms),
                rest
        );
    }
}
