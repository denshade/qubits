package info.thelaboflieven;

public record Qubit(QubitState state) {


    public enum QubitState {
        ZERO("|0>"), ONE("|1>"), HadamardNegative("|->"), HadamardPositive("|+>");
        private String stateCaption;

        QubitState(String caption) {
            this.stateCaption = caption;
        }

        public String toString() {
            return stateCaption;
        }
    }

}
