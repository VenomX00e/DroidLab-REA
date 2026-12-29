package p177o0;

import p010C.C0051g;
import p035H.C0713d;
import p035H.C0733m;
import p035H.C0737o;
import p035H.C0741q;
import p035H.C0752v0;
import p035H.C0755x;
import p035H.InterfaceC0740p0;
import p071P.C1191a;
import p087T.AbstractC1365m;
import p087T.InterfaceC1364l;
import p106Y2.AbstractC1489d;
import p107Z.C1506c;
import p107Z.C1507d;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p156j3.AbstractC2350m;
import p181p0.C2678e;
import p183p2.AbstractC2686a;
import p186q0.AbstractC2748M;
import p186q0.AbstractC2760Z;
import p186q0.C2736A;
import p186q0.C2769e;
import p186q0.C2771f;
import p186q0.C2781k;
import p186q0.InterfaceC2773g;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: o0.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2639e {

    /* JADX INFO: renamed from: a */
    public static final C2678e f9010a = new C2678e();

    /* JADX INFO: renamed from: b */
    public static final C2618A f9011b = new C2618A(4);

    /* JADX INFO: renamed from: a */
    public static final long m5096a(float f, float f4) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i4 = AbstractC2628K.f8997b;
        return jFloatToRawIntBits;
    }

    /* JADX INFO: renamed from: b */
    public static final void m5097b(InterfaceC1364l interfaceC1364l, InterfaceC3206e interfaceC3206e, C0741q c0741q, int i4) {
        int i5;
        c0741q.m1447T(-1298353104);
        if ((i4 & 6) == 0) {
            i5 = (c0741q.m1465g(interfaceC1364l) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0741q.m1467i(interfaceC3206e) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            Object objM1438J = c0741q.m1438J();
            if (objM1438J == C0733m.f2959a) {
                objM1438J = new C2631N(C2618A.f8978j);
                c0741q.m1457b0(objM1438J);
            }
            m5098c((C2631N) objM1438J, interfaceC1364l, interfaceC3206e, c0741q, (i5 << 3) & 1008);
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C0755x(i4, 3, interfaceC1364l, interfaceC3206e);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m5098c(C2631N c2631n, InterfaceC1364l interfaceC1364l, InterfaceC3206e interfaceC3206e, C0741q c0741q, int i4) {
        int i5;
        c0741q.m1447T(-511989831);
        if ((i4 & 6) == 0) {
            i5 = (c0741q.m1467i(c2631n) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0741q.m1465g(interfaceC1364l) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= c0741q.m1467i(interfaceC3206e) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            int i6 = c0741q.f2999P;
            C0737o c0737oM1371I = C0713d.m1371I(c0741q);
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q, interfaceC1364l);
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q.m1472n();
            C2781k c2781k = C2781k.f9546l;
            c0741q.m1449V();
            if (c0741q.f2998O) {
                c0741q.m1471m(c2781k);
            } else {
                c0741q.m1463e0();
            }
            C0713d.m1376N(c0741q, c2631n, c2631n.f9002c);
            C0713d.m1376N(c0741q, c0737oM1371I, c2631n.f9003d);
            C0713d.m1376N(c0741q, interfaceC3206e, c2631n.f9004e);
            InterfaceC2773g.f9532h.getClass();
            C0713d.m1376N(c0741q, interfaceC0740p0M1472n, C2771f.f9529d);
            C0713d.m1376N(c0741q, interfaceC1364lM2429b, C2771f.f9528c);
            C2769e c2769e = C2771f.f9531f;
            if (c0741q.f2998O || !AbstractC3284h.m5894a(c0741q.m1438J(), Integer.valueOf(i6))) {
                AbstractC1489d.m2670t(i6, c0741q, i6, c2769e);
            }
            c0741q.m1476r(true);
            if (c0741q.m1429A()) {
                c0741q.m1446S(-26502501);
                c0741q.m1476r(false);
            } else {
                c0741q.m1446S(-26580342);
                boolean zM1467i = c0741q.m1467i(c2631n);
                Object objM1438J = c0741q.m1438J();
                if (zM1467i || objM1438J == C0733m.f2959a) {
                    objM1438J = new C0051g(17, c2631n);
                    c0741q.m1457b0(objM1438J);
                }
                C0713d.m1386f((InterfaceC3202a) objM1438J, c0741q);
                c0741q.m1476r(false);
            }
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C1191a(i4, 2, c2631n, interfaceC1364l, interfaceC3206e);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final C1507d m5099d(InterfaceC2644j interfaceC2644j) {
        InterfaceC2644j interfaceC2644jMo5107h = interfaceC2644j.mo5107h();
        return interfaceC2644jMo5107h != null ? interfaceC2644jMo5107h.mo5108j(interfaceC2644j, true) : new C1507d(0.0f, 0.0f, (int) (interfaceC2644j.mo5105G() >> 32), (int) (interfaceC2644j.mo5105G() & 4294967295L));
    }

    /* JADX INFO: renamed from: e */
    public static final C1507d m5100e(AbstractC2760Z abstractC2760Z) {
        InterfaceC2644j interfaceC2644jM5101f = m5101f(abstractC2760Z);
        float fMo5105G = (int) (interfaceC2644jM5101f.mo5105G() >> 32);
        float fMo5105G2 = (int) (interfaceC2644jM5101f.mo5105G() & 4294967295L);
        C1507d c1507dMo5108j = m5101f(abstractC2760Z).mo5108j(abstractC2760Z, true);
        float f = c1507dMo5108j.f5256a;
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > fMo5105G) {
            f = fMo5105G;
        }
        float f4 = c1507dMo5108j.f5257b;
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        if (f4 > fMo5105G2) {
            f4 = fMo5105G2;
        }
        float f5 = c1507dMo5108j.f5258c;
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f5 <= fMo5105G) {
            fMo5105G = f5;
        }
        float f6 = c1507dMo5108j.f5259d;
        float f7 = f6 >= 0.0f ? f6 : 0.0f;
        if (f7 <= fMo5105G2) {
            fMo5105G2 = f7;
        }
        if (f == fMo5105G || f4 == fMo5105G2) {
            return C1507d.f5255e;
        }
        long jMo5106e = interfaceC2644jM5101f.mo5106e(AbstractC2686a.m5193e(f, f4));
        long jMo5106e2 = interfaceC2644jM5101f.mo5106e(AbstractC2686a.m5193e(fMo5105G, f4));
        long jMo5106e3 = interfaceC2644jM5101f.mo5106e(AbstractC2686a.m5193e(fMo5105G, fMo5105G2));
        long jMo5106e4 = interfaceC2644jM5101f.mo5106e(AbstractC2686a.m5193e(f, fMo5105G2));
        float fM2722d = C1506c.m2722d(jMo5106e);
        float fM2722d2 = C1506c.m2722d(jMo5106e2);
        float fM2722d3 = C1506c.m2722d(jMo5106e4);
        float fM2722d4 = C1506c.m2722d(jMo5106e3);
        float fMin = Math.min(fM2722d, Math.min(fM2722d2, Math.min(fM2722d3, fM2722d4)));
        float fMax = Math.max(fM2722d, Math.max(fM2722d2, Math.max(fM2722d3, fM2722d4)));
        float fM2723e = C1506c.m2723e(jMo5106e);
        float fM2723e2 = C1506c.m2723e(jMo5106e2);
        float fM2723e3 = C1506c.m2723e(jMo5106e4);
        float fM2723e4 = C1506c.m2723e(jMo5106e3);
        return new C1507d(fMin, Math.min(fM2723e, Math.min(fM2723e2, Math.min(fM2723e3, fM2723e4))), fMax, Math.max(fM2723e, Math.max(fM2723e2, Math.max(fM2723e3, fM2723e4))));
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC2644j m5101f(InterfaceC2644j interfaceC2644j) {
        InterfaceC2644j interfaceC2644j2;
        InterfaceC2644j interfaceC2644jMo5107h = interfaceC2644j.mo5107h();
        while (true) {
            InterfaceC2644j interfaceC2644j3 = interfaceC2644jMo5107h;
            interfaceC2644j2 = interfaceC2644j;
            interfaceC2644j = interfaceC2644j3;
            if (interfaceC2644j == null) {
                break;
            }
            interfaceC2644jMo5107h = interfaceC2644j.mo5107h();
        }
        AbstractC2760Z abstractC2760Z = interfaceC2644j2 instanceof AbstractC2760Z ? (AbstractC2760Z) interfaceC2644j2 : null;
        if (abstractC2760Z == null) {
            return interfaceC2644j2;
        }
        AbstractC2760Z abstractC2760Z2 = abstractC2760Z.f9493u;
        while (true) {
            AbstractC2760Z abstractC2760Z3 = abstractC2760Z2;
            AbstractC2760Z abstractC2760Z4 = abstractC2760Z;
            abstractC2760Z = abstractC2760Z3;
            if (abstractC2760Z == null) {
                return abstractC2760Z4;
            }
            abstractC2760Z2 = abstractC2760Z.f9493u;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final AbstractC2748M m5102g(AbstractC2748M abstractC2748M) {
        C2736A c2736a = abstractC2748M.f9432s.f9491s;
        while (true) {
            C2736A c2736aM5257q = c2736a.m5257q();
            C2736A c2736a2 = null;
            if ((c2736aM5257q != null ? c2736aM5257q.f9322k : null) == null) {
                AbstractC2748M abstractC2748MMo5367E0 = ((AbstractC2760Z) c2736a.f9309C.f3044d).mo5367E0();
                AbstractC3284h.m5895b(abstractC2748MMo5367E0);
                return abstractC2748MMo5367E0;
            }
            C2736A c2736aM5257q2 = c2736a.m5257q();
            if (c2736aM5257q2 != null) {
                c2736a2 = c2736aM5257q2.f9322k;
            }
            AbstractC3284h.m5895b(c2736a2);
            C2736A c2736aM5257q3 = c2736a.m5257q();
            AbstractC3284h.m5895b(c2736aM5257q3);
            c2736a = c2736aM5257q3.f9322k;
            AbstractC3284h.m5895b(c2736a);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final long m5103h(long j4, long j5) {
        float fM2739d = C1509f.m2739d(j4);
        long j6 = AbstractC2628K.f8996a;
        if (j5 == j6) {
            AbstractC2350m.m4566D("ScaleFactor is unspecified");
            throw null;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32)) * fM2739d;
        float fM2737b = C1509f.m2737b(j4);
        if (j5 != j6) {
            return AbstractC1541a.m2831k(fIntBitsToFloat, Float.intBitsToFloat((int) (j5 & 4294967295L)) * fM2737b);
        }
        AbstractC2350m.m4566D("ScaleFactor is unspecified");
        throw null;
    }
}
