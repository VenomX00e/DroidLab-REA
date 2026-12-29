package p192r1;

import p167m.C2528a;
import p176o.C2598g;

/* JADX INFO: renamed from: r1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2997f {

    /* JADX INFO: renamed from: a */
    public final long f10307a;

    /* JADX INFO: renamed from: b */
    public final long f10308b;

    /* JADX INFO: renamed from: c */
    public final long f10309c;

    /* JADX INFO: renamed from: d */
    public final long f10310d;

    /* JADX INFO: renamed from: e */
    public final long f10311e;

    /* JADX INFO: renamed from: f */
    public final float f10312f;

    /* JADX INFO: renamed from: g */
    public final float f10313g;

    /* JADX INFO: renamed from: h */
    public final float f10314h;

    /* JADX INFO: renamed from: i */
    public long f10315i;

    public C2997f(long j4, long j5, long j6, C2992a c2992a) {
        this.f10307a = j4;
        this.f10308b = j5;
        this.f10309c = j6;
        long jM4944m = C2528a.m4944m(C2528a.m4950s(j4, j5));
        this.f10310d = jM4944m;
        long jM4944m2 = C2528a.m4944m(C2528a.m4950s(j6, j5));
        this.f10311e = jM4944m2;
        float f = c2992a.f10300a;
        this.f10312f = f;
        this.f10313g = c2992a.f10301b;
        float fM4940i = C2528a.m4940i(jM4944m, jM4944m2);
        float f4 = 1;
        float f5 = AbstractC2999h.f10321b;
        float fSqrt = (float) Math.sqrt(f4 - (fM4940i * fM4940i));
        this.f10314h = ((double) fSqrt) > 0.001d ? ((fM4940i + f4) * f) / fSqrt : 0.0f;
        this.f10315i = C2598g.m5017a(0.0f, 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0094  */
    /* JADX INFO: renamed from: b */
    public static C2993b m5692b(float f, float f4, long j4, long j5, long j6, long j7, long j8, float f5) {
        C2598g c2598g;
        long jM4944m = C2528a.m4944m(C2528a.m4950s(j5, j4));
        long jM4951t = C2528a.m4951t(j4, C2528a.m4953v(1 + f4, C2528a.m4953v(f, jM4944m)));
        long jM4939h = C2528a.m4939h(2.0f, C2528a.m4951t(j6, j7));
        long jM5017a = C2598g.m5017a(AbstractC2999h.m5696b(C2528a.m4948q(j6), C2528a.m4948q(jM4939h), f4), AbstractC2999h.m5696b(C2528a.m4949r(j6), C2528a.m4949r(jM4939h), f4));
        long jM4951t2 = C2528a.m4951t(j8, C2528a.m4953v(f5, AbstractC2999h.m5695a(C2528a.m4948q(jM5017a) - C2528a.m4948q(j8), C2528a.m4949r(jM5017a) - C2528a.m4949r(j8))));
        long jM4950s = C2528a.m4950s(jM4951t2, j8);
        long jM5017a2 = C2598g.m5017a(-C2528a.m4949r(jM4950s), C2528a.m4948q(jM4950s));
        long jM5017a3 = C2598g.m5017a(-C2528a.m4949r(jM5017a2), C2528a.m4948q(jM5017a2));
        float fM4940i = C2528a.m4940i(jM4944m, jM5017a3);
        if (Math.abs(fM4940i) < 1.0E-4f) {
            c2598g = null;
        } else {
            float fM4940i2 = C2528a.m4940i(C2528a.m4950s(jM4951t2, j5), jM5017a3);
            if (Math.abs(fM4940i) < Math.abs(fM4940i2) * 1.0E-4f) {
                c2598g = null;
            } else {
                c2598g = new C2598g(C2528a.m4951t(j5, C2528a.m4953v(fM4940i2 / fM4940i, jM4944m)));
            }
        }
        long j9 = c2598g != null ? c2598g.f8909a : j6;
        long jM4939h2 = C2528a.m4939h(3.0f, C2528a.m4951t(jM4951t, C2528a.m4953v(2.0f, j9)));
        return new C2993b(new float[]{C2528a.m4948q(jM4951t), C2528a.m4949r(jM4951t), C2528a.m4948q(jM4939h2), C2528a.m4949r(jM4939h2), C2528a.m4948q(j9), C2528a.m4949r(j9), C2528a.m4948q(jM4951t2), C2528a.m4949r(jM4951t2)});
    }

    /* JADX INFO: renamed from: a */
    public final float m5693a(float f) {
        float fM5694c = m5694c();
        float f4 = this.f10313g;
        if (f > fM5694c) {
            return f4;
        }
        float f5 = this.f10314h;
        if (f > f5) {
            return ((f - f5) * f4) / (m5694c() - f5);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: c */
    public final float m5694c() {
        return (1 + this.f10313g) * this.f10314h;
    }
}
