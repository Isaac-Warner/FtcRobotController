package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class VariablePractice extends OpMode {
    public void init() {
        int teamNumber = 668;
        double motorSpeed = 0.75;
        boolean clawClosed = true;
        String name = "Isaac";

        telemetry.addData("Team Number", teamNumber);
        telemetry.addData("motor speed", motorSpeed);
        telemetry.addData("claw closed", clawClosed);
        telemetry.addData("Name", name);
    }

    @Override
    public void loop() {
        /*
        1. change string variable name to team name

         */
    }
}
