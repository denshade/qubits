package info.thelaboflieven;

public class ZGate {

    public Qubit apply(Qubit a) {
        return switch (a.state()) {
            case ZERO -> new Qubit(Qubit.QubitState.ZERO);
            case ONE -> new Qubit(Qubit.QubitState.ONE);
            case HadamardPositive -> new Qubit(Qubit.QubitState.HadamardNegative);
            case HadamardNegative -> new Qubit(Qubit.QubitState.HadamardPositive);
        };
    }
}