package frc.robot.subsystems.intake;

import frc.lib.subsystem.SpikeSystem;

public class Intake extends SpikeSystem<IntakeIO.IntakeIOInputs>{
    private static final int INTAKE_FORWARD_SPEED = 25;

    private boolean intakeOn = false;

    private IntakeIO intakeIO;

    public Intake() {
        super("Intake", new IntakeIOInputsAutoLogged());
    }
    @Override
    public void onPeriodic() {
        if (intakeOn == true) {
            this.intakeIO.setIntakeSpeed(INTAKE_FORWARD_SPEED);
        } else { // intakeOn == false
            this.intakeIO.setIntakeSpeed(0);
        }
    }
    @Override
    protected Runnable setupDataRefresher() {
        this.intakeIO = new IntakeIOTalonFX();
        return useAsyncDataRefresher(this.intakeIO);
    }
}
