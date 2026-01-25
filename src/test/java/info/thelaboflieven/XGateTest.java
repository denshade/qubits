package info.thelaboflieven;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class XGateTest {
    private final XGate gate = new XGate();


    @Test
    void apply_zero_becomesOne() {
        Qubit input = new Qubit(Qubit.QubitState.ZERO);


        Qubit result = gate.apply(input);


        assertEquals(Qubit.QubitState.ONE, result.state());
    }


    @Test
    void apply_one_becomesZero() {
        Qubit input = new Qubit(Qubit.QubitState.ONE);


        Qubit result = gate.apply(input);


        assertEquals(Qubit.QubitState.ZERO, result.state());
    }


    @Test
    void apply_hadamardPositive_isUnchanged() {
        Qubit input = new Qubit(Qubit.QubitState.HadamardPositive);


        Qubit result = gate.apply(input);


        assertEquals(Qubit.QubitState.HadamardPositive, result.state());
    }


    @Test
    void apply_hadamardNegative_isUnchanged() {
        Qubit input = new Qubit(Qubit.QubitState.HadamardNegative);


        Qubit result = gate.apply(input);


        assertEquals(Qubit.QubitState.HadamardNegative, result.state());
    }

}