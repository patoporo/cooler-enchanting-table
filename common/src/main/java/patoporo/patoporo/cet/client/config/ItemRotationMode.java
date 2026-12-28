package patoporo.patoporo.cet.client.config;

import org.jetbrains.annotations.NotNull;
import patoporo.patoporo.cet.client.render.workers.util.PoseManipulator;
import patoporo.patoporo.cet.client.render.workers.util.RotationFunction;

public enum ItemRotationMode {
    SPIN(PoseManipulator::spin),
    FOLLOW_CAMERA(PoseManipulator::followCamera);

    private final RotationFunction function;

    ItemRotationMode(RotationFunction function){
        this.function = function;
    }

    public RotationFunction getFunction() {
        return function;
    }

    public static ItemRotationMode fromString(@NotNull String str){
        return switch (str.toLowerCase()){
            case "spin" -> SPIN;
            case "follow_camera" -> FOLLOW_CAMERA;
            default -> FOLLOW_CAMERA;
        };
    }
}
