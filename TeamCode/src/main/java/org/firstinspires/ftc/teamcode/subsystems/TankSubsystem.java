package org.firstinspires.ftc.teamcode.subsystems;


import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.PoseVelocity2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;


import org.firstinspires.ftc.teamcode.Localizer;
import org.firstinspires.ftc.teamcode.TankDrive;

public class TankSubsystem extends SubsystemBase {

    private final TankDrive drive;
    private boolean isinverted = false;

    public boolean selfTurn = false;

    private boolean vel = true;

    public TankSubsystem(TankDrive drive) {
        this.drive = drive;
    }

    public void setPIDFCoefficients(DcMotorEx.RunMode mode, PIDFCoefficients coefficients) {
        drive.setPIDFCoefficients(mode, coefficients);
    }

    public void setSelfTurnTrue() {
        this.selfTurn = true;
    }

    public void setSelfTurnFalse() {
        this.selfTurn = false;
    }

    public void toggleInverted() {
        this.isinverted = !isinverted;
    }

    public void setPoseEstimate(Pose2d pose) {
        drive.localizer.setPose(pose);
    }

    public TankDrive getDrive() {
        return drive;
    }

    public void bajarVel() {
        this.vel = !vel;
    }

    public void update() {
        drive.localizer.getPose();
    }

   /* public void drive(double leftY, double rightX) {
        Pose2d poseEstimate = getPoseEstimate();

        drive.setDrivePowers(
                new PoseVelocity2d(new Vector2d(
                        leftY
                        rightX
                    )
                )
        );

    }*/

    public void resetHeading() {
        setPoseEstimate(new Pose2d(0, 0, 0));
    }

    public double getHeading() {
        return getPoseEstimate().heading.toDouble();
    }


    public void fieldCentricDrive(double strafe, double forward, double turn) {
        Pose2d poseEstimate = getPoseEstimate();
        double heading = poseEstimate.heading.toDouble();

        // Rotar las entradas del joystick al marco de referencia del campo
        double rotatedForward = forward * Math.cos(-heading) - strafe * Math.sin(-heading);
        double rotatedStrafe = forward * Math.sin(-heading) + strafe * Math.cos(-heading);

        // Se crea un objeto Vector2d para la velocidad lineal y un double para el giro
        drive.setDrivePowers(new PoseVelocity2d(
                new Vector2d(rotatedForward, 0), // El vector de velocidad lineal (y=0 para tank drive)
                turn // El giro
        ));
    }

    public void robotCentricDrive(double forward, double turn) {
        // Las entradas del joystick se aplican directamente al Vector2d
        drive.setDrivePowers(new PoseVelocity2d(
                new Vector2d(forward, 0), // El vector de velocidad lineal
                turn // El giro
        ));
    }


    public void setCheesyishDrive(Gamepad joystick) {
        drive.setCheesyishDrive(-joystick.left_stick_y, -joystick.right_stick_x, false);//joystick.getRawButton(10));
    }


    public void setDrivePower(PoseVelocity2d drivePower) {
        drive.setDrivePowers(drivePower);
    }

    public Pose2d getPoseEstimate() {
        return drive.localizer.getPose();
    }

    public void stop() {
        drive.setDrivePowers(new PoseVelocity2d(new Vector2d(0, 0), 0));
    }

    @Override
    public void periodic() {
        drive.updatePoseEstimate(); // Actualiza la pose de RoadRunner en cada ciclo
    }

}
