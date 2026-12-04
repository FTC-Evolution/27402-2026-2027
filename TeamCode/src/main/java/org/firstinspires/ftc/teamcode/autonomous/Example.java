package org.firstinspires.ftc.teamcode.autonomous;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.interfaces.Shooter;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Disabled
@Autonomous(name = "ExampleAuto", group = "Autonomous")
public class Example extends org.firstinspires.ftc.teamcode.Autonomous {

    private final Pose start = poseFactory.of(56, 8, 90);

    // Autonomous routine

    // Autonomous cmds
    @Override
    public Pose Init() {
        return poseFactory.of(56,8,90);
    }
    @Override
    public void Start() {

    }

    @Override
    public Command Auto() {
        return                 sequential(
            waitMs(1000)
        );
    };

    // Paths
    // put paths here
}
