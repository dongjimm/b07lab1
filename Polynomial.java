public class Polynomial {
    double [] coefficients;

    public Polynomial () {
        this.coefficients = new double [1];
    }

    public Polynomial (double [] coefficients) {
        this.coefficients = coefficients;
    }

    public Polynomial add (Polynomial p) {
        int len;
        double [] res;
        double [] temp;

        if (p.coefficients.length > this.coefficients.length) {
            len = this.coefficients.length;
            res = p.coefficients;
            temp = this.coefficients;
        }
        else {
            len = p.coefficients.length;
            res = this.coefficients;
            temp = p.coefficients;
        }

        for (int i = 0; i < len; i++){
            res[i] += temp[i];
        }

        Polynomial rp = new Polynomial(res);
        return rp;
    }

    public double evaluate (double x) {
        double res = 0;
        double temp;
        for (int i = 0; i < this.coefficients.length; i++) {
            if (i == 0)
                temp = 1;
            else
                temp = x;
            for (int j = 1; j < i; j++) {
                temp *= x;
            }
            res += this.coefficients[i] * temp;
        }
        return res;
    }

    public boolean hasRoot (double x){
        double res = 0;
        double temp;
        for (int i = 0; i < this.coefficients.length; i++) {
            if (i == 0)
                temp = 1;
            else
                temp = x;
            for (int j = 1; j < i; j++) {
                temp *= x;
            }
            res += this.coefficients[i] * temp;
        }
        return res == 0;
    }
}