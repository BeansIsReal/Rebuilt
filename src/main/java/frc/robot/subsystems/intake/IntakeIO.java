package frc.robot.subsystems.intake;

import frc.lib.subsystem.BaseIO;
import frc.lib.subsystem.BaseInputClass;
import frc.lib.subsystem.IORefresher;
import org.littletonrobotics.junction.AutoLog;

public interface IntakeIO extends BaseIO<IntakeIO.IntakeIOInputs>, IORefresher {
    @AutoLog
    public static class IntakeIOInputs extends BaseInputClass {
        public double motorV = 0.0; // Motor velocity
        public double motorC = 0.0; // Motor Current (A)
        public double motorRps = 0.0; // Motor Speed (Rotations per Second)
    }


    void setIntakeSpeed(double rps);

}
