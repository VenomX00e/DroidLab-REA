package p060M2;

import p107Z.C1506c;
import p107Z.C1509f;
import p152i3.C2239f;
import p183p2.AbstractC2686a;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: M2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1085i {

    /* JADX INFO: renamed from: a */
    public final float f4035a;

    /* JADX INFO: renamed from: b */
    public final float f4036b;

    /* JADX INFO: renamed from: c */
    public final float f4037c;

    /* JADX INFO: renamed from: d */
    public final float f4038d;

    /* JADX INFO: renamed from: e */
    public final float f4039e;

    /* JADX INFO: renamed from: f */
    public final float f4040f;

    /* JADX INFO: renamed from: g */
    public final float f4041g;

    public C1085i(float f, long j4) {
        float fM2739d = C1509f.m2739d(j4);
        this.f4035a = fM2739d;
        float fM2737b = C1509f.m2737b(j4);
        this.f4036b = fM2737b;
        float fM6058o = AbstractC3457a.m6058o(f, 0.0f, Math.min(fM2739d, fM2737b) / 2.0f);
        this.f4037c = fM6058o;
        float f4 = 2;
        float f5 = f4 * fM6058o;
        float f6 = fM2739d - f5;
        this.f4038d = f6;
        float f7 = fM2737b - f5;
        this.f4039e = f7;
        float f8 = fM6058o * 1.5707964f;
        this.f4040f = f8;
        this.f4041g = (4 * f8) + ((f6 + f7) * f4);
    }

    /* JADX INFO: renamed from: a */
    public final C2239f m1968a(float f, float f4, float f5, float f6) {
        float f7 = this.f4040f;
        double d3 = ((f7 > 0.0f ? f6 / f7 : 0.0f) * 1.5707964f) + f5;
        float fCos = (float) Math.cos(d3);
        float f8 = this.f4037c;
        return new C2239f(new C1506c(AbstractC2686a.m5193e((fCos * f8) + f, (f8 * ((float) Math.sin(d3))) + f4)), new C1506c(AbstractC2686a.m5193e(-((float) Math.cos(d3)), -((float) Math.sin(d3)))));
    }

    /* JADX INFO: renamed from: b */
    public final long m1969b(float f) {
        return ((C1506c) m1970c(f).f7683i).f5254a;
    }

    /* JADX INFO: renamed from: c */
    public final C2239f m1970c(float f) {
        float f4 = (((f % 1.0f) + 1.0f) % 1.0f) * this.f4041g;
        float f5 = this.f4038d;
        float f6 = this.f4037c;
        if (f4 < f5) {
            return new C2239f(new C1506c(AbstractC2686a.m5193e(f6 + f4, 0.0f)), new C1506c(AbstractC2686a.m5193e(0.0f, 1.0f)));
        }
        float f7 = f4 - f5;
        float f8 = this.f4040f;
        float f9 = this.f4035a;
        if (f7 < f8) {
            return m1968a(f9 - f6, f6, -1.5707964f, f7);
        }
        float f10 = f7 - f8;
        float f11 = this.f4039e;
        if (f10 < f11) {
            return new C2239f(new C1506c(AbstractC2686a.m5193e(f9, f6 + f10)), new C1506c(AbstractC2686a.m5193e(-1.0f, 0.0f)));
        }
        float f12 = f10 - f11;
        float f13 = this.f4036b;
        if (f12 < f8) {
            return m1968a(f9 - f6, f13 - f6, 0.0f, f12);
        }
        float f14 = f12 - f8;
        if (f14 < f5) {
            return new C2239f(new C1506c(AbstractC2686a.m5193e((f9 - f6) - f14, f13)), new C1506c(AbstractC2686a.m5193e(0.0f, -1.0f)));
        }
        float f15 = f14 - f5;
        if (f15 < f8) {
            return m1968a(f6, f13 - f6, 1.5707964f, f15);
        }
        float f16 = f15 - f8;
        return f16 < f11 ? new C2239f(new C1506c(AbstractC2686a.m5193e(0.0f, (f13 - f6) - f16)), new C1506c(AbstractC2686a.m5193e(1.0f, 0.0f))) : m1968a(f6, f6, 3.1415927f, f16 - f11);
    }
}
