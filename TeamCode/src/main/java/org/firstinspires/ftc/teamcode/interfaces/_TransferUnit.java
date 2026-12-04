package org.firstinspires.ftc.teamcode.interfaces;

import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;

public class _TransferUnit {
    protected DcMotor transferUnitMotor;

    public _TransferUnit(DcMotor transferUnitMotor) {
        this.transferUnitMotor = transferUnitMotor;
    }

    public boolean ready() {
        return transferUnitMotor.getPower() > 0.95;
    }

    public Command run = Command.build()
            .setStart(() -> {
                this.transferUnitMotor.setPower(1);
            })
            .setExecute(() -> {
            })
            .setDone(() -> {
                return true;
            })
            .setEnd(endCondition -> {

            });
    public Command stop = Command.build()
            .setStart(() -> {
                this.transferUnitMotor.setPower(0);
            })
            .setDone(() -> {
               return (transferUnitMotor.getPower() < 0.025);
            });

    public Command runFor(double ms) {
        return sequential(
                run,
                waitMs(ms),
                stop
        );
    }
}
