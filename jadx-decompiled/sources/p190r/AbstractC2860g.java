package p190r;

import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0733m;
import p035H.C0741q;
import p035H.C0758y0;
import p035H.InterfaceC0706a1;
import p035H.InterfaceC0717e0;
import p038H3.AbstractC0777j;
import p038H3.InterfaceC0774g;
import p111a.AbstractC1541a;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: r.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2860g {

    /* JADX INFO: renamed from: a */
    public static final C2838P f9780a = AbstractC2854d.m5486m(7, null);

    static {
        Object obj = AbstractC2881q0.f9859a;
        AbstractC1541a.m2831k(0.5f, 0.5f);
        AbstractC2686a.m5193e(0.5f, 0.5f);
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC0706a1 m5489a(float f, C2869k0 c2869k0, String str, InterfaceC3204c interfaceC3204c, C0741q c0741q, int i4, int i5) {
        InterfaceC2870l interfaceC2870l;
        Float fValueOf = Float.valueOf(0.01f);
        InterfaceC3204c interfaceC3204c2 = (i5 & 16) != 0 ? null : interfaceC3204c;
        if (c2869k0 == f9780a) {
            c0741q.m1446S(1125598679);
            boolean zM1460d = c0741q.m1460d(0.01f);
            Object objM1438J = c0741q.m1438J();
            if (zM1460d || objM1438J == C0733m.f2959a) {
                objM1438J = AbstractC2854d.m5486m(3, fValueOf);
                c0741q.m1457b0(objM1438J);
            }
            c0741q.m1476r(false);
            interfaceC2870l = (C2838P) objM1438J;
        } else {
            c0741q.m1446S(1125708605);
            c0741q.m1476r(false);
            interfaceC2870l = c2869k0;
        }
        return m5490b(Float.valueOf(f), AbstractC2873m0.f9837a, interfaceC2870l, fValueOf, str, interfaceC3204c2, c0741q, 24576 | ((i4 << 3) & 458752), 0);
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC0706a1 m5490b(Object obj, C2871l0 c2871l0, InterfaceC2870l interfaceC2870l, Float f, String str, InterfaceC3204c interfaceC3204c, C0741q c0741q, int i4, int i5) {
        if ((i5 & 8) != 0) {
            f = null;
        }
        Object objM1438J = c0741q.m1438J();
        Object obj2 = C0733m.f2959a;
        if (objM1438J == obj2) {
            objM1438J = C0713d.m1369G(null, C0702Z.f2914n);
            c0741q.m1457b0(objM1438J);
        }
        InterfaceC0717e0 interfaceC0717e0 = (InterfaceC0717e0) objM1438J;
        Object objM1438J2 = c0741q.m1438J();
        if (objM1438J2 == obj2) {
            objM1438J2 = new C2852c(obj, c2871l0, f);
            c0741q.m1457b0(objM1438J2);
        }
        C2852c c2852c = (C2852c) objM1438J2;
        InterfaceC0717e0 interfaceC0717e0M1372J = C0713d.m1372J(interfaceC3204c, c0741q);
        if (f != null && (interfaceC2870l instanceof C2838P)) {
            C2838P c2838p = (C2838P) interfaceC2870l;
            if (!AbstractC3284h.m5894a(c2838p.f9679b, f)) {
                interfaceC2870l = new C2838P(c2838p.f9678a, f);
            }
        }
        InterfaceC0717e0 interfaceC0717e0M1372J2 = C0713d.m1372J(interfaceC2870l, c0741q);
        Object objM1438J3 = c0741q.m1438J();
        if (objM1438J3 == obj2) {
            objM1438J3 = AbstractC0777j.m1561a(-1, 6, null);
            c0741q.m1457b0(objM1438J3);
        }
        InterfaceC0774g interfaceC0774g = (InterfaceC0774g) objM1438J3;
        boolean zM1467i = c0741q.m1467i(interfaceC0774g) | c0741q.m1467i(obj);
        Object objM1438J4 = c0741q.m1438J();
        if (zM1467i || objM1438J4 == obj2) {
            objM1438J4 = new C0758y0(interfaceC0774g, 8, obj);
            c0741q.m1457b0(objM1438J4);
        }
        C0713d.m1386f((InterfaceC3202a) objM1438J4, c0741q);
        boolean zM1467i2 = c0741q.m1467i(interfaceC0774g) | c0741q.m1467i(c2852c) | c0741q.m1465g(interfaceC0717e0M1372J2) | c0741q.m1465g(interfaceC0717e0M1372J);
        Object objM1438J5 = c0741q.m1438J();
        if (zM1467i2 || objM1438J5 == obj2) {
            Object c2858f = new C2858f(interfaceC0774g, c2852c, interfaceC0717e0M1372J2, interfaceC0717e0M1372J, null);
            c0741q.m1457b0(c2858f);
            objM1438J5 = c2858f;
        }
        C0713d.m1384d(c0741q, interfaceC0774g, (InterfaceC3206e) objM1438J5);
        InterfaceC0706a1 interfaceC0706a1 = (InterfaceC0706a1) interfaceC0717e0.getValue();
        return interfaceC0706a1 == null ? c2852c.f9733c : interfaceC0706a1;
    }
}
