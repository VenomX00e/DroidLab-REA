package p190r;

import p035H.C0654A0;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0732l0;
import p035H.C0733m;
import p035H.C0741q;
import p035H.C0752v0;
import p035H.InterfaceC0717e0;
import p044J.C0902d;
import p211v3.InterfaceC3206e;

/* JADX INFO: renamed from: r.I */
/* JADX INFO: loaded from: classes.dex */
public final class C2831I {

    /* JADX INFO: renamed from: a */
    public final C0902d f9654a = new C0902d(new C2827E[16]);

    /* JADX INFO: renamed from: b */
    public final C0732l0 f9655b;

    /* JADX INFO: renamed from: c */
    public long f9656c;

    /* JADX INFO: renamed from: d */
    public final C0732l0 f9657d;

    public C2831I() {
        Boolean bool = Boolean.FALSE;
        C0702Z c0702z = C0702Z.f2914n;
        this.f9655b = C0713d.m1369G(bool, c0702z);
        this.f9656c = Long.MIN_VALUE;
        this.f9657d = C0713d.m1369G(Boolean.TRUE, c0702z);
    }

    /* JADX INFO: renamed from: a */
    public final void m5456a(C0741q c0741q, int i4) {
        c0741q.m1447T(-318043801);
        if ((((c0741q.m1467i(this) ? 4 : 2) | i4) & 3) == 2 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            Object objM1438J = c0741q.m1438J();
            C0702Z c0702z = C0733m.f2959a;
            if (objM1438J == c0702z) {
                objM1438J = C0713d.m1369G(null, C0702Z.f2914n);
                c0741q.m1457b0(objM1438J);
            }
            InterfaceC0717e0 interfaceC0717e0 = (InterfaceC0717e0) objM1438J;
            if (((Boolean) this.f9657d.getValue()).booleanValue() || ((Boolean) this.f9655b.getValue()).booleanValue()) {
                c0741q.m1446S(1719915818);
                boolean zM1467i = c0741q.m1467i(this);
                Object objM1438J2 = c0741q.m1438J();
                if (zM1467i || objM1438J2 == c0702z) {
                    objM1438J2 = new C2830H(interfaceC0717e0, this, null);
                    c0741q.m1457b0(objM1438J2);
                }
                C0713d.m1384d(c0741q, this, (InterfaceC3206e) objM1438J2);
                c0741q.m1476r(false);
            } else {
                c0741q.m1446S(1721436120);
                c0741q.m1476r(false);
            }
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0654A0(i4, 8, this);
        }
    }
}
