package org.firstinspires.ftc.teamcode.garnet.autos;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.garnet.hardware.OutTake;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "first auto", group = "autos")
public class autoFirst extends LinearOpMode {
    private OutTake outTake;
    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(34.5, 8.0, 90);
    private final Pose shootPosition = poseFactory.of(58.8, 8.0, 90);

    public Command autoRoutine() {
        return sequential(
                follow(follower, shootPosition())

        );
        outTake.shoot();
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        outTake = new OutTake(hardwareMap);
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }
            telemetry.update();
        }
    }
    public Path shootPosition() {return Paths.line(start, shootPosition).linear(start, shootPosition);}
}
