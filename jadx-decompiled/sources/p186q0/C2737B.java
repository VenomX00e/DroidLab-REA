package p186q0;

import java.util.HashMap;
import java.util.Map;
import p011C0.C0058e;
import p107Z.C1506c;
import p112a0.C1549H;
import p156j3.AbstractC2360w;
import p177o0.AbstractC2624G;
import p177o0.AbstractC2637c;
import p177o0.C2643i;
import p183p2.AbstractC2686a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: q0.B */
/* JADX INFO: loaded from: classes.dex */
public final class C2737B {

    /* JADX INFO: renamed from: a */
    public final AbstractC2624G f9338a;

    /* JADX INFO: renamed from: c */
    public boolean f9340c;

    /* JADX INFO: renamed from: d */
    public boolean f9341d;

    /* JADX INFO: renamed from: e */
    public boolean f9342e;

    /* JADX INFO: renamed from: f */
    public InterfaceC2761a f9343f;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ int f9345h;

    /* JADX INFO: renamed from: b */
    public boolean f9339b = true;

    /* JADX INFO: renamed from: g */
    public final HashMap f9344g = new HashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public C2737B(InterfaceC2761a interfaceC2761a, int i4) {
        this.f9345h = i4;
        this.f9338a = (AbstractC2624G) interfaceC2761a;
    }

    /* JADX WARN: Type inference failed for: r10v4, types: [v3.e, w3.f] */
    /* JADX WARN: Type inference failed for: r9v4, types: [o0.G, q0.a] */
    /* JADX INFO: renamed from: a */
    public static final void m5267a(C2737B c2737b, C2643i c2643i, int i4, AbstractC2760Z abstractC2760Z) {
        HashMap map = c2737b.f9344g;
        float f = i4;
        long jM5193e = AbstractC2686a.m5193e(f, f);
        while (true) {
            switch (c2737b.f9345h) {
                case 0:
                    C1549H c1549h = AbstractC2760Z.f9476L;
                    jM5193e = abstractC2760Z.m5387Y0(jM5193e);
                    break;
                default:
                    AbstractC2748M abstractC2748MMo5367E0 = abstractC2760Z.mo5367E0();
                    AbstractC3284h.m5895b(abstractC2748MMo5367E0);
                    long j4 = abstractC2748MMo5367E0.f9433t;
                    jM5193e = C1506c.m2726h(AbstractC2686a.m5193e((int) (j4 >> 32), (int) (j4 & 4294967295L)), jM5193e);
                    break;
            }
            abstractC2760Z = abstractC2760Z.f9493u;
            AbstractC3284h.m5895b(abstractC2760Z);
            if (abstractC2760Z.equals(c2737b.f9338a.mo5309i())) {
                int iRound = Math.round(c2643i instanceof C2643i ? C1506c.m2723e(jM5193e) : C1506c.m2722d(jM5193e));
                if (map.containsKey(c2643i)) {
                    int iIntValue = ((Number) AbstractC2360w.m4610i(map, c2643i)).intValue();
                    C2643i c2643i2 = AbstractC2637c.f9008a;
                    iRound = ((Number) c2643i.f9016a.mo63f(Integer.valueOf(iIntValue), Integer.valueOf(iRound))).intValue();
                }
                map.put(c2643i, Integer.valueOf(iRound));
                return;
            }
            if (c2737b.m5268b(abstractC2760Z).containsKey(c2643i)) {
                float fM5269c = c2737b.m5269c(abstractC2760Z, c2643i);
                jM5193e = AbstractC2686a.m5193e(fM5269c, fM5269c);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final Map m5268b(AbstractC2760Z abstractC2760Z) {
        switch (this.f9345h) {
            case 0:
                return abstractC2760Z.mo5337j0().mo5112b();
            default:
                AbstractC2748M abstractC2748MMo5367E0 = abstractC2760Z.mo5367E0();
                AbstractC3284h.m5895b(abstractC2748MMo5367E0);
                return abstractC2748MMo5367E0.mo5337j0().mo5112b();
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m5269c(AbstractC2760Z abstractC2760Z, C2643i c2643i) {
        switch (this.f9345h) {
            case 0:
                return abstractC2760Z.m5332c0(c2643i);
            default:
                AbstractC2748M abstractC2748MMo5367E0 = abstractC2760Z.mo5367E0();
                AbstractC3284h.m5895b(abstractC2748MMo5367E0);
                return abstractC2748MMo5367E0.m5332c0(c2643i);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m5270d() {
        return this.f9340c || this.f9341d || this.f9342e;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m5271e() {
        m5274h();
        return this.f9343f != null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [o0.G, q0.a] */
    /* JADX INFO: renamed from: f */
    public final void m5272f() {
        this.f9339b = true;
        ?? r4 = this.f9338a;
        InterfaceC2761a interfaceC2761aMo5310l = r4.mo5310l();
        if (interfaceC2761aMo5310l == null) {
            return;
        }
        if (this.f9340c) {
            interfaceC2761aMo5310l.requestLayout();
        }
        if (this.f9341d) {
            r4.mo5301M();
        }
        if (this.f9342e) {
            r4.requestLayout();
        }
        interfaceC2761aMo5310l.mo5303b().m5272f();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [o0.G, q0.a] */
    /* JADX INFO: renamed from: g */
    public final void m5273g() {
        HashMap map = this.f9344g;
        map.clear();
        C0058e c0058e = new C0058e(16, this);
        ?? r4 = this.f9338a;
        r4.mo5313x(c0058e);
        map.putAll(m5268b(r4.mo5309i()));
        this.f9339b = false;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [o0.G, q0.a] */
    /* JADX WARN: Type inference failed for: r1v1, types: [q0.a] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX INFO: renamed from: h */
    public final void m5274h() {
        InterfaceC2761a interfaceC2761a;
        C2737B c2737bMo5303b;
        C2737B c2737bMo5303b2;
        boolean zM5270d = m5270d();
        ?? r4 = this.f9338a;
        ?? r5 = r4;
        if (!zM5270d) {
            InterfaceC2761a interfaceC2761aMo5310l = r4.mo5310l();
            if (interfaceC2761aMo5310l == null) {
                return;
            }
            InterfaceC2761a interfaceC2761a2 = interfaceC2761aMo5310l.mo5303b().f9343f;
            if (interfaceC2761a2 == null) {
                interfaceC2761a = this.f9343f;
                if (interfaceC2761a != null) {
                    return;
                } else {
                    return;
                }
            }
            boolean zM5270d2 = interfaceC2761a2.mo5303b().m5270d();
            r5 = interfaceC2761a2;
            if (!zM5270d2) {
                interfaceC2761a = this.f9343f;
                if (interfaceC2761a != null || interfaceC2761a.mo5303b().m5270d()) {
                    return;
                }
                InterfaceC2761a interfaceC2761aMo5310l2 = interfaceC2761a.mo5310l();
                if (interfaceC2761aMo5310l2 != null && (c2737bMo5303b2 = interfaceC2761aMo5310l2.mo5303b()) != null) {
                    c2737bMo5303b2.m5274h();
                }
                InterfaceC2761a interfaceC2761aMo5310l3 = interfaceC2761a.mo5310l();
                r5 = (interfaceC2761aMo5310l3 == null || (c2737bMo5303b = interfaceC2761aMo5310l3.mo5303b()) == null) ? 0 : c2737bMo5303b.f9343f;
            }
        }
        this.f9343f = r5;
    }
}
