
package org.firstinspires.ftc.teamcode.Opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

@TeleOp(name = "Servoupdowntest")

public class Servoupdowntest extends LinearOpMode {

    Servo turretupdownservo;



    @Override
    public void runOpMode() throws InterruptedException {
        turretupdownservo = hardwareMap.get(Servo.class, "turretupdown");
        boolean lastup = false;
        boolean lastdown = false;
        waitForStart();

        while (opModeIsActive()) {

            //Turret omhoog en omlaag door een servo: door lastup en up te gebruiken gaat deze telkens maar
            //1 stapje omhoog als je hem opnieuw indrukt ipv 10 keer een stapje omdat je niet meteen loslaat
            boolean turret_up = gamepad1.dpad_up;
            boolean turret_down = gamepad1.dpad_down;

            //Stapgrootte voor servo up/down
            double updown_step = 0.05;
            //startpositie turret: pas hem vooral aan want de turret bestond op moment van programmeren nog niet :)
            double turretupdownpos = 0.5;

            //&& betekent AND, ! is een NOT, dus if = true als turret_up = true AND lastup = false (zodat 1 keer indrukker 1 keer omhoog/laag betekent
            if (turret_up && !lastup) {
                turretupdownpos += updown_step;
            }

            if (turret_down && !lastdown) {
                turretupdownpos -= updown_step;
            }

            turretupdownpos = Math.max(0, Math.min(1, turretupdownpos));

            lastup = turret_up;
            lastdown = turret_down;

            turretupdownservo.setPosition(turretupdownpos);
        }
    }
}