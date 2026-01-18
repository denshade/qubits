public record Qubit(QubitState state) {


    public enum QubitState {
        Negative("|0>"), Positive("|1>"), HadamardNegative("|->"), HadamardPositive("|+>");
        private String stateCaption;

        QubitState(String caption) {
            this.stateCaption = caption;
        }

        public String toString() {
            return stateCaption;
        }

    }

}
