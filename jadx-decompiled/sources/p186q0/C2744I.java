package p186q0;

import p010C.C0051g;
import p111a.AbstractC1541a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: q0.I */
/* JADX INFO: loaded from: classes.dex */
public final class C2744I {

    /* JADX INFO: renamed from: a */
    public final C2736A f9400a;

    /* JADX INFO: renamed from: b */
    public boolean f9401b;

    /* JADX INFO: renamed from: d */
    public boolean f9403d;

    /* JADX INFO: renamed from: e */
    public boolean f9404e;

    /* JADX INFO: renamed from: f */
    public boolean f9405f;

    /* JADX INFO: renamed from: g */
    public boolean f9406g;

    /* JADX INFO: renamed from: h */
    public boolean f9407h;

    /* JADX INFO: renamed from: i */
    public boolean f9408i;

    /* JADX INFO: renamed from: j */
    public int f9409j;

    /* JADX INFO: renamed from: k */
    public int f9410k;

    /* JADX INFO: renamed from: l */
    public boolean f9411l;

    /* JADX INFO: renamed from: m */
    public boolean f9412m;

    /* JADX INFO: renamed from: n */
    public int f9413n;

    /* JADX INFO: renamed from: o */
    public boolean f9414o;

    /* JADX INFO: renamed from: p */
    public boolean f9415p;

    /* JADX INFO: renamed from: q */
    public int f9416q;

    /* JADX INFO: renamed from: s */
    public C2742G f9418s;

    /* JADX INFO: renamed from: c */
    public int f9402c = 5;

    /* JADX INFO: renamed from: r */
    public final C2743H f9417r = new C2743H(this);

    /* JADX INFO: renamed from: t */
    public long f9419t = AbstractC1541a.m2824e(0, 0, 15);

    /* JADX INFO: renamed from: u */
    public final C0051g f9420u = new C0051g(23, this);

    public C2744I(C2736A c2736a) {
        this.f9400a = c2736a;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC2760Z m5321a() {
        return (AbstractC2760Z) this.f9400a.f9309C.f3044d;
    }

    /* JADX INFO: renamed from: b */
    public final void m5322b(int i4) {
        int i5 = this.f9413n;
        this.f9413n = i4;
        if ((i5 == 0) != (i4 == 0)) {
            C2736A c2736aM5257q = this.f9400a.m5257q();
            C2744I c2744i = c2736aM5257q != null ? c2736aM5257q.f9310D : null;
            if (c2744i != null) {
                if (i4 == 0) {
                    c2744i.m5322b(c2744i.f9413n - 1);
                } else {
                    c2744i.m5322b(c2744i.f9413n + 1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5323c(int i4) {
        int i5 = this.f9416q;
        this.f9416q = i4;
        if ((i5 == 0) != (i4 == 0)) {
            C2736A c2736aM5257q = this.f9400a.m5257q();
            C2744I c2744i = c2736aM5257q != null ? c2736aM5257q.f9310D : null;
            if (c2744i != null) {
                if (i4 == 0) {
                    c2744i.m5323c(c2744i.f9416q - 1);
                } else {
                    c2744i.m5323c(c2744i.f9416q + 1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m5324d(boolean z4) {
        if (this.f9412m != z4) {
            this.f9412m = z4;
            if (z4 && !this.f9411l) {
                m5322b(this.f9413n + 1);
            } else {
                if (z4 || this.f9411l) {
                    return;
                }
                m5322b(this.f9413n - 1);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5325e(boolean z4) {
        if (this.f9411l != z4) {
            this.f9411l = z4;
            if (z4 && !this.f9412m) {
                m5322b(this.f9413n + 1);
            } else {
                if (z4 || this.f9412m) {
                    return;
                }
                m5322b(this.f9413n - 1);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m5326f(boolean z4) {
        if (this.f9415p != z4) {
            this.f9415p = z4;
            if (z4 && !this.f9414o) {
                m5323c(this.f9416q + 1);
            } else {
                if (z4 || this.f9414o) {
                    return;
                }
                m5323c(this.f9416q - 1);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m5327g(boolean z4) {
        if (this.f9414o != z4) {
            this.f9414o = z4;
            if (z4 && !this.f9415p) {
                m5323c(this.f9416q + 1);
            } else {
                if (z4 || this.f9415p) {
                    return;
                }
                m5323c(this.f9416q - 1);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m5328h() {
        C2743H c2743h = this.f9417r;
        C2744I c2744i = c2743h.f9386M;
        Object obj = c2743h.f9397x;
        C2736A c2736a = this.f9400a;
        if ((obj != null || c2744i.m5321a().mo5088f() != null) && c2743h.f9396w) {
            c2743h.f9396w = false;
            c2743h.f9397x = c2744i.m5321a().mo5088f();
            C2736A c2736aM5257q = c2736a.m5257q();
            if (c2736aM5257q != null) {
                C2736A.m5223P(c2736aM5257q, false, 7);
            }
        }
        C2742G c2742g = this.f9418s;
        if (c2742g != null) {
            C2744I c2744i2 = c2742g.f9360E;
            if (c2742g.f9358C == null) {
                AbstractC2748M abstractC2748MMo5367E0 = c2744i2.m5321a().mo5367E0();
                AbstractC3284h.m5895b(abstractC2748MMo5367E0);
                if (abstractC2748MMo5367E0.f9432s.mo5088f() == null) {
                    return;
                }
            }
            if (c2742g.f9357B) {
                c2742g.f9357B = false;
                AbstractC2748M abstractC2748MMo5367E1 = c2744i2.m5321a().mo5367E0();
                AbstractC3284h.m5895b(abstractC2748MMo5367E1);
                c2742g.f9358C = abstractC2748MMo5367E1.f9432s.mo5088f();
                if (AbstractC2739D.m5292p(c2736a)) {
                    C2736A c2736aM5257q2 = c2736a.m5257q();
                    if (c2736aM5257q2 != null) {
                        C2736A.m5223P(c2736aM5257q2, false, 7);
                        return;
                    }
                    return;
                }
                C2736A c2736aM5257q3 = c2736a.m5257q();
                if (c2736aM5257q3 != null) {
                    C2736A.m5222N(c2736aM5257q3, false, 7);
                }
            }
        }
    }
}
