/*
 * Copyright 2026 FRCSoftware
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */

// [importFunctions]
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleSupplier;
import java.util.function.DoubleUnaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
// [/importFunctions]

boolean isTooClose(DistanceSensor sensor) {
    return sensor.getDistanceMeters() < 1.0;
}

void main() {
    // [fixedSensorCall]
    DistanceSensor closeSensor = new FixedDistanceSensor(0.5);
    System.out.println(isTooClose(closeSensor)); // true
    // [/fixedSensorCall]

    // [lambdaBasicCall]
    System.out.println(isTooClose(() -> 0.5)); // true
    // [/lambdaBasicCall]

    // [lambdaVariable]
    DistanceSensor sensor = () -> 0.5;
    System.out.println(sensor.getDistanceMeters()); // 0.5
    // [/lambdaVariable]

    // [lambdaParameter]
    DistanceLogger logger = distance -> System.out.println("Distance: " + distance + " m");
    logger.log(0.8); // Distance: 0.8 m
    // [/lambdaParameter]

    // [lambdaExplicitType]
    DistanceLogger explicitLogger =
            (double distance) -> System.out.println("Distance: " + distance + " m");
    explicitLogger.log(0.8); // Distance: 0.8 m
    // [/lambdaExplicitType]

    // [lambdaBlock]
    DistanceSensor rawSensor = new UltrasonicSensor();
    DistanceSensor clampedSensor = () -> {
        double reading = rawSensor.getDistanceMeters();
        if (reading < 0) {
            return 0.0;
        }
        return reading;
    };
    System.out.println(clampedSensor.getDistanceMeters()); // 1.5
    // [/lambdaBlock]

    // [deferredExecution]
    RobotTracker tracker = new RobotTracker(Point.ORIGIN);
    double xSnapshot = tracker.getPosition().getX();
    DoubleSupplier xSupplier = () -> tracker.getPosition().getX();

    tracker.move(new Point(3, 0));

    System.out.println(xSnapshot);               // 0.0
    System.out.println(xSupplier.getAsDouble()); // 3.0
    // [/deferredExecution]

    // [builtInInterfaces]
    DoubleSupplier distance = () -> 0.75;
    BooleanSupplier tooClose = () -> distance.getAsDouble() < 1.0;
    Runnable logWarning = () -> System.out.println("Too close!");
    DoubleConsumer logDistance = d -> System.out.println("Distance: " + d + " m");
    Consumer<String> logMessage = message -> System.out.println("Log: " + message);
    Supplier<Point> originSupplier = () -> Point.ORIGIN;

    if (tooClose.getAsBoolean()) {
        logWarning.run(); // Too close!
    }
    logDistance.accept(distance.getAsDouble()); // Distance: 0.75 m
    logMessage.accept("Distance is " + distance.getAsDouble()); // Log: Distance is 0.75
    System.out.println(originSupplier.get().getX()); // 0.0
    // [/builtInInterfaces]

    // [effectiveFinal]
    double threshold = 1.0;
    BooleanSupplier withinThreshold = () -> distance.getAsDouble() < threshold;
    System.out.println(withinThreshold.getAsBoolean()); // true
    // [/effectiveFinal]

    // [methodRefInstance]
    DistanceSensor ultrasonic = new UltrasonicSensor();
    DistanceSensor lambdaSensor = () -> ultrasonic.getDistanceMeters();
    DistanceSensor methodRefSensor = ultrasonic::getDistanceMeters;
    System.out.println(methodRefSensor.getDistanceMeters()); // 1.5
    // [/methodRefInstance]

    // [methodRefStatic]
    DoubleUnaryOperator absLambda = x -> Math.abs(x);
    DoubleUnaryOperator absRef = Math::abs;
    System.out.println(absRef.applyAsDouble(-0.7)); // 0.7
    // [/methodRefStatic]

    // [methodRefUnbound]
    Function<Point, Double> getXLambda = point -> point.getX();
    Function<Point, Double> getXRef = Point::getX;
    System.out.println(getXRef.apply(new Point(2, 5))); // 2.0
    // [/methodRefUnbound]

    // [methodRefList]
    List<String> subsystems = List.of("Drivetrain", "Intake", "Shooter");
    subsystems.forEach(System.out::println);
    // [/methodRefList]

    // [lambdaNotMethodRef]
    BooleanSupplier notTooClose = () -> !tooClose.getAsBoolean();
    System.out.println(notTooClose.getAsBoolean()); // false
    // [/lambdaNotMethodRef]
}
