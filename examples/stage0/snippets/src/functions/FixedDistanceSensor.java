/*
 * Copyright 2026 FRCSoftware
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */

// [fixedDistanceSensorClass]
class FixedDistanceSensor implements DistanceSensor {
  private final double distanceMeters;

  public FixedDistanceSensor(double distanceMeters) {
    this.distanceMeters = distanceMeters;
  }

  @Override
  public double getDistanceMeters() {
    return this.distanceMeters;
  }
}
// [/fixedDistanceSensorClass]
