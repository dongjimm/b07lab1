import java.util.*;
import java.io.*;

public class Polynomial {
    double [] coefficients;
    int [] exponents;

    public Polynomial () {
        this.coefficients = new double [1];
        this.exponents = new int[1];
    }

    public Polynomial (double [] coefficients, int [] exponents) {
        this.coefficients = coefficients;
        this.exponents = exponents;
    }

    public Polynomial (File file) throws IOException {
        Scanner inFile = new Scanner (file);
        String line = inFile.nextLine();
        String [] exp = line.split("((?<=-)|(?=-)|(?=+)|(?<=+))");
        int sign = 1;
        int count = 0;
        for (int i = 0; i < exp.length; i++) {
            if (!exp[i].equals("-") && !exp[i].equals("+"))
                count++;
        }

        this.coefficients = new double [count];
        this.exponents = new int [count];

        int index = 0;
        count = 0; // now counts current index for arrays
        int temp = 0;

        while (count < this.coefficients.length) {
            if (exp[index].equals("-") || exp[index].equals("+")) {
                if (exp[index].equals("-"))
                    sign = -1;
                else
                    sign = 1;
                index++;
                temp = exp[index].indexOf("x");
                if (temp != -1) {
                    this.coefficients[count] = Double.parseDouble(exp[index].substring(0, temp)) * (-1) * sign;
                    this.exponents[count] = Integer.parseInt(exp[index].substring(temp+1));
                } else {
                    this.coefficients[count] = Double.parseDouble(exp[index]);
                    this.exponents[count] = 0;
                }
                count++;
                continue;
            } else {
                sign = 1;
                temp = exp[index].indexOf("x");
                if (temp != -1) {
                    this.coefficients[count] = Double.parseDouble(exp[index].substring(0, temp)) * (-1) * sign;
                    this.exponents[count] = Integer.parseInt(exp[index].substring(temp+1));
                } else {
                    this.coefficients[count] = Double.parseDouble(exp[index]);
                    this.exponents[count] = 0;
                }
                count++;
                continue;
            }
        }
        inFile.close();

    }

    public Polynomial add (Polynomial p) {
        int degree = 0;
        for (int i = 0; i < p.exponents.length; i++){
            if (degree < p.exponents[i])
                degree = p.exponents[i];
        }

        for (int i = 0; i < this.exponents.length; i++){
            if (degree < this.exponents[i])
                degree = this.exponents[i];
        }
        double [] tempC = new double[degree];
        boolean [] tempE = new boolean[degree];

        int len;
        if (this.coefficients.length > p.coefficients.length)
            len = this.coefficients.length;
        else
            len = p.coefficients.length;

        for (int i = 0; i < len; i++) {
            if (i < p.coefficients.length) {
                tempC[i] += p.coefficients[i];
                tempE[p.exponents[i]] = true;
            }
            if (i < this.coefficients.length) {
                tempC[i] += this.coefficients[i];
                tempE[this.exponents[i]] = true;
            }
        }
        int non_zero = 0;

        for (int i = 0; i < degree; i++) {
            if (tempC[i] != 0)
                non_zero++;
        }

        int idx = 0;
        double resC [] = new double [non_zero];
        int resE [] = new int [non_zero];
        for (int i = 0; i < degree; i++){
            if (tempE[i] == true){
                resC[idx] = tempC[i];
                resE[idx] = i;
                idx++;
            }
        }
        Polynomial res = new Polynomial(resC, resE);
        return res;
    }

    public double evaluate (double x) {
        double res = 0;
        double temp = 1;
        for (int i = 0; i < coefficients.length; i++){
            if (exponents[i] == 0){
                res += coefficients[i];
            } else {
                temp = 1;
                for (int j = 0; j < exponents[i]; j++) {
                    temp *= x;
                }
                res += temp * coefficients[i];
            }
        }
        return res;
    }

    public boolean hasRoot (double x){
        double res = 0;
        double temp = 1;
        for (int i = 0; i < coefficients.length; i++){
            if (exponents[i] == 0){
                res += coefficients[i];
            } else {
                temp = 1;
                for (int j = 0; j < exponents[i]; j++) {
                    temp *= x;
                }
                res += temp * coefficients[i];
            }
        }
        return res == 0;
    }

    public Polynomial multiply (Polynomial p) {
        Polynomial res = new Polynomial();
        Polynomial temp;
        double [] tempC = new double [p.coefficients.length];
        int [] tempE = new int [p.exponents.length];
        for (int i = 0; i < coefficients.length; i++) {
            for (int j = 0; j < p.coefficients.length; j++) {
                tempC[j] = coefficients[i] * p.coefficients[j];
                tempE[j] = exponents[i] + p.exponents[j];
            }
            temp = new Polynomial(tempC, tempE);
            res = res.add(temp);
        }
        return res;
    }

    public void saveToFile (String fileName) throws IOException {
        FileWriter outFile = new FileWriter(fileName);
        String res = "";
        if(coefficients.length == 0){
            outFile.write("0");
            outFile.close();
            return;
        }
        if (coefficients[0] < 0) {
            res += '-';
        }
        res += coefficients[0] + "x" + exponents[0];

        for (int i = 1; i < coefficients.length; i++) {
            if (coefficients[i] < 0)
                res += '-';
            else
                res += '+';
            res += coefficients[i] + "x" + exponents[i];
        }
        outFile.write(res);
        outFile.close();
    }


}