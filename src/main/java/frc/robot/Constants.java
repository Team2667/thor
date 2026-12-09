package frc.robot;

import edu.wpi.first.apriltag.AprilTagFieldLayout;
import edu.wpi.first.apriltag.AprilTagFields;
import edu.wpi.first.math.geometry.Rotation3d;
import edu.wpi.first.math.geometry.Transform3d;

public class Constants {
    public class Vision {
        private static final double distanceToFrontX = -0.08;
        private static final double distanceFromLeftY = 0.0;
        private static final double distanceFromFloorZ = 0.57;
        public static final String cameraName = "PC_Camera";
        public static final AprilTagFieldLayout tagLayout =
                AprilTagFieldLayout.loadField(AprilTagFields.kDefaultField);
        public static final Transform3d robotToCam = new Transform3d(distanceToFrontX, distanceFromLeftY, distanceFromFloorZ, new Rotation3d(0,0,0));
        public static final boolean useVision = true;
    }
}
