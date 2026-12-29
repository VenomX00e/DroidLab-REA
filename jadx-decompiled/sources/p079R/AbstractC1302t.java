package p079R;

import p035H.C0713d;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: R.t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1302t {

    /* JADX INFO: renamed from: a */
    public static final Object f4719a = new Object();

    /* JADX INFO: renamed from: a */
    public static final void m2328a(int i4, int i5) {
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException("index (" + i4 + ") is out of bound of [0, " + i5 + ')');
        }
    }

    /* JADX INFO: renamed from: b */
    public static final int m2329b(int[] iArr, int i4) {
        int length = iArr.length - 1;
        int i5 = 0;
        while (i5 <= length) {
            int i6 = (i5 + length) >>> 1;
            int i7 = iArr[i6];
            if (i4 > i7) {
                i5 = i6 + 1;
            } else {
                if (i4 >= i7) {
                    return i6;
                }
                length = i6 - 1;
            }
        }
        return -(i5 + 1);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC1290h m2330c() {
        return (AbstractC1290h) AbstractC1298p.f4704a.get();
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC1290h m2331d(AbstractC1290h abstractC1290h) {
        if (abstractC1290h instanceof C1281D) {
            C1281D c1281d = (C1281D) abstractC1290h;
            if (c1281d.f4652t == C0713d.m1404x()) {
                c1281d.f4650r = null;
                return abstractC1290h;
            }
        }
        if (abstractC1290h instanceof C1282E) {
            C1282E c1282e = (C1282E) abstractC1290h;
            if (c1282e.f4656h == C0713d.m1404x()) {
                c1282e.f4655g = null;
                return abstractC1290h;
            }
        }
        AbstractC1290h abstractC1290hM2309h = AbstractC1298p.m2309h(abstractC1290h, null, false);
        abstractC1290hM2309h.m2293j();
        return abstractC1290hM2309h;
    }

    /* JADX INFO: renamed from: e */
    public static Object m2332e(InterfaceC3204c interfaceC3204c, InterfaceC3202a interfaceC3202a) {
        AbstractC1290h c1281d;
        if (interfaceC3204c == null) {
            return interfaceC3202a.mo135a();
        }
        AbstractC1290h abstractC1290h = (AbstractC1290h) AbstractC1298p.f4704a.get();
        if (abstractC1290h instanceof C1281D) {
            C1281D c1281d2 = (C1281D) abstractC1290h;
            if (c1281d2.f4652t == C0713d.m1404x()) {
                InterfaceC3204c interfaceC3204c2 = c1281d2.f4650r;
                InterfaceC3204c interfaceC3204c3 = c1281d2.f4651s;
                try {
                    ((C1281D) abstractC1290h).f4650r = AbstractC1298p.m2313l(interfaceC3204c, interfaceC3204c2, true);
                    ((C1281D) abstractC1290h).f4651s = interfaceC3204c3;
                    return interfaceC3202a.mo135a();
                } finally {
                    c1281d2.f4650r = interfaceC3204c2;
                    c1281d2.f4651s = interfaceC3204c3;
                }
            }
        }
        if (abstractC1290h == null || (abstractC1290h instanceof C1286d)) {
            c1281d = new C1281D(abstractC1290h instanceof C1286d ? (C1286d) abstractC1290h : null, interfaceC3204c, null, true, false);
        } else {
            if (interfaceC3204c == null) {
                return interfaceC3202a.mo135a();
            }
            c1281d = abstractC1290h.mo2281t(interfaceC3204c);
        }
        try {
            AbstractC1290h abstractC1290hM2293j = c1281d.m2293j();
            try {
                Object objMo135a = interfaceC3202a.mo135a();
                AbstractC1290h.m2291p(abstractC1290hM2293j);
                c1281d.mo2267c();
                return objMo135a;
            } catch (Throwable th) {
                AbstractC1290h.m2291p(abstractC1290hM2293j);
                throw th;
            }
        } catch (Throwable th2) {
            c1281d.mo2267c();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m2333f(AbstractC1290h abstractC1290h, AbstractC1290h abstractC1290h2, InterfaceC3204c interfaceC3204c) {
        if (abstractC1290h != abstractC1290h2) {
            abstractC1290h2.getClass();
            AbstractC1290h.m2291p(abstractC1290h);
            abstractC1290h2.mo2267c();
        } else if (abstractC1290h instanceof C1281D) {
            ((C1281D) abstractC1290h).f4650r = interfaceC3204c;
        } else if (abstractC1290h instanceof C1282E) {
            ((C1282E) abstractC1290h).f4655g = interfaceC3204c;
        } else {
            throw new IllegalStateException(("Non-transparent snapshot was reused: " + abstractC1290h).toString());
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m2334g() {
        throw new UnsupportedOperationException();
    }
}
