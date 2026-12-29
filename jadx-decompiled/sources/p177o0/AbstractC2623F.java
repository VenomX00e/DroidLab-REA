package p177o0;

import p045J0.C0911g;
import p045J0.EnumC0914j;
import p183p2.AbstractC2686a;
import p186q0.InterfaceC2752Q;
import p211v3.InterfaceC3204c;

/* JADX INFO: renamed from: o0.F */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2623F {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m5075a(AbstractC2623F abstractC2623F, AbstractC2624G abstractC2624G) {
        abstractC2623F.getClass();
        if (abstractC2624G instanceof InterfaceC2752Q) {
            ((InterfaceC2752Q) abstractC2624G).mo5300H();
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m5076d(AbstractC2623F abstractC2623F, AbstractC2624G abstractC2624G, int i4, int i5) {
        abstractC2623F.getClass();
        long jM5192d = AbstractC2686a.m5192d(i4, i5);
        m5075a(abstractC2623F, abstractC2624G);
        abstractC2624G.mo5085T(C0911g.m1716c(jM5192d, abstractC2624G.f8989m), 0.0f, null);
    }

    /* JADX INFO: renamed from: e */
    public static void m5077e(AbstractC2623F abstractC2623F, AbstractC2624G abstractC2624G, long j4) {
        abstractC2623F.getClass();
        m5075a(abstractC2623F, abstractC2624G);
        abstractC2624G.mo5085T(C0911g.m1716c(j4, abstractC2624G.f8989m), 0.0f, null);
    }

    /* JADX INFO: renamed from: f */
    public static void m5078f(AbstractC2623F abstractC2623F, AbstractC2624G abstractC2624G, int i4, int i5) {
        long jM5192d = AbstractC2686a.m5192d(i4, i5);
        if (abstractC2623F.mo5081b() == EnumC0914j.f3546i || abstractC2623F.mo5082c() == 0) {
            m5075a(abstractC2623F, abstractC2624G);
            abstractC2624G.mo5085T(C0911g.m1716c(jM5192d, abstractC2624G.f8989m), 0.0f, null);
        } else {
            long jM5192d2 = AbstractC2686a.m5192d((abstractC2623F.mo5082c() - abstractC2624G.f8985i) - ((int) (jM5192d >> 32)), (int) (jM5192d & 4294967295L));
            m5075a(abstractC2623F, abstractC2624G);
            abstractC2624G.mo5085T(C0911g.m1716c(jM5192d2, abstractC2624G.f8989m), 0.0f, null);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m5079g(AbstractC2623F abstractC2623F, AbstractC2624G abstractC2624G, int i4, int i5) {
        int i6 = AbstractC2626I.f8994b;
        C2625H c2625h = C2625H.f8990k;
        long jM5192d = AbstractC2686a.m5192d(i4, i5);
        if (abstractC2623F.mo5081b() == EnumC0914j.f3546i || abstractC2623F.mo5082c() == 0) {
            m5075a(abstractC2623F, abstractC2624G);
            abstractC2624G.mo5085T(C0911g.m1716c(jM5192d, abstractC2624G.f8989m), 0.0f, c2625h);
        } else {
            long jM5192d2 = AbstractC2686a.m5192d((abstractC2623F.mo5082c() - abstractC2624G.f8985i) - ((int) (jM5192d >> 32)), (int) (jM5192d & 4294967295L));
            m5075a(abstractC2623F, abstractC2624G);
            abstractC2624G.mo5085T(C0911g.m1716c(jM5192d2, abstractC2624G.f8989m), 0.0f, c2625h);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m5080h(AbstractC2623F abstractC2623F, AbstractC2624G abstractC2624G, int i4, int i5, InterfaceC3204c interfaceC3204c, int i6) {
        if ((i6 & 8) != 0) {
            int i7 = AbstractC2626I.f8994b;
            interfaceC3204c = C2625H.f8990k;
        }
        abstractC2623F.getClass();
        long jM5192d = AbstractC2686a.m5192d(i4, i5);
        m5075a(abstractC2623F, abstractC2624G);
        abstractC2624G.mo5085T(C0911g.m1716c(jM5192d, abstractC2624G.f8989m), 0.0f, interfaceC3204c);
    }

    /* JADX INFO: renamed from: b */
    public abstract EnumC0914j mo5081b();

    /* JADX INFO: renamed from: c */
    public abstract int mo5082c();
}
