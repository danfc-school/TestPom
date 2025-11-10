package org.example;

    import lombok.Getter;
    import lombok.Setter;
    import lombok.ToString;

    @Getter
    @Setter
    @ToString
    public class Calculator {
        //Data Members
        private double num1;
        private double num2;
        private char operator;
        private double result;

        //Constructor
        public Calculator (double num1, double num2, char operator) {
            this.num1 = num1;
            this.num2 = num2;
            this.operator = operator;
            this.result = result;
        }

        //Calc Result
        public double calcResult() {
            switch (operator) {
                case '+' :
                    return num1 + num2;
                case '-' :
                    return num1 - num2;
                case '*' :
                    return num1 * num2;
                case '/' :
                    return num2 != 0 ? num1 / num2 : Double.NaN;
                case '%' :
                    return num2 != 0 ? num1 % num2 :Double.NaN;
                default: return Double.NaN;
            }
        }
        //Setters Updated
        public void setNum1(double num1) {
            this.num1 = num1;
            this.result = calcResult ();
        }
        public void setNum2(double num2) {
            this.num2 = num2;
            this.result = calcResult();
        }
        public void setOperator(char operator) {
            this.operator = operator;
            this.result = calcResult();
        }
        //toString()
        @Override
        public String toString() {
            return num1 + " " + operator + " " + num2 + "=" + result;
        }

}
