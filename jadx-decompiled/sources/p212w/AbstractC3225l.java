package p212w;

import java.util.HashMap;
import p035H.C0713d;
import p035H.C0741q;
import p035H.C0752v0;
import p035H.InterfaceC0740p0;
import p045J0.EnumC0914j;
import p087T.AbstractC1365m;
import p087T.C1353a;
import p087T.C1356d;
import p087T.InterfaceC1364l;
import p106Y2.AbstractC1489d;
import p177o0.AbstractC2623F;
import p177o0.AbstractC2624G;
import p177o0.InterfaceC2657w;
import p177o0.InterfaceC2658x;
import p186q0.C2769e;
import p186q0.C2771f;
import p186q0.C2781k;
import p186q0.InterfaceC2773g;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: w.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3225l {

    /* JADX INFO: renamed from: a */
    public static final HashMap f10953a;

    /* JADX INFO: renamed from: b */
    public static final C3224k f10954b;

    static {
        m5828c(true);
        f10953a = m5828c(false);
        f10954b = C3224k.f10950b;
    }

    /* JADX INFO: renamed from: a */
    public static final void m5826a(InterfaceC1364l interfaceC1364l, C0741q c0741q, int i4) {
        int i5;
        c0741q.m1447T(-211209833);
        if ((i4 & 6) == 0) {
            i5 = (c0741q.m1465g(interfaceC1364l) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i5 & 3) == 2 && c0741q.m1429A()) {
            c0741q.m1442O();
        } else {
            int i6 = c0741q.f2999P;
            InterfaceC1364l interfaceC1364lM2429b = AbstractC1365m.m2429b(c0741q, interfaceC1364l);
            InterfaceC0740p0 interfaceC0740p0M1472n = c0741q.m1472n();
            InterfaceC2773g.f9532h.getClass();
            C2781k c2781k = C2771f.f9527b;
            c0741q.m1449V();
            if (c0741q.f2998O) {
                c0741q.m1471m(c2781k);
            } else {
                c0741q.m1463e0();
            }
            C0713d.m1376N(c0741q, f10954b, C2771f.f9530e);
            C0713d.m1376N(c0741q, interfaceC0740p0M1472n, C2771f.f9529d);
            C0713d.m1376N(c0741q, interfaceC1364lM2429b, C2771f.f9528c);
            C2769e c2769e = C2771f.f9531f;
            if (c0741q.f2998O || !AbstractC3284h.m5894a(c0741q.m1438J(), Integer.valueOf(i6))) {
                AbstractC1489d.m2670t(i6, c0741q, i6, c2769e);
            }
            c0741q.m1476r(true);
        }
        C0752v0 c0752v0M1478t = c0741q.m1478t();
        if (c0752v0M1478t != null) {
            c0752v0M1478t.f3053d = new C3222i(i4, 0, interfaceC1364l);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m5827b(AbstractC2623F abstractC2623F, AbstractC2624G abstractC2624G, InterfaceC2657w interfaceC2657w, EnumC0914j enumC0914j, int i4, int i5, C1356d c1356d) {
        C1356d c1356d2;
        Object objMo5088f = interfaceC2657w.mo5088f();
        C3221h c3221h = objMo5088f instanceof C3221h ? (C3221h) objMo5088f : null;
        AbstractC2623F.m5077e(abstractC2623F, abstractC2624G, ((c3221h == null || (c1356d2 = c3221h.f10942v) == null) ? c1356d : c1356d2).m2412a(AbstractC3457a.m6040e(abstractC2624G.f8985i, abstractC2624G.f8986j), AbstractC3457a.m6040e(i4, i5), enumC0914j));
    }

    /* JADX INFO: renamed from: c */
    public static final HashMap m5828c(boolean z4) {
        HashMap map = new HashMap(9);
        m5829d(map, z4, C1353a.f4877i);
        m5829d(map, z4, C1353a.f4878j);
        m5829d(map, z4, C1353a.f4879k);
        m5829d(map, z4, C1353a.f4880l);
        m5829d(map, z4, C1353a.f4881m);
        m5829d(map, z4, C1353a.f4882n);
        m5829d(map, z4, C1353a.f4883o);
        m5829d(map, z4, C1353a.f4884p);
        m5829d(map, z4, C1353a.f4885q);
        return map;
    }

    /* JADX INFO: renamed from: d */
    public static final void m5829d(HashMap map, boolean z4, C1356d c1356d) {
        map.put(c1356d, new C3228o(c1356d, z4));
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC2658x m5830e(C1356d c1356d) {
        InterfaceC2658x interfaceC2658x = (InterfaceC2658x) f10953a.get(c1356d);
        return interfaceC2658x == null ? new C3228o(c1356d, false) : interfaceC2658x;
    }
}
