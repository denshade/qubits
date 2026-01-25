package info.thelaboflieven;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IdentityGateTest {
    private final IdentityGate gate = new IdentityGate();


    @Test
    void apply_returnsSameInstance() {
        Qubit input = new Qubit(Qubit.QubitState.ZERO);


        Qubit result = gate.apply(input);


        assertSame(input, result, "Identity gate should return the same Qubit instance");
    }


    @Test
    void apply_preservesZeroState() {
        Qubit input = new Qubit(Qubit.QubitState.ZERO);


        Qubit result = gate.apply(input);


        assertEquals(Qubit.QubitState.ZERO, result.state());
    }


    @Test
    void apply_preservesOneState() {
        Qubit input = new Qubit(Qubit.QubitState.ONE);


        Qubit result = gate.apply(input);


        assertEquals(Qubit.QubitState.ONE, result.state());
    }


    @Test
    void apply_preservesHadamardPositiveState() {
        Qubit input = new Qubit(Qubit.QubitState.HadamardPositive);


        Qubit result = gate.apply(input);


        assertEquals(Qubit.QubitState.HadamardPositive, result.state());
    }


    @Test
    void apply_preservesHadamardNegativeState() {
        Qubit input = new Qubit(Qubit.QubitState.HadamardNegative);


        Qubit result = gate.apply(input);


        assertEquals(Qubit.QubitState.HadamardNegative, result.state());
    }

}