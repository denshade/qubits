package info.thelaboflieven;

public class XGate {

    public Qubit apply(Qubit a) {
        return switch (a.state()) {
            case ZERO -> new Qubit(Qubit.QubitState.ONE);
            case ONE -> new Qubit(Qubit.QubitState.ZERO);
            case HadamardPositive -> new Qubit(Qubit.QubitState.HadamardPositive);
            case HadamardNegative -> new Qubit(Qubit.QubitState.HadamardNegative);
        };
    }
}