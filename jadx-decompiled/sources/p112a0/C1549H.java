package p112a0;

import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;

/* JADX INFO: renamed from: a0.H */
/* JADX INFO: loaded from: classes.dex */
public final class C1549H implements InterfaceC0906b {

    /* JADX INFO: renamed from: i */
    public int f5340i;

    /* JADX INFO: renamed from: j */
    public float f5341j;

    /* JADX INFO: renamed from: k */
    public float f5342k;

    /* JADX INFO: renamed from: l */
    public float f5343l;

    /* JADX INFO: renamed from: m */
    public long f5344m;

    /* JADX INFO: renamed from: n */
    public long f5345n;

    /* JADX INFO: renamed from: o */
    public float f5346o;

    /* JADX INFO: renamed from: p */
    public float f5347p;

    /* JADX INFO: renamed from: q */
    public long f5348q;

    /* JADX INFO: renamed from: r */
    public InterfaceC1552K f5349r;

    /* JADX INFO: renamed from: s */
    public boolean f5350s;

    /* JADX INFO: renamed from: t */
    public long f5351t;

    /* JADX INFO: renamed from: u */
    public InterfaceC0906b f5352u;

    /* JADX INFO: renamed from: v */
    public EnumC0914j f5353v;

    /* JADX INFO: renamed from: w */
    public AbstractC1545D f5354w;

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: a */
    public final float mo1705a() {
        return this.f5352u.mo1705a();
    }

    /* JADX INFO: renamed from: b */
    public final void m2858b(float f) {
        if (this.f5343l == f) {
            return;
        }
        this.f5340i |= 4;
        this.f5343l = f;
    }

    /* JADX INFO: renamed from: d */
    public final void m2859d(float f) {
        if (this.f5347p == f) {
            return;
        }
        this.f5340i |= 2048;
        this.f5347p = f;
    }

    /* JADX INFO: renamed from: e */
    public final void m2860e(float f) {
        if (this.f5346o == f) {
            return;
        }
        this.f5340i |= 256;
        this.f5346o = f;
    }

    /* JADX INFO: renamed from: f */
    public final void m2861f(float f) {
        if (this.f5341j == f) {
            return;
        }
        this.f5340i |= 1;
        this.f5341j = f;
    }

    /* JADX INFO: renamed from: h */
    public final void m2862h(float f) {
        if (this.f5342k == f) {
            return;
        }
        this.f5340i |= 2;
        this.f5342k = f;
    }

    /* JADX INFO: renamed from: i */
    public final void m2863i(long j4) {
        if (C1555N.m2865a(this.f5348q, j4)) {
            return;
        }
        this.f5340i |= 4096;
        this.f5348q = j4;
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: k */
    public final float mo1707k() {
        return this.f5352u.mo1707k();
    }
}
