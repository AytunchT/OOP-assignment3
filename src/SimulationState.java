import java.util.List;

public interface SimulationState {
    List<CarState> getCars();
    Bounds getBounds();
}
