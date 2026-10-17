class Solution {
    public String complexNumberMultiply(String num1, String num2) {
        String[] x = num1.split("\\+");
        String[] y = num2.split("\\+");

        int a = Integer.parseInt(x[0]);
        int b = Integer.parseInt(x[1].replace("i", ""));
        int c = Integer.parseInt(y[0]);
        int d = Integer.parseInt(y[1].replace("i", ""));

        int real = a * c - b * d;
        int imag = a * d + b * c;

        return real + "+" + imag + "i";
    }
}