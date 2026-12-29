package p190r;

import java.util.concurrent.CancellationException;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0721g;
import p035H.C0733m;
import p035H.C0741q;
import p079R.C1297o;
import p087T.C1353a;
import p087T.InterfaceC1366n;
import p152i3.C2246m;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p179o3.AbstractC2672i;
import p191r0.C2961k0;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p216w3.C3295s;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: r.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2854d {

    /* JADX INFO: renamed from: a */
    public static final C2874n f9754a = new C2874n(Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: b */
    public static final C2876o f9755b = new C2876o(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: c */
    public static final C2878p f9756c = new C2878p(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: d */
    public static final C2880q f9757d = new C2880q(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: e */
    public static final C2874n f9758e = new C2874n(Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: f */
    public static final C2876o f9759f = new C2876o(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: g */
    public static final C2878p f9760g = new C2878p(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: h */
    public static final C2880q f9761h = new C2880q(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: a */
    public static C2852c m5474a() {
        return new C2852c(Float.valueOf(0.0f), AbstractC2873m0.f9837a, Float.valueOf(0.01f));
    }

    /* JADX INFO: renamed from: b */
    public static C2872m m5475b(float f, float f4) {
        return new C2872m(AbstractC2873m0.f9837a, Float.valueOf(f), new C2874n(f4), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0199  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX INFO: renamed from: c */
    public static final Object m5476c(C2872m c2872m, InterfaceC2862h interfaceC2862h, long j4, InterfaceC3204c interfaceC3204c, AbstractC2666c abstractC2666c) {
        C2841T c2841t;
        C3295s c3295s;
        C2872m c2872m2;
        C2872m c2872m3;
        C3295s c3295s2;
        Object objMo1285g;
        InterfaceC3204c interfaceC3204c2;
        C2868k c2868k;
        C2868k c2868k2;
        Object objMo1285g2;
        InterfaceC2862h interfaceC2862h2 = interfaceC2862h;
        C2961k0 c2961k0 = C2961k0.f10137i;
        if (abstractC2666c instanceof C2841T) {
            c2841t = (C2841T) abstractC2666c;
            int i4 = c2841t.f9689q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2841t.f9689q = i4 - Integer.MIN_VALUE;
            } else {
                c2841t = new C2841T(abstractC2666c);
            }
        } else {
            c2841t = new C2841T(abstractC2666c);
        }
        C2841T c2841t2 = c2841t;
        InterfaceC2547h interfaceC2547h = c2841t2.f9069j;
        Object obj = c2841t2.f9688p;
        int i5 = c2841t2.f9689q;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            Object objMo5459b = interfaceC2862h2.mo5459b(0L);
            AbstractC2882r abstractC2882rMo5463f = interfaceC2862h2.mo5463f(0L);
            c3295s = new C3295s();
            if (j4 == Long.MIN_VALUE) {
                try {
                    AbstractC3284h.m5895b(interfaceC2547h);
                    c2872m2 = c2872m;
                    try {
                        C2843V c2843v = new C2843V(c3295s, objMo5459b, interfaceC2862h2, abstractC2882rMo5463f, c2872m2, m5483j(interfaceC2547h), interfaceC3204c);
                        c3295s2 = c3295s;
                        try {
                            c2841t2.f9684l = c2872m2;
                            c2841t2.f9685m = interfaceC2862h2;
                            c2841t2.f9686n = interfaceC3204c;
                            c2841t2.f9687o = c3295s2;
                            c2841t2.f9689q = 1;
                            if (!interfaceC2862h2.mo5458a()) {
                                C1297o c1297o = new C1297o(c2843v, 2);
                                AbstractC3284h.m5895b(interfaceC2547h);
                                objMo1285g = C0713d.m1364B(interfaceC2547h).mo1285g(c1297o, c2841t2);
                            } else {
                                if (c2841t2.getContext().mo1163s(c2961k0) != null) {
                                    throw new ClassCastException();
                                }
                                objMo1285g = C0713d.m1364B(c2841t2.getContext()).mo1285g(c2843v, c2841t2);
                            }
                            if (objMo1285g != enumC2577a) {
                                c2872m3 = c2872m2;
                                interfaceC3204c2 = interfaceC3204c;
                                c3295s = c3295s2;
                            }
                            return enumC2577a;
                        } catch (CancellationException e2) {
                            e = e2;
                            c2872m3 = c2872m2;
                            c3295s = c3295s2;
                            c2868k = (C2868k) c3295s.f11164i;
                            if (c2868k != null) {
                                c2868k.f9825i.setValue(Boolean.FALSE);
                            }
                            c2868k2 = (C2868k) c3295s.f11164i;
                            if (c2868k2 != null) {
                                c2872m3.f9836n = false;
                            }
                            throw e;
                        }
                    } catch (CancellationException e4) {
                        e = e4;
                        c2872m3 = c2872m2;
                        c2868k = (C2868k) c3295s.f11164i;
                        if (c2868k != null) {
                            c2868k.f9825i.setValue(Boolean.FALSE);
                        }
                        c2868k2 = (C2868k) c3295s.f11164i;
                        if (c2868k2 != null) {
                            c2872m3.f9836n = false;
                        }
                        throw e;
                    }
                } catch (CancellationException e5) {
                    e = e5;
                    c2872m2 = c2872m;
                }
            } else {
                c3295s2 = c3295s;
                try {
                    C2868k c2868k3 = new C2868k(objMo5459b, interfaceC2862h2.mo5461d(), abstractC2882rMo5463f, j4, interfaceC2862h2.mo5462e(), j4, new C2842U(c2872m, 1));
                    AbstractC3284h.m5895b(interfaceC2547h);
                    m5482i(c2868k3, j4, m5483j(interfaceC2547h), interfaceC2862h2, c2872m, interfaceC3204c);
                    c3295s2.f11164i = c2868k3;
                    c2872m3 = c2872m;
                    interfaceC2862h2 = interfaceC2862h;
                    interfaceC3204c2 = interfaceC3204c;
                    c3295s = c3295s2;
                } catch (CancellationException e6) {
                    e = e6;
                    c2872m3 = c2872m;
                    c3295s = c3295s2;
                    c2868k = (C2868k) c3295s.f11164i;
                    if (c2868k != null) {
                        c2868k.f9825i.setValue(Boolean.FALSE);
                    }
                    c2868k2 = (C2868k) c3295s.f11164i;
                    if (c2868k2 != null && c2868k2.f9823g == c2872m3.f9834l) {
                        c2872m3.f9836n = false;
                    }
                    throw e;
                }
            }
        } else {
            if (i5 != 1 && i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3295s = c2841t2.f9687o;
            interfaceC3204c2 = c2841t2.f9686n;
            interfaceC2862h2 = c2841t2.f9685m;
            c2872m3 = c2841t2.f9684l;
            try {
                AbstractC3457a.m6026U(obj);
            } catch (CancellationException e7) {
                e = e7;
                c2868k = (C2868k) c3295s.f11164i;
                if (c2868k != null) {
                    c2868k.f9825i.setValue(Boolean.FALSE);
                }
                c2868k2 = (C2868k) c3295s.f11164i;
                if (c2868k2 != null) {
                    c2872m3.f9836n = false;
                }
                throw e;
            }
        }
        do {
            InterfaceC2547h interfaceC2547h2 = c2841t2.f9069j;
            Object obj2 = c3295s.f11164i;
            AbstractC3284h.m5895b(obj2);
            if (!((Boolean) ((C2868k) obj2).f9825i.getValue()).booleanValue()) {
                return C2246m.f7694a;
            }
            AbstractC3284h.m5895b(interfaceC2547h2);
            C3295s c3295s3 = c3295s;
            InterfaceC3204c interfaceC3204c3 = interfaceC3204c2;
            InterfaceC2862h interfaceC2862h3 = interfaceC2862h2;
            C2872m c2872m4 = c2872m3;
            try {
                C2844W c2844w = new C2844W(c3295s3, m5483j(interfaceC2547h2), interfaceC2862h3, c2872m4, interfaceC3204c3);
                c3295s = c3295s3;
                interfaceC2862h2 = interfaceC2862h3;
                c2872m3 = c2872m4;
                interfaceC3204c2 = interfaceC3204c3;
                c2841t2.f9684l = c2872m3;
                c2841t2.f9685m = interfaceC2862h2;
                c2841t2.f9686n = interfaceC3204c2;
                c2841t2.f9687o = c3295s;
                c2841t2.f9689q = 2;
                if (!interfaceC2862h2.mo5458a()) {
                    C1297o c1297o2 = new C1297o(c2844w, 2);
                    AbstractC3284h.m5895b(interfaceC2547h2);
                    objMo1285g2 = C0713d.m1364B(interfaceC2547h2).mo1285g(c1297o2, c2841t2);
                } else {
                    if (c2841t2.getContext().mo1163s(c2961k0) != null) {
                        throw new ClassCastException();
                    }
                    objMo1285g2 = C0713d.m1364B(c2841t2.getContext()).mo1285g(c2844w, c2841t2);
                }
            } catch (CancellationException e8) {
                e = e8;
                c3295s = c3295s3;
                c2872m3 = c2872m4;
                c2868k = (C2868k) c3295s.f11164i;
                if (c2868k != null) {
                    c2868k.f9825i.setValue(Boolean.FALSE);
                }
                c2868k2 = (C2868k) c3295s.f11164i;
                if (c2868k2 != null) {
                    c2872m3.f9836n = false;
                }
                throw e;
            }
        } while (objMo1285g2 != enumC2577a);
        return enumC2577a;
    }

    /* JADX INFO: renamed from: d */
    public static Object m5477d(float f, InterfaceC2870l interfaceC2870l, InterfaceC3206e interfaceC3206e, AbstractC2672i abstractC2672i, int i4) {
        if ((i4 & 8) != 0) {
            interfaceC2870l = m5486m(7, null);
        }
        C2871l0 c2871l0 = AbstractC2873m0.f9837a;
        Float f4 = new Float(0.0f);
        Float f5 = new Float(f);
        C2874n c2874n = new C2874n(new Float(0.0f).floatValue());
        Object objM5476c = m5476c(new C2872m(c2871l0, f4, c2874n, 56), new C2845X(interfaceC2870l, c2871l0, f4, f5, c2874n), Long.MIN_VALUE, new C1297o(interfaceC3206e), abstractC2672i);
        C2246m c2246m = C2246m.f7694a;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (objM5476c != enumC2577a) {
            objM5476c = c2246m;
        }
        return objM5476c == enumC2577a ? objM5476c : c2246m;
    }

    /* JADX INFO: renamed from: e */
    public static final Object m5478e(C2872m c2872m, C2887w c2887w, boolean z4, InterfaceC3204c interfaceC3204c, AbstractC2666c abstractC2666c) {
        Object objM5476c = m5476c(c2872m, new C2886v(c2887w, c2872m.f9831i, c2872m.f9832j.getValue(), c2872m.f9833k), z4 ? c2872m.f9834l : Long.MIN_VALUE, interfaceC3204c, abstractC2666c);
        return objM5476c == EnumC2577a.f8847i ? objM5476c : C2246m.f7694a;
    }

    /* JADX INFO: renamed from: f */
    public static final C2827E m5479f(C2831I c2831i, float f, float f4, C2826D c2826d, String str, C0741q c0741q) {
        Float fValueOf = Float.valueOf(f);
        Float fValueOf2 = Float.valueOf(f4);
        C2871l0 c2871l0 = AbstractC2873m0.f9837a;
        Object objM1438J = c0741q.m1438J();
        C0702Z c0702z = C0733m.f2959a;
        if (objM1438J == c0702z) {
            objM1438J = new C2827E(c2831i, fValueOf, fValueOf2, c2826d);
            c0741q.m1457b0(objM1438J);
        }
        C2827E c2827e = (C2827E) objM1438J;
        boolean zM1467i = c0741q.m1467i(c2826d);
        Object objM1438J2 = c0741q.m1438J();
        if (zM1467i || objM1438J2 == c0702z) {
            objM1438J2 = new C2832J(fValueOf, c2827e, fValueOf2, c2826d);
            c0741q.m1457b0(objM1438J2);
        }
        C0713d.m1386f((InterfaceC3202a) objM1438J2, c0741q);
        boolean zM1467i2 = c0741q.m1467i(c2831i);
        Object objM1438J3 = c0741q.m1438J();
        if (zM1467i2 || objM1438J3 == c0702z) {
            objM1438J3 = new C0721g(c2831i, 10, c2827e);
            c0741q.m1457b0(objM1438J3);
        }
        C0713d.m1383c(c2827e, (InterfaceC3204c) objM1438J3, c0741q);
        return c2827e;
    }

    /* JADX INFO: renamed from: g */
    public static final AbstractC2882r m5480g(AbstractC2882r abstractC2882r) {
        AbstractC2882r abstractC2882rMo5513c = abstractC2882r.mo5513c();
        int iMo5512b = abstractC2882rMo5513c.mo5512b();
        for (int i4 = 0; i4 < iMo5512b; i4++) {
            abstractC2882rMo5513c.mo5515e(abstractC2882r.mo5511a(i4), i4);
        }
        return abstractC2882rMo5513c;
    }

    /* JADX INFO: renamed from: h */
    public static C2872m m5481h(C2872m c2872m, float f, int i4) {
        float fFloatValue = (i4 & 1) != 0 ? ((Number) c2872m.f9832j.getValue()).floatValue() : 0.0f;
        if ((i4 & 2) != 0) {
            f = ((C2874n) c2872m.f9833k).f9846a;
        }
        return new C2872m(c2872m.f9831i, Float.valueOf(fFloatValue), new C2874n(f), c2872m.f9834l, c2872m.f9835m, c2872m.f9836n);
    }

    /* JADX INFO: renamed from: i */
    public static final void m5482i(C2868k c2868k, long j4, float f, InterfaceC2862h interfaceC2862h, C2872m c2872m, InterfaceC3204c interfaceC3204c) {
        long jMo5460c = f == 0.0f ? interfaceC2862h.mo5460c() : (long) ((j4 - c2868k.f9819c) / f);
        c2868k.f9823g = j4;
        c2868k.f9821e.setValue(interfaceC2862h.mo5459b(jMo5460c));
        c2868k.f9822f = interfaceC2862h.mo5463f(jMo5460c);
        if (interfaceC2862h.m5502g(jMo5460c)) {
            c2868k.f9824h = c2868k.f9823g;
            c2868k.f9825i.setValue(Boolean.FALSE);
        }
        m5488o(c2868k, c2872m);
        interfaceC3204c.mo64h(c2868k);
    }

    /* JADX INFO: renamed from: j */
    public static final float m5483j(InterfaceC2547h interfaceC2547h) {
        InterfaceC1366n interfaceC1366n = (InterfaceC1366n) interfaceC2547h.mo1163s(C1353a.f4891w);
        float fMo2430t = interfaceC1366n != null ? interfaceC1366n.mo2430t() : 1.0f;
        if (fMo2430t >= 0.0f) {
            return fMo2430t;
        }
        throw new IllegalStateException("negative scale factor");
    }

    /* JADX INFO: renamed from: k */
    public static C2826D m5484k(C2869k0 c2869k0) {
        return new C2826D(c2869k0, 0);
    }

    /* JADX INFO: renamed from: l */
    public static final C2831I m5485l(String str, C0741q c0741q) {
        Object objM1438J = c0741q.m1438J();
        if (objM1438J == C0733m.f2959a) {
            objM1438J = new C2831I();
            c0741q.m1457b0(objM1438J);
        }
        C2831I c2831i = (C2831I) objM1438J;
        c2831i.m5456a(c0741q, 0);
        return c2831i;
    }

    /* JADX INFO: renamed from: m */
    public static C2838P m5486m(int i4, Object obj) {
        float f = (i4 & 2) != 0 ? 1500.0f : 400.0f;
        if ((i4 & 4) != 0) {
            obj = null;
        }
        return new C2838P(f, obj);
    }

    /* JADX INFO: renamed from: n */
    public static C2869k0 m5487n(int i4, int i5, InterfaceC2888x interfaceC2888x) {
        int i6 = (i5 & 2) != 0 ? 0 : 90;
        if ((i5 & 4) != 0) {
            interfaceC2888x = AbstractC2889y.f9876a;
        }
        return new C2869k0(i4, i6, interfaceC2888x);
    }

    /* JADX INFO: renamed from: o */
    public static final void m5488o(C2868k c2868k, C2872m c2872m) {
        c2872m.f9832j.setValue(c2868k.f9821e.getValue());
        AbstractC2882r abstractC2882r = c2872m.f9833k;
        AbstractC2882r abstractC2882r2 = c2868k.f9822f;
        int iMo5512b = abstractC2882r.mo5512b();
        for (int i4 = 0; i4 < iMo5512b; i4++) {
            abstractC2882r.mo5515e(abstractC2882r2.mo5511a(i4), i4);
        }
        c2872m.f9835m = c2868k.f9824h;
        c2872m.f9834l = c2868k.f9823g;
        c2872m.f9836n = ((Boolean) c2868k.f9825i.getValue()).booleanValue();
    }
}
