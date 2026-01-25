package info.thelaboflieven;

public class HadamardGate {
    public Qubit apply(Qubit a) {
        return switch (a.state()) {
            case ONE -> new Qubit(Qubit.QubitState.HadamardNegative);
            case ZERO -> new Qubit(Qubit.QubitState.HadamardPositive);
            case HadamardNegative -> new Qubit(Qubit.QubitState.ONE);
            case HadamardPositive -> new Qubit(Qubit.QubitState.ZERO);
        };
    }
}
