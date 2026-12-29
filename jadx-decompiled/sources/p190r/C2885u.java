package p190r;

import p106Y2.AbstractC1489d;
import p112a0.AbstractC1570n;
import p176o.C2598g;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: r.u */
/* JADX INFO: loaded from: classes.dex */
public final class C2885u implements InterfaceC2888x {

    /* JADX INFO: renamed from: a */
    public final float f9862a;

    /* JADX INFO: renamed from: b */
    public final float f9863b;

    /* JADX INFO: renamed from: c */
    public final float f9864c;

    /* JADX INFO: renamed from: d */
    public final float f9865d;

    /* JADX INFO: renamed from: e */
    public final float f9866e;

    public C2885u(float f, float f4, float f5) {
        int iM2982w;
        this.f9862a = f;
        this.f9863b = f4;
        this.f9864c = f5;
        if (Float.isNaN(f) || Float.isNaN(f4) || Float.isNaN(f5) || Float.isNaN(1.0f)) {
            StringBuilder sbM5505c = AbstractC2864i.m5505c("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: ", f, ", ", f4, ", ");
            sbM5505c.append(f5);
            sbM5505c.append(", 1.0.");
            throw new IllegalArgumentException(sbM5505c.toString());
        }
        float[] fArr = new float[5];
        float f6 = (f4 - 0.0f) * 3.0f;
        float f7 = (1.0f - f4) * 3.0f;
        double d3 = f6;
        double d4 = f7;
        double d5 = 0.0f;
        double d6 = d4 * 2.0d;
        double d7 = (d3 - d6) + d5;
        if (d7 == 0.0d) {
            iM2982w = d4 == d5 ? 0 : AbstractC1570n.m2982w((float) ((d6 - d5) / (d6 - (d5 * 2.0d))), fArr, 0);
        } else {
            double d8 = -Math.sqrt((d4 * d4) - (d5 * d3));
            double d9 = (-d3) + d4;
            int iM2982w2 = AbstractC1570n.m2982w((float) ((-(d8 + d9)) / d7), fArr, 0);
            iM2982w = AbstractC1570n.m2982w((float) ((d8 - d9) / d7), fArr, iM2982w2) + iM2982w2;
            if (iM2982w > 1) {
                float f8 = fArr[0];
                float f9 = fArr[1];
                if (f8 > f9) {
                    fArr[0] = f9;
                    fArr[1] = f8;
                } else if (f8 == f9) {
                    iM2982w--;
                }
            }
        }
        float f10 = (f7 - f6) * 2.0f;
        int iM2982w3 = AbstractC1570n.m2982w((-f10) / (((0.0f - f7) * 2.0f) - f10), fArr, iM2982w) + iM2982w;
        float fMin = Math.min(0.0f, 1.0f);
        float fMax = Math.max(0.0f, 1.0f);
        for (int i4 = 0; i4 < iM2982w3; i4++) {
            float f11 = fArr[i4];
            float f12 = (((((((((f4 - 1.0f) * 3.0f) + 1.0f) - 0.0f) * f11) + (((1.0f - (f4 * 2.0f)) + 0.0f) * 3.0f)) * f11) + f6) * f11) + 0.0f;
            fMin = Math.min(fMin, f12);
            fMax = Math.max(fMax, f12);
        }
        long jM5017a = C2598g.m5017a(fMin, fMax);
        this.f9865d = Float.intBitsToFloat((int) (jM5017a >> 32));
        this.f9866e = Float.intBitsToFloat((int) (jM5017a & 4294967295L));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x007c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0088  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bc A[PHI: r4
      0x00bc: PHI (r4v25 float) = (r4v15 float), (r4v20 float), (r4v33 float) binds: [B:67:0x014b, B:81:0x017a, B:35:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x013a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0169  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b8  */
    @Override // p190r.InterfaceC2888x
    /* JADX INFO: renamed from: a */
    public final float mo2244a(float f) {
        float fM6007B;
        float fCos;
        if (f <= 0.0f || f >= 1.0f) {
            return f;
        }
        float f4 = 0.0f - f;
        float f5 = this.f9862a;
        float f6 = f5 - f;
        float f7 = this.f9864c;
        float f8 = f7 - f;
        double d3 = f4;
        double d4 = ((d3 - (((double) f6) * 2.0d)) + ((double) f8)) * 3.0d;
        double d5 = ((double) (f6 - f4)) * 3.0d;
        double d6 = (((double) (f6 - f8)) * 3.0d) + ((double) (-f4)) + ((double) (1.0f - f));
        if (Math.abs(d6 - 0.0d) >= 1.0E-7d) {
            double d7 = d4 / d6;
            double d8 = d5 / d6;
            double d9 = d3 / d6;
            double d10 = ((d8 * 3.0d) - (d7 * d7)) / 9.0d;
            double d11 = ((d9 * 27.0d) + ((((2.0d * d7) * d7) * d7) - ((9.0d * d7) * d8))) / 54.0d;
            double d12 = d10 * d10 * d10;
            double d13 = (d11 * d11) + d12;
            double d14 = d7 / 3.0d;
            if (d13 < 0.0d) {
                double dSqrt = Math.sqrt(-d12);
                double d15 = (-d11) / dSqrt;
                if (d15 < -1.0d) {
                    d15 = -1.0d;
                }
                if (d15 > 1.0d) {
                    d15 = 1.0d;
                }
                double dAcos = Math.acos(d15);
                double dM6007B = AbstractC3457a.m6007B((float) dSqrt) * 2.0f;
                fCos = (float) ((Math.cos(dAcos / 3.0d) * dM6007B) - d14);
                if (fCos < 0.0f) {
                    if (fCos >= -8.34465E-7f) {
                        fCos = 0.0f;
                    } else {
                        fCos = Float.NaN;
                    }
                } else if (fCos > 1.0f) {
                    if (fCos <= 1.0000008f) {
                        fCos = 1.0f;
                    } else {
                        fCos = Float.NaN;
                    }
                }
                if (Float.isNaN(fCos)) {
                    fCos = (float) ((Math.cos((6.283185307179586d + dAcos) / 3.0d) * dM6007B) - d14);
                    if (fCos < 0.0f) {
                        if (fCos >= -8.34465E-7f) {
                            fCos = 0.0f;
                        } else {
                            fCos = Float.NaN;
                        }
                    } else if (fCos > 1.0f) {
                        if (fCos <= 1.0000008f) {
                            fCos = 1.0f;
                        } else {
                            fCos = Float.NaN;
                        }
                    }
                    if (Float.isNaN(fCos)) {
                        fM6007B = (float) ((Math.cos((dAcos + 12.566370614359172d) / 3.0d) * dM6007B) - d14);
                        if (fM6007B < 0.0f) {
                            if (fM6007B >= -8.34465E-7f) {
                                fM6007B = 0.0f;
                            }
                        } else if (fM6007B > 1.0f) {
                            if (fM6007B <= 1.0000008f) {
                                fM6007B = 1.0f;
                            }
                        }
                        fM6007B = Float.NaN;
                    } else {
                        fM6007B = fCos;
                    }
                } else {
                    fM6007B = fCos;
                }
            } else if (d13 == 0.0d) {
                float f9 = -AbstractC3457a.m6007B((float) d11);
                float f10 = (float) d14;
                float f11 = (f9 * 2.0f) - f10;
                if (f11 < 0.0f) {
                    if (f11 >= -8.34465E-7f) {
                        f11 = 0.0f;
                    } else {
                        f11 = Float.NaN;
                    }
                } else if (f11 > 1.0f) {
                    if (f11 <= 1.0000008f) {
                        f11 = 1.0f;
                    } else {
                        f11 = Float.NaN;
                    }
                }
                if (Float.isNaN(f11)) {
                    fM6007B = (-f9) - f10;
                    if (fM6007B < 0.0f) {
                        if (fM6007B >= -8.34465E-7f) {
                            fM6007B = 0.0f;
                        }
                    } else if (fM6007B > 1.0f) {
                        if (fM6007B <= 1.0000008f) {
                            fM6007B = 1.0f;
                        }
                    }
                    fM6007B = Float.NaN;
                } else {
                    fM6007B = f11;
                }
            } else {
                double dSqrt2 = Math.sqrt(d13);
                fM6007B = (float) (((double) (AbstractC3457a.m6007B((float) ((-d11) + dSqrt2)) - AbstractC3457a.m6007B((float) (d11 + dSqrt2)))) - d14);
                if (fM6007B < 0.0f) {
                    if (fM6007B >= -8.34465E-7f) {
                        fM6007B = 0.0f;
                    }
                } else if (fM6007B > 1.0f) {
                    if (fM6007B <= 1.0000008f) {
                        fM6007B = 1.0f;
                    }
                }
                fM6007B = Float.NaN;
            }
        } else if (Math.abs(d4 - 0.0d) >= 1.0E-7d) {
            double dSqrt3 = Math.sqrt((d5 * d5) - ((4.0d * d4) * d3));
            double d16 = d4 * 2.0d;
            fCos = (float) ((dSqrt3 - d5) / d16);
            if (fCos < 0.0f) {
                if (fCos >= -8.34465E-7f) {
                    fCos = 0.0f;
                } else {
                    fCos = Float.NaN;
                }
            } else if (fCos > 1.0f) {
                if (fCos <= 1.0000008f) {
                    fCos = 1.0f;
                } else {
                    fCos = Float.NaN;
                }
            }
            if (Float.isNaN(fCos)) {
                fM6007B = (float) (((-d5) - dSqrt3) / d16);
                if (fM6007B < 0.0f) {
                    if (fM6007B >= -8.34465E-7f) {
                        fM6007B = 0.0f;
                    }
                } else if (fM6007B > 1.0f) {
                    if (fM6007B <= 1.0000008f) {
                        fM6007B = 1.0f;
                    }
                }
                fM6007B = Float.NaN;
            } else {
                fM6007B = fCos;
            }
        } else if (Math.abs(d5 - 0.0d) < 1.0E-7d) {
            fM6007B = Float.NaN;
        } else {
            fM6007B = (float) ((-d3) / d5);
            if (fM6007B < 0.0f) {
                if (fM6007B >= -8.34465E-7f) {
                    fM6007B = 0.0f;
                }
            } else if (fM6007B > 1.0f) {
                if (fM6007B <= 1.0000008f) {
                    fM6007B = 1.0f;
                }
            }
            fM6007B = Float.NaN;
        }
        boolean zIsNaN = Float.isNaN(fM6007B);
        float f12 = this.f9863b;
        if (zIsNaN) {
            StringBuilder sbM5505c = AbstractC2864i.m5505c("The cubic curve with parameters (", f5, ", ", f12, ", ");
            sbM5505c.append(f7);
            sbM5505c.append(", 1.0) has no solution at ");
            sbM5505c.append(f);
            throw new IllegalArgumentException(sbM5505c.toString());
        }
        float f13 = ((((((f12 - 1.0f) + 0.33333334f) * fM6007B) + (1.0f - (2.0f * f12))) * fM6007B) + f12) * 3.0f * fM6007B;
        float f14 = this.f9865d;
        if (f13 < f14) {
            f13 = f14;
        }
        float f15 = this.f9866e;
        return f13 > f15 ? f15 : f13;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2885u)) {
            return false;
        }
        C2885u c2885u = (C2885u) obj;
        return this.f9862a == c2885u.f9862a && this.f9863b == c2885u.f9863b && this.f9864c == c2885u.f9864c;
    }

    public final int hashCode() {
        return Float.hashCode(1.0f) + AbstractC1489d.m2658h(this.f9864c, AbstractC1489d.m2658h(this.f9863b, Float.hashCode(this.f9862a) * 31, 31), 31);
    }

    public final String toString() {
        return "CubicBezierEasing(a=" + this.f9862a + ", b=" + this.f9863b + ", c=" + this.f9864c + ", d=1.0)";
    }
}
