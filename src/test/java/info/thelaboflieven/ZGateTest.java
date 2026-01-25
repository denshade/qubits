package info.thelaboflieven;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ZGateTest {

        private final ZGate gate = new ZGate();

        @Test
        void apply_zero_isUnchanged() {
            Qubit input = new Qubit(Qubit.QubitState.ZERO);

            Qubit result = gate.apply(input);

            assertEquals(Qubit.QubitState.ZERO, result.state());
        }

        @Test
        void apply_one_isUnchanged() {
            Qubit input = new Qubit(Qubit.QubitState.ONE);

            Qubit result = gate.apply(input);

            assertEquals(Qubit.QubitState.ONE, result.state());
        }

        @Test
        void apply_hadamardPositive_becomesHadamardNegative() {
            Qubit input = new Qubit(Qubit.QubitState.HadamardPositive);

            Qubit result = gate.apply(input);

            assertEquals(Qubit.QubitState.HadamardNegative, result.state());
        }

        @Test
        void apply_hadamardNegative_becomesHadamardPositive() {
            Qubit input = new Qubit(Qubit.QubitState.HadamardNegative);

            Qubit result = gate.apply(input);

            assertEquals(Qubit.QubitState.HadamardPositive, result.state());
        }
    }
