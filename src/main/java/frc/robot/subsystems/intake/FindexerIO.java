package frc.robot.subsystems.intake;

import frc.lib.subsystem.BaseIO;
import frc.lib.subsystem.BaseInputClass;
import frc.lib.subsystem.IORefresher;
import org.littletonrobotics.junction.AutoLog;

public interface Index extends BaseIO<FindexerIO.FindexerIOInputs>, IORefresher {
    @AutoLog
    public static class FindexerIOInputs extends BaseInputClass {
        public double motorRps = 0.0; // Motor rotations per second
    }

    void setSpeed(double rps);
}

