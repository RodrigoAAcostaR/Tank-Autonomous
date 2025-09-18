package org.firstinspires.ftc.teamcode.TeleOp;

import com.acmerobotics.roadrunner.Pose2d;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.Commands.TankCommand;
import org.firstinspires.ftc.teamcode.TankDrive;
import org.firstinspires.ftc.teamcode.subsystems.TankSubsystem;

public class TeleOpFieldCentric extends CommandOpMode {

    private GamepadEx driverGamepad;
    private TankSubsystem driveSubsystem;
    private TankCommand driveCommand;

    private TankDrive drive;

    private boolean isFieldCentric = true;

    @Override
    public void initialize() {
        driverGamepad = new GamepadEx(gamepad1);
        drive = new TankDrive(hardwareMap, new Pose2d(0,0,0));
        driveSubsystem = new TankSubsystem(drive);

        driveCommand = new TankCommand(
                driveSubsystem,
                () -> 0.0,
                () -> -driverGamepad.getLeftY(),
                () -> driverGamepad.getRightX(),
                () -> isFieldCentric
        );

        schedule(driveCommand);

        driverGamepad.getGamepadButton(GamepadKeys.Button.B).whenPressed(() -> {
            isFieldCentric = !isFieldCentric;

            if (isFieldCentric) {
                driveSubsystem.resetHeading();
            }
        });
    }

    @Override
    public void run() {
        super.run();
        telemetry.addData("Current Mode", isFieldCentric ? "Field Centric" : "Robot Centric");
        telemetry.addData("Current Heading", Math.toDegrees(driveSubsystem.getHeading()));
        telemetry.update();
    }
}
