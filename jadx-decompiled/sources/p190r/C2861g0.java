package p190r;

import p008B2.C0039g;
import p035H.AbstractC0689S0;
import p035H.AbstractC0707b;
import p035H.C0653A;
import p035H.C0665G;
import p035H.C0671J;
import p035H.C0684P0;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0716e;
import p035H.C0721g;
import p035H.C0728j0;
import p035H.C0732l0;
import p035H.C0733m;
import p035H.C0741q;
import p035H.C0752v0;
import p035H.C0755x;
import p053K3.C0983c;
import p079R.AbstractC1298p;
import p079R.C1301s;
import p110Z2.C1522a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: r.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2861g0 {

    /* JADX INFO: renamed from: a */
    public final C1522a f9781a;

    /* JADX INFO: renamed from: b */
    public final C2861g0 f9782b;

    /* JADX INFO: renamed from: c */
    public final String f9783c;

    /* JADX INFO: renamed from: d */
    public final C0732l0 f9784d;

    /* JADX INFO: renamed from: e */
    public final C0732l0 f9785e;

    /* JADX INFO: renamed from: f */
    public final C0728j0 f9786f;

    /* JADX INFO: renamed from: g */
    public final C0728j0 f9787g;

    /* JADX INFO: renamed from: h */
    public final C0732l0 f9788h;

    /* JADX INFO: renamed from: i */
    public final C1301s f9789i;

    /* JADX INFO: renamed from: j */
    public final C1301s f9790j;

    /* JADX INFO: renamed from: k */
    public final C0732l0 f9791k;

    public C2861g0(C1522a c1522a, C2861g0 c2861g0, String str) {
        this.f9781a = c1522a;
        this.f9782b = c2861g0;
        this.f9783c = str;
        Object objM5492b = m5492b();
        C0702Z c0702z = C0702Z.f2914n;
        this.f9784d = C0713d.m1369G(objM5492b, c0702z);
        this.f9785e = C0713d.m1369G(new C2851b0(m5492b(), m5492b()), c0702z);
        int i4 = AbstractC0707b.f2923b;
        this.f9786f = new C0728j0(0L);
        this.f9787g = new C0728j0(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        this.f9788h = C0713d.m1369G(bool, c0702z);
        this.f9789i = new C1301s();
        this.f9790j = new C1301s();
        this.f9791k = C0713d.m1369G(bool, c0702z);
        C0039g c0039g = AbstractC0689S0.f2868a;
        new C0716e(0);
        new C0665G();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008d  */
    /* JADX WARN: Code duplicated, block: B:41:0x009b  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00dd  */
    /* JADX INFO: renamed from: a */
    public final void m5491a(Object obj, C0741q c0741q, int i4) {
        int i5;
        Object objM1438J;
        C0702Z c0702z;
        C0983c c0983c;
        boolean zM1467i;
        Object objM1438J2;
        InterfaceC3204c interfaceC3204c;
        boolean zM1465g;
        Object objM1438J3;
        c0741q.m1447T(-1493585151);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0741q.m1465g(obj) : c0741q.m1467i(obj) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0741q.m1465g(this) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else if (m5496f()) {
            c0741q.m1446S(1823992347);
            c0741q.m1476r(false);
        } else {
            c0741q.m1446S(1822507602);
            m5501k(obj);
            if (AbstractC3284h.m5894a(obj, m5492b())) {
                C0728j0 c0728j0 = this.f9787g;
                if ((((C0684P0) AbstractC1298p.m2321t(c0728j0.f2955j, c0728j0)).f2861c != Long.MIN_VALUE) || ((Boolean) this.f9788h.getValue()).booleanValue()) {
                    c0741q.m1446S(1822738893);
                    objM1438J = c0741q.m1438J();
                    c0702z = C0733m.f2959a;
                    if (objM1438J == c0702z) {
                        C0653A c0653a = new C0653A(C0713d.m1403w(c0741q));
                        c0741q.m1457b0(c0653a);
                        objM1438J = c0653a;
                    }
                    c0983c = ((C0653A) objM1438J).f2718i;
                    zM1467i = c0741q.m1467i(c0983c) | ((i5 & 112) == 32);
                    objM1438J2 = c0741q.m1438J();
                    if (zM1467i || objM1438J2 == c0702z) {
                        objM1438J2 = new C0721g(c0983c, 11, this);
                        c0741q.m1457b0(objM1438J2);
                    }
                    interfaceC3204c = (InterfaceC3204c) objM1438J2;
                    zM1465g = c0741q.m1465g(c0983c) | c0741q.m1465g(this);
                    objM1438J3 = c0741q.m1438J();
                    if (zM1465g || objM1438J3 == c0702z) {
                        objM1438J3 = new C0671J(interfaceC3204c);
                        c0741q.m1457b0(objM1438J3);
                    }
                    c0741q.m1476r(false);
                } else {
                    c0741q.m1446S(1823982427);
                    c0741q.m1476r(false);
                }
            } else {
                c0741q.m1446S(1822738893);
                objM1438J = c0741q.m1438J();
                c0702z = C0733m.f2959a;
                if (objM1438J == c0702z) {
                    C0653A c0653a2 = new C0653A(C0713d.m1403w(c0741q));
                    c0741q.m1457b0(c0653a2);
                    objM1438J = c0653a2;
                }
                c0983c = ((C0653A) objM1438J).f2718i;
                zM1467i = c0741q.m1467i(c0983c) | ((i5 & 112) == 32);
                objM1438J2 = c0741q.m1438J();
                if (zM1467i) {
                    objM1438J2 = new C0721g(c0983c, 11, this);
                    c0741q.m1457b0(objM1438J2);
                } else {
                    objM1438J2 = new C0721g(c0983c, 11, this);
                    c0741q.m1457b0(objM1438J2);
                }
                interfaceC3204c = (InterfaceC3204c) objM1438J2;
                zM1465g = c0741q.m1465g(c0983c) | c0741q.m1465g(this);
                objM1438J3 = c0741q.m1438J();
                if (zM1465g) {
                    objM1438J3 = new C0671J(interfaceC3204c);
                    c0741q.m1457b0(objM1438J3);
                } else {
                    objM1438J3 = new C0671J(interfaceC3204c);
                    c0741q.m1457b0(objM1438J3);
                }
                c0741q.m1476r(false);
            }
            c0741q.m1476r(false);
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0755x(i4, 4, this, obj);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m5492b() {
        return ((C0732l0) this.f9781a.f5313k).getValue();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5493c() {
        C1301s c1301s = this.f9789i;
        int size = c1301s.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((C2853c0) c1301s.get(i4)).getClass();
        }
        C1301s c1301s2 = this.f9790j;
        int size2 = c1301s2.size();
        for (int i5 = 0; i5 < size2; i5++) {
            if (((C2861g0) c1301s2.get(i5)).m5493c()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final long m5494d() {
        C2861g0 c2861g0 = this.f9782b;
        if (c2861g0 != null) {
            return c2861g0.m5494d();
        }
        C0728j0 c0728j0 = this.f9786f;
        return ((C0684P0) AbstractC1298p.m2321t(c0728j0.f2955j, c0728j0)).f2861c;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC2849a0 m5495e() {
        return (InterfaceC2849a0) this.f9785e.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m5496f() {
        return ((Boolean) this.f9791k.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: g */
    public final void m5497g(long j4, boolean z4) {
        C1522a c1522a = this.f9781a;
        C0732l0 c0732l0 = (C0732l0) c1522a.f5312j;
        C0728j0 c0728j0 = this.f9787g;
        if (((C0684P0) AbstractC1298p.m2321t(c0728j0.f2955j, c0728j0)).f2861c == Long.MIN_VALUE) {
            c0728j0.m1414g(j4);
            ((C0732l0) c1522a.f5312j).setValue(Boolean.TRUE);
        } else if (!((Boolean) c0732l0.getValue()).booleanValue()) {
            c0732l0.setValue(Boolean.TRUE);
        }
        this.f9788h.setValue(Boolean.FALSE);
        C1301s c1301s = this.f9789i;
        int size = c1301s.size();
        boolean z5 = true;
        for (int i4 = 0; i4 < size; i4++) {
            C2853c0 c2853c0 = (C2853c0) c1301s.get(i4);
            C0732l0 c0732l1 = c2853c0.f9745m;
            C0732l0 c0732l2 = c2853c0.f9745m;
            if (!((Boolean) c0732l1.getValue()).booleanValue()) {
                long jMo5460c = z4 ? c2853c0.m5470b().mo5460c() : j4;
                c2853c0.f9748p.setValue(c2853c0.m5470b().mo5459b(jMo5460c));
                c2853c0.f9749q = c2853c0.m5470b().mo5463f(jMo5460c);
                if (c2853c0.m5470b().m5502g(jMo5460c)) {
                    c0732l2.setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) c0732l2.getValue()).booleanValue()) {
                z5 = false;
            }
        }
        C1301s c1301s2 = this.f9790j;
        int size2 = c1301s2.size();
        for (int i5 = 0; i5 < size2; i5++) {
            C2861g0 c2861g0 = (C2861g0) c1301s2.get(i5);
            if (!AbstractC3284h.m5894a(c2861g0.f9784d.getValue(), c2861g0.m5492b())) {
                c2861g0.m5497g(j4, z4);
            }
            if (!AbstractC3284h.m5894a(c2861g0.f9784d.getValue(), c2861g0.m5492b())) {
                z5 = false;
            }
        }
        if (z5) {
            m5498h();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m5498h() {
        this.f9787g.m1414g(Long.MIN_VALUE);
        Object value = this.f9784d.getValue();
        C1522a c1522a = this.f9781a;
        ((C0732l0) c1522a.f5313k).setValue(value);
        if (this.f9782b == null) {
            this.f9786f.m1414g(0L);
        }
        ((C0732l0) c1522a.f5312j).setValue(Boolean.FALSE);
        C1301s c1301s = this.f9790j;
        int size = c1301s.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((C2861g0) c1301s.get(i4)).m5498h();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m5499i() {
        C1301s c1301s = this.f9789i;
        int size = c1301s.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((C2853c0) c1301s.get(i4)).f9746n.m1411h(-2.0f);
        }
        C1301s c1301s2 = this.f9790j;
        int size2 = c1301s2.size();
        for (int i5 = 0; i5 < size2; i5++) {
            ((C2861g0) c1301s2.get(i5)).m5499i();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m5500j(Object obj, Object obj2) {
        this.f9787g.m1414g(Long.MIN_VALUE);
        C1522a c1522a = this.f9781a;
        ((C0732l0) c1522a.f5312j).setValue(Boolean.FALSE);
        boolean zM5496f = m5496f();
        C0732l0 c0732l0 = this.f9784d;
        if (!zM5496f || !AbstractC3284h.m5894a(m5492b(), obj) || !AbstractC3284h.m5894a(c0732l0.getValue(), obj2)) {
            if (!AbstractC3284h.m5894a(m5492b(), obj)) {
                ((C0732l0) c1522a.f5313k).setValue(obj);
            }
            c0732l0.setValue(obj2);
            this.f9791k.setValue(Boolean.TRUE);
            this.f9785e.setValue(new C2851b0(obj, obj2));
        }
        C1301s c1301s = this.f9790j;
        int size = c1301s.size();
        for (int i4 = 0; i4 < size; i4++) {
            C2861g0 c2861g0 = (C2861g0) c1301s.get(i4);
            AbstractC3284h.m5896c(c2861g0, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (c2861g0.m5496f()) {
                c2861g0.m5500j(c2861g0.m5492b(), c2861g0.f9784d.getValue());
            }
        }
        C1301s c1301s2 = this.f9789i;
        int size2 = c1301s2.size();
        for (int i5 = 0; i5 < size2; i5++) {
            ((C2853c0) c1301s2.get(i5)).m5471c();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m5501k(Object obj) {
        C0732l0 c0732l0 = this.f9784d;
        if (AbstractC3284h.m5894a(c0732l0.getValue(), obj)) {
            return;
        }
        this.f9785e.setValue(new C2851b0(c0732l0.getValue(), obj));
        if (!AbstractC3284h.m5894a(m5492b(), c0732l0.getValue())) {
            ((C0732l0) this.f9781a.f5313k).setValue(c0732l0.getValue());
        }
        c0732l0.setValue(obj);
        C0728j0 c0728j0 = this.f9787g;
        if (((C0684P0) AbstractC1298p.m2321t(c0728j0.f2955j, c0728j0)).f2861c == Long.MIN_VALUE) {
            this.f9788h.setValue(Boolean.TRUE);
        }
        m5499i();
    }

    public final String toString() {
        C1301s c1301s = this.f9789i;
        int size = c1301s.size();
        String str = "Transition animation values: ";
        for (int i4 = 0; i4 < size; i4++) {
            str = str + ((C2853c0) c1301s.get(i4)) + ", ";
        }
        return str;
    }
}
