package p169m1;

import p052K2.C0979e;

/* JADX INFO: renamed from: m1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2535d {

    /* JADX INFO: renamed from: d */
    public double f8767d;

    /* JADX INFO: renamed from: e */
    public double f8768e;

    /* JADX INFO: renamed from: f */
    public double f8769f;

    /* JADX INFO: renamed from: g */
    public double f8770g;

    /* JADX INFO: renamed from: h */
    public double f8771h;

    /* JADX INFO: renamed from: i */
    public double f8772i;

    /* JADX INFO: renamed from: a */
    public double f8764a = Math.sqrt(1500.0d);

    /* JADX INFO: renamed from: b */
    public double f8765b = 0.5d;

    /* JADX INFO: renamed from: c */
    public boolean f8766c = false;

    /* JADX INFO: renamed from: j */
    public final C0979e f8773j = new C0979e();

    public C2535d(float f) {
        this.f8772i = f;
    }

    /* JADX INFO: renamed from: a */
    public final C0979e m4956a(double d3, double d4, long j4) {
        double dSin;
        double dCos;
        if (!this.f8766c) {
            if (this.f8772i == Double.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            double d5 = this.f8765b;
            if (d5 > 1.0d) {
                double d6 = this.f8764a;
                this.f8769f = (Math.sqrt((d5 * d5) - 1.0d) * d6) + ((-d5) * d6);
                double d7 = this.f8765b;
                double d8 = this.f8764a;
                this.f8770g = ((-d7) * d8) - (Math.sqrt((d7 * d7) - 1.0d) * d8);
            } else if (d5 >= 0.0d && d5 < 1.0d) {
                this.f8771h = Math.sqrt(1.0d - (d5 * d5)) * this.f8764a;
            }
            this.f8766c = true;
        }
        double d9 = j4 / 1000.0d;
        double d10 = d3 - this.f8772i;
        double d11 = this.f8765b;
        if (d11 > 1.0d) {
            double d12 = this.f8770g;
            double d13 = ((d12 * d10) - d4) / (d12 - this.f8769f);
            double d14 = d10 - d13;
            dSin = (Math.pow(2.718281828459045d, this.f8769f * d9) * d13) + (Math.pow(2.718281828459045d, d12 * d9) * d14);
            double d15 = this.f8770g;
            double dPow = Math.pow(2.718281828459045d, d15 * d9) * d14 * d15;
            double d16 = this.f8769f;
            dCos = (Math.pow(2.718281828459045d, d16 * d9) * d13 * d16) + dPow;
        } else if (d11 == 1.0d) {
            double d17 = this.f8764a;
            double d18 = (d17 * d10) + d4;
            double d19 = (d18 * d9) + d10;
            double dPow2 = Math.pow(2.718281828459045d, (-d17) * d9) * d19;
            double dPow3 = Math.pow(2.718281828459045d, (-this.f8764a) * d9) * d19;
            double d20 = -this.f8764a;
            dCos = (Math.pow(2.718281828459045d, d20 * d9) * d18) + (dPow3 * d20);
            dSin = dPow2;
        } else {
            double d21 = 1.0d / this.f8771h;
            double d22 = this.f8764a;
            double d23 = ((d11 * d22 * d10) + d4) * d21;
            dSin = ((Math.sin(this.f8771h * d9) * d23) + (Math.cos(this.f8771h * d9) * d10)) * Math.pow(2.718281828459045d, (-d11) * d22 * d9);
            double d24 = this.f8764a;
            double d25 = this.f8765b;
            double d26 = (-d24) * dSin * d25;
            double dPow4 = Math.pow(2.718281828459045d, (-d25) * d24 * d9);
            double d27 = this.f8771h;
            double dSin2 = Math.sin(d27 * d9) * (-d27) * d10;
            double d28 = this.f8771h;
            dCos = (((Math.cos(d28 * d9) * d23 * d28) + dSin2) * dPow4) + d26;
        }
        float f = (float) (dSin + this.f8772i);
        C0979e c0979e = this.f8773j;
        c0979e.f3758a = f;
        c0979e.f3759b = (float) dCos;
        return c0979e;
    }
}
