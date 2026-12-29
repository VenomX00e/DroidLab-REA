package p190r;

import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: r.C */
/* JADX INFO: loaded from: classes.dex */
public final class C2825C implements InterfaceC2823A {

    /* JADX INFO: renamed from: a */
    public final int f9628a;

    /* JADX INFO: renamed from: b */
    public final int f9629b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2888x f9630c;

    /* JADX INFO: renamed from: d */
    public final long f9631d;

    /* JADX INFO: renamed from: e */
    public final long f9632e;

    public C2825C(int i4, int i5, InterfaceC2888x interfaceC2888x) {
        this.f9628a = i4;
        this.f9629b = i5;
        this.f9630c = interfaceC2888x;
        this.f9631d = ((long) i4) * 1000000;
        this.f9632e = ((long) i5) * 1000000;
    }

    @Override // p190r.InterfaceC2823A
    /* JADX INFO: renamed from: b */
    public final long mo5452b(float f, float f4, float f5) {
        return ((long) (this.f9629b + this.f9628a)) * 1000000;
    }

    @Override // p190r.InterfaceC2823A
    /* JADX INFO: renamed from: c */
    public final float mo5453c(float f, float f4, float f5, long j4) {
        float fM6060q = this.f9628a == 0 ? 1.0f : AbstractC3457a.m6060q(j4 - this.f9632e, 0L, this.f9631d) / this.f9631d;
        if (fM6060q < 0.0f) {
            fM6060q = 0.0f;
        }
        float fMo2244a = this.f9630c.mo2244a(fM6060q <= 1.0f ? fM6060q : 1.0f);
        C2871l0 c2871l0 = AbstractC2873m0.f9837a;
        return (f4 * fMo2244a) + ((1 - fMo2244a) * f);
    }

    @Override // p190r.InterfaceC2823A
    /* JADX INFO: renamed from: d */
    public final float mo5454d(float f, float f4, float f5, long j4) {
        long jM6060q = AbstractC3457a.m6060q(j4 - this.f9632e, 0L, this.f9631d);
        if (jM6060q < 0) {
            return 0.0f;
        }
        if (jM6060q == 0) {
            return f5;
        }
        return (mo5453c(f, f4, f5, jM6060q) - mo5453c(f, f4, f5, jM6060q - 1000000)) * 1000.0f;
    }
}
