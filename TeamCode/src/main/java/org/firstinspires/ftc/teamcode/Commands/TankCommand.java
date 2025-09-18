package org.firstinspires.ftc.teamcode.Commands;

import com.arcrobotics.ftclib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.TankSubsystem;

import java.util.function.BooleanSupplier;
import java.util.function.DoubleSupplier;

public class TankCommand extends CommandBase{
        private final TankSubsystem driveSubsystem;
        private final DoubleSupplier strafeInput, forwardInput, turnInput;
        private final BooleanSupplier fieldCentricMode;

        public TankCommand(TankSubsystem driveSubsystem, DoubleSupplier strafe, DoubleSupplier forward, DoubleSupplier turn,
                           BooleanSupplier fieldCentricMode) {
            this.driveSubsystem = driveSubsystem;
            this.strafeInput = strafe;
            this.forwardInput = forward;
            this.turnInput = turn;
            this.fieldCentricMode = fieldCentricMode;

            addRequirements(driveSubsystem);
        }

        @Override
        public void initialize() {
            if (fieldCentricMode.getAsBoolean()) {
                driveSubsystem.resetHeading();
            }
        }

        @Override
        public void execute() {
            double strafe = strafeInput.getAsDouble();
            double forward = forwardInput.getAsDouble();
            double turn = turnInput.getAsDouble();

            if (fieldCentricMode.getAsBoolean()) {
                driveSubsystem.fieldCentricDrive(strafe, forward, turn);
            } else {
                driveSubsystem.robotCentricDrive(forward, turn);
            }
        }

        @Override
        public void end(boolean interrupted) {
            driveSubsystem.stop();
        }

        @Override
        public boolean isFinished() {
            return false;
        }
}

