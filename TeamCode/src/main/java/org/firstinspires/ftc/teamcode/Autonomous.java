package org.firstinspires.ftc.teamcode;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.interfaces.Brain;
import org.firstinspires.ftc.teamcode.interfaces.Intake;
import org.firstinspires.ftc.teamcode.interfaces.Shooter;
import org.firstinspires.ftc.teamcode.pedro.Constants;

public class Autonomous extends LinearOpMode {
    protected Follower follower;
    protected final PoseFactory poseFactory = PoseFactory.degrees();

    protected Brain brain;
    protected Shooter shooter;
    protected Intake intake;

    @Override
    public void runOpMode() {
        initModules();

        Scheduler.reset();

        follower.setPose(Init());
        follower.update();

        waitForStart();
        Start();
        schedule(Auto());

        while (opModeIsActive()) {
            Scheduler.execute();
            follower.update();

            Execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }

        End();
    }

    public void initModules() {
        follower = Constants.create(hardwareMap);
        shooter = new Shooter(hardwareMap.get(DcMotorEx.class, "shooter"),hardwareMap.get(Servo.class,"stopper"));
        intake = new Intake(hardwareMap.get(DcMotor.class, "intake"),hardwareMap.get(DcMotor.class,"transferUnit"));
        brain = new Brain(hardwareMap.get(IMU.class, "imu"));
    }

    public Pose Init() {
        return poseFactory.of(0,0,0);
    }
    public void Start() {

    }

    public Command Auto() {
        return Command.build();
    }

    public void Execute() {

    }

    public void End() {

    }
}
