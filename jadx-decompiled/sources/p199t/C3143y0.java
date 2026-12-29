package p199t;

import p107Z.C1506c;
import p158k0.C2394m;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: t.y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3143y0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10802a = 1;

    /* JADX INFO: renamed from: b */
    public long f10803b = 0;

    /* JADX INFO: renamed from: c */
    public Object f10804c;

    public C3143y0() {
    }

    /* JADX INFO: renamed from: a */
    public C1506c m5773a(C2394m c2394m, float f) {
        float fAbs;
        long jM5193e;
        long jM2726h = C1506c.m2726h(this.f10803b, C1506c.m2725g(c2394m.f8309c, c2394m.f8313g));
        this.f10803b = jM2726h;
        EnumC3080L enumC3080L = (EnumC3080L) this.f10804c;
        EnumC3080L enumC3080L2 = EnumC3080L.f10572j;
        if (enumC3080L == null) {
            fAbs = C1506c.m2721c(jM2726h);
        } else {
            fAbs = Math.abs(enumC3080L == enumC3080L2 ? C1506c.m2722d(jM2726h) : C1506c.m2723e(jM2726h));
        }
        if (fAbs < f) {
            return null;
        }
        if (enumC3080L == null) {
            long j4 = this.f10803b;
            float fM2721c = C1506c.m2721c(j4);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32)) / fM2721c;
            jM5193e = C1506c.m2725g(this.f10803b, C1506c.m2727i(f, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j4 & 4294967295L)) / fM2721c)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32)));
        } else {
            long j5 = this.f10803b;
            float fM2722d = enumC3080L == enumC3080L2 ? C1506c.m2722d(j5) : C1506c.m2723e(j5);
            long j6 = this.f10803b;
            float fSignum = fM2722d - (Math.signum(enumC3080L == enumC3080L2 ? C1506c.m2722d(j6) : C1506c.m2723e(j6)) * f);
            long j7 = this.f10803b;
            float fM2723e = enumC3080L == enumC3080L2 ? C1506c.m2723e(j7) : C1506c.m2722d(j7);
            jM5193e = enumC3080L == enumC3080L2 ? AbstractC2686a.m5193e(fSignum, fM2723e) : AbstractC2686a.m5193e(fM2723e, fSignum);
        }
        return new C1506c(jM5193e);
    }

    /* JADX INFO: renamed from: b */
    public int m5774b(int i4) {
        C3143y0 c3143y0 = (C3143y0) this.f10804c;
        if (c3143y0 == null) {
            return i4 >= 64 ? Long.bitCount(this.f10803b) : Long.bitCount(this.f10803b & ((1 << i4) - 1));
        }
        if (i4 < 64) {
            return Long.bitCount(this.f10803b & ((1 << i4) - 1));
        }
        return Long.bitCount(this.f10803b) + c3143y0.m5774b(i4 - 64);
    }

    /* JADX INFO: renamed from: c */
    public boolean m5775c(int i4) {
        if (i4 < 64) {
            return (this.f10803b & (1 << i4)) != 0;
        }
        if (((C3143y0) this.f10804c) == null) {
            this.f10804c = new C3143y0();
        }
        return ((C3143y0) this.f10804c).m5775c(i4 - 64);
    }

    /* JADX INFO: renamed from: d */
    public void m5776d() {
        this.f10803b = 0L;
        C3143y0 c3143y0 = (C3143y0) this.f10804c;
        if (c3143y0 != null) {
            c3143y0.m5776d();
        }
    }

    public String toString() {
        switch (this.f10802a) {
            case 1:
                if (((C3143y0) this.f10804c) == null) {
                    return Long.toBinaryString(this.f10803b);
                }
                return ((C3143y0) this.f10804c).toString() + "xx" + Long.toBinaryString(this.f10803b);
            default:
                return super.toString();
        }
    }

    public C3143y0(EnumC3080L enumC3080L) {
        this.f10804c = enumC3080L;
    }
}
