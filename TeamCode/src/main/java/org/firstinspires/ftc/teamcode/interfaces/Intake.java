package org.firstinspires.ftc.teamcode.interfaces;

import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

public class Intake {
    protected DcMotor intakeMotor;
    public _TransferUnit transferUnit;
    //protected final Servo flowerKiller;
    // indubitable approved

    public Intake(DcMotor intakeMotor, DcMotor transferUnitMotor/*,Servo flowerKiller*/) {
        this.intakeMotor = intakeMotor;
        this.intakeMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        this.transferUnit = new _TransferUnit(transferUnitMotor);
        // this.flowerKiller = flowerKiller;
    }

    public boolean ready() {
        return intakeMotor.getPower() > 0.95 && transferUnit.ready();
    }

    public Command runWithTransfer = Command.build()
            .setStart(() -> {
                intakeMotor.setPower(1);
                sequential(transferUnit.run);
            })
            .setExecute(() -> {
                intakeMotor.setPower(1);
            })
            .setDone(() -> {
                return true;
            })
            .requiring(intakeMotor);
    public Command stopAll = Command.build()
            .setStart(() -> {
                intakeMotor.setPower(0);
                sequential(transferUnit.stop);
            })
            .setDone(() -> {
                return transferUnit.stop.done() && intakeMotor.getPower() < 0.025;
            });

    public Command outtake = Command.build()
            .setStart(() -> {
                intakeMotor.setPower(0.3);
                sequential(transferUnit.run);
                intakeMotor.setDirection(DcMotorSimple.Direction.FORWARD);
            })
            .setExecute(() -> {
                intakeMotor.setPower(0.3);
            })
            .setDone(() -> {
                return true;
            })
            .setEnd(endCondition -> {
                intakeMotor.setDirection(DcMotorSimple.Direction.REVERSE);
            })
            .requiring(intakeMotor);
    public Command runFor(double ms) {
        return sequential(
                runWithTransfer,
                waitMs(ms),
                stopAll
        );
    }

    public Command outtakeFor(double ms) {
        return sequential(
                outtake,
                waitMs(ms),
                stopAll
        );
    }
}