package p190r;

/* JADX INFO: renamed from: r.B */
/* JADX INFO: loaded from: classes.dex */
public final class C2824B implements InterfaceC2823A {

    /* JADX INFO: renamed from: a */
    public final float f9626a;

    /* JADX INFO: renamed from: b */
    public final C2837O f9627b;

    public C2824B(float f, float f4) {
        this.f9626a = f4;
        C2837O c2837o = new C2837O();
        c2837o.f9675a = 1.0f;
        double dSqrt = Math.sqrt(50.0d);
        c2837o.f9676b = dSqrt;
        c2837o.f9677c = false;
        if (((float) (dSqrt * dSqrt)) <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        c2837o.f9676b = Math.sqrt(f);
        c2837o.f9677c = false;
        this.f9627b = c2837o;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0132  */
    @Override // p190r.InterfaceC2823A
    /* JADX INFO: renamed from: b */
    public final long mo5452b(float f, float f4, float f5) {
        double dLog;
        long j4;
        double d3 = this.f9627b.f9676b;
        float f6 = this.f9626a;
        double d4 = (float) (d3 * d3);
        double d5 = 1.0f;
        double d6 = f5 / f6;
        double d7 = (f - f4) / f6;
        double dSqrt = Math.sqrt(d4) * d5 * 2.0d;
        double d8 = (dSqrt * dSqrt) - (d4 * 4.0d);
        double d9 = -dSqrt;
        C2884t c2884t = d8 < 0.0d ? new C2884t(0.0d, Math.sqrt(Math.abs(d8))) : new C2884t(Math.sqrt(d8), 0.0d);
        c2884t.f9860a = (c2884t.f9860a + d9) * 0.5d;
        c2884t.f9861b *= 0.5d;
        C2884t c2884t2 = d8 < 0.0d ? new C2884t(0.0d, Math.sqrt(Math.abs(d8))) : new C2884t(Math.sqrt(d8), 0.0d);
        double d10 = -1;
        double d11 = c2884t2.f9860a * d10;
        double d12 = c2884t2.f9861b * d10;
        c2884t2.f9860a = (d11 + d9) * 0.5d;
        c2884t2.f9861b = d12 * 0.5d;
        if (d7 == 0.0d && d6 == 0.0d) {
            j4 = 0;
        } else {
            if (d7 < 0.0d) {
                d6 = -d6;
            }
            double dAbs = Math.abs(d7);
            if (d5 > 1.0d) {
                double d13 = c2884t.f9860a;
                double d14 = c2884t2.f9860a;
                double d15 = (d13 * dAbs) - d6;
                double d16 = d13 - d14;
                double d17 = d15 / d16;
                double d18 = dAbs - d17;
                dLog = Math.log(Math.abs(d5 / d18)) / d13;
                double dLog2 = Math.log(Math.abs(d5 / d17)) / d14;
                if (Double.isInfinite(dLog) || Double.isNaN(dLog)) {
                    dLog = dLog2;
                } else if (!Double.isInfinite(dLog2) && !Double.isNaN(dLog2)) {
                    dLog = Math.max(dLog, dLog2);
                }
                double d19 = d18 * d13;
                double dLog3 = Math.log(d19 / ((-d17) * d14)) / (d14 - d13);
                if (Double.isNaN(dLog3) || dLog3 <= 0.0d) {
                    d5 = -d5;
                } else if (dLog3 <= 0.0d) {
                    dLog = Math.log((-((d17 * d14) * d14)) / (d19 * d13)) / d16;
                } else if ((-((Math.exp(dLog3 * d14) * d17) + (Math.exp(d13 * dLog3) * d18))) < d5) {
                    d5 = -d5;
                    dLog = (d17 <= 0.0d || d18 >= 0.0d) ? dLog : 0.0d;
                } else {
                    dLog = Math.log((-((d17 * d14) * d14)) / (d19 * d13)) / d16;
                }
                double d20 = d17 * d14;
                if (Math.abs((Math.exp(d14 * dLog) * d20) + (Math.exp(d13 * dLog) * d19)) >= 1.0E-4d) {
                    int i4 = 0;
                    double dAbs2 = Double.MAX_VALUE;
                    while (dAbs2 > 0.001d && i4 < 100) {
                        i4++;
                        double d21 = d13 * dLog;
                        double d22 = d14 * dLog;
                        double dExp = dLog - ((((Math.exp(d22) * d17) + (Math.exp(d21) * d18)) + d5) / ((Math.exp(d22) * d20) + (Math.exp(d21) * d19)));
                        dAbs2 = Math.abs(dLog - dExp);
                        dLog = dExp;
                    }
                }
            } else if (d5 < 1.0d) {
                double d23 = c2884t.f9860a;
                double d24 = (d6 - (d23 * dAbs)) / c2884t.f9861b;
                dLog = Math.log(d5 / Math.sqrt((d24 * d24) + (dAbs * dAbs))) / d23;
            } else {
                double d25 = c2884t.f9860a;
                double d26 = d25 * dAbs;
                double d27 = d6 - d26;
                double dLog4 = Math.log(Math.abs(d5 / dAbs)) / d25;
                double dLog5 = Math.log(Math.abs(d5 / d27));
                double dLog6 = dLog5;
                for (int i5 = 0; i5 < 6; i5++) {
                    dLog6 = dLog5 - Math.log(Math.abs(dLog6 / d25));
                }
                double d28 = dLog6 / d25;
                if (Double.isInfinite(dLog4) || Double.isNaN(dLog4)) {
                    dLog4 = d28;
                } else if (!Double.isInfinite(d28) && !Double.isNaN(d28)) {
                    dLog4 = Math.max(dLog4, d28);
                }
                double d29 = (-(d26 + d27)) / (d25 * d27);
                double d30 = d25 * d29;
                double dExp2 = (Math.exp(d30) * d27 * d29) + (Math.exp(d30) * dAbs);
                if (Double.isNaN(d29) || d29 <= 0.0d) {
                    d5 = -d5;
                } else if (d29 <= 0.0d || (-dExp2) >= d5) {
                    dLog4 = (-(2.0d / d25)) - (dAbs / d27);
                } else {
                    d5 = -d5;
                    dLog4 = (d27 >= 0.0d || dAbs <= 0.0d) ? dLog4 : 0.0d;
                }
                int i6 = 0;
                double dAbs3 = Double.MAX_VALUE;
                while (dAbs3 > 0.001d && i6 < 100) {
                    i6++;
                    double d31 = d25 * dLog4;
                    double dExp3 = dLog4 - (((Math.exp(d31) * ((d27 * dLog4) + dAbs)) + d5) / (Math.exp(d31) * (((d31 + ((double) 1)) * d27) + d26)));
                    dAbs3 = Math.abs(dLog4 - dExp3);
                    dLog4 = dExp3;
                }
                dLog = dLog4;
            }
            j4 = (long) (dLog * 1000.0d);
        }
        return j4 * 1000000;
    }

    @Override // p190r.InterfaceC2823A
    /* JADX INFO: renamed from: c */
    public final float mo5453c(float f, float f4, float f5, long j4) {
        C2837O c2837o = this.f9627b;
        c2837o.f9675a = f4;
        return Float.intBitsToFloat((int) (c2837o.m5457a(f, f5, j4 / 1000000) >> 32));
    }

    @Override // p190r.InterfaceC2823A
    /* JADX INFO: renamed from: d */
    public final float mo5454d(float f, float f4, float f5, long j4) {
        C2837O c2837o = this.f9627b;
        c2837o.f9675a = f4;
        return Float.intBitsToFloat((int) (c2837o.m5457a(f, f5, j4 / 1000000) & 4294967295L));
    }

    @Override // p190r.InterfaceC2823A
    /* JADX INFO: renamed from: e */
    public final float mo5455e(float f, float f4, float f5) {
        return 0.0f;
    }
}
