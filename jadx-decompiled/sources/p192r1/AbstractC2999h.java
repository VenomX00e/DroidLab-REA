package p192r1;

import p167m.C2528a;
import p176o.C2598g;

/* JADX INFO: renamed from: r1.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2999h {

    /* JADX INFO: renamed from: a */
    public static final long f10320a = C2598g.m5017a(0.0f, 0.0f);

    /* JADX INFO: renamed from: b */
    public static final float f10321b = 3.1415927f;

    /* JADX INFO: renamed from: a */
    public static final long m5695a(float f, float f4) {
        float fSqrt = (float) Math.sqrt((f4 * f4) + (f * f));
        if (fSqrt > 0.0f) {
            return C2598g.m5017a(f / fSqrt, f4 / fSqrt);
        }
        throw new IllegalArgumentException("Required distance greater than zero");
    }

    /* JADX INFO: renamed from: b */
    public static final float m5696b(float f, float f4, float f5) {
        return (f5 * f4) + ((1 - f5) * f);
    }

    /* JADX INFO: renamed from: c */
    public static long m5697c(float f, float f4) {
        double d3 = f4;
        return C2528a.m4951t(C2528a.m4953v(f, C2598g.m5017a((float) Math.cos(d3), (float) Math.sin(d3))), f10320a);
    }
}
