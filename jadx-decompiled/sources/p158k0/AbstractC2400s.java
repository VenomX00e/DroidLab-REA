package p158k0;

import p107Z.C1506c;

/* JADX INFO: renamed from: k0.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2400s {

    /* JADX INFO: renamed from: a */
    public static final StackTraceElement[] f8338a = new StackTraceElement[0];

    /* JADX INFO: renamed from: a */
    public static final boolean m4718a(C2394m c2394m) {
        return !c2394m.f8314h && c2394m.f8310d;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m4719b(C2394m c2394m) {
        return (c2394m.m4712b() || !c2394m.f8314h || c2394m.f8310d) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m4720c(C2394m c2394m) {
        return c2394m.f8314h && !c2394m.f8310d;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m4721d(C2394m c2394m, long j4) {
        long j5 = c2394m.f8309c;
        float fM2722d = C1506c.m2722d(j5);
        float fM2723e = C1506c.m2723e(j5);
        return fM2722d < 0.0f || fM2722d > ((float) ((int) (j4 >> 32))) || fM2723e < 0.0f || fM2723e > ((float) ((int) (j4 & 4294967295L)));
    }

    /* JADX INFO: renamed from: e */
    public static final long m4722e(C2394m c2394m, boolean z4) {
        long jM2725g = C1506c.m2725g(c2394m.f8309c, c2394m.f8313g);
        if (z4 || !c2394m.m4712b()) {
            return jM2725g;
        }
        return 0L;
    }
}
