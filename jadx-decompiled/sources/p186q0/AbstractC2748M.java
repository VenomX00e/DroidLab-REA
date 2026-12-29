package p186q0;

import java.util.LinkedHashMap;
import p045J0.C0911g;
import p045J0.EnumC0914j;
import p152i3.C2246m;
import p177o0.C2656v;
import p177o0.InterfaceC2644j;
import p177o0.InterfaceC2657w;
import p177o0.InterfaceC2659y;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: q0.M */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2748M extends AbstractC2747L implements InterfaceC2657w {

    /* JADX INFO: renamed from: s */
    public final AbstractC2760Z f9432s;

    /* JADX INFO: renamed from: u */
    public LinkedHashMap f9434u;

    /* JADX INFO: renamed from: w */
    public InterfaceC2659y f9436w;

    /* JADX INFO: renamed from: t */
    public long f9433t = 0;

    /* JADX INFO: renamed from: v */
    public final C2656v f9435v = new C2656v(this);

    /* JADX INFO: renamed from: x */
    public final LinkedHashMap f9437x = new LinkedHashMap();

    public AbstractC2748M(AbstractC2760Z abstractC2760Z) {
        this.f9432s = abstractC2760Z;
    }

    /* JADX INFO: renamed from: u0 */
    public static final void m5341u0(AbstractC2748M abstractC2748M, InterfaceC2659y interfaceC2659y) {
        C2246m c2246m;
        LinkedHashMap linkedHashMap;
        if (interfaceC2659y != null) {
            abstractC2748M.m5086W(AbstractC3457a.m6040e(interfaceC2659y.getWidth(), interfaceC2659y.getHeight()));
            c2246m = C2246m.f7694a;
        } else {
            c2246m = null;
        }
        if (c2246m == null) {
            abstractC2748M.m5086W(0L);
        }
        if (!AbstractC3284h.m5894a(abstractC2748M.f9436w, interfaceC2659y) && interfaceC2659y != null && ((((linkedHashMap = abstractC2748M.f9434u) != null && !linkedHashMap.isEmpty()) || !interfaceC2659y.mo5112b().isEmpty()) && !AbstractC3284h.m5894a(interfaceC2659y.mo5112b(), abstractC2748M.f9434u))) {
            C2742G c2742g = abstractC2748M.f9432s.f9491s.f9310D.f9418s;
            AbstractC3284h.m5895b(c2742g);
            c2742g.f9371x.m5272f();
            LinkedHashMap linkedHashMap2 = abstractC2748M.f9434u;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                abstractC2748M.f9434u = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(interfaceC2659y.mo5112b());
        }
        abstractC2748M.f9436w = interfaceC2659y;
    }

    @Override // p177o0.AbstractC2624G
    /* JADX INFO: renamed from: T */
    public final void mo5085T(long j4, float f, InterfaceC3204c interfaceC3204c) {
        m5343w0(j4);
        if (this.f9427n) {
            return;
        }
        mo5342v0();
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: a */
    public final float mo1705a() {
        return this.f9432s.mo1705a();
    }

    @Override // p186q0.AbstractC2747L
    /* JADX INFO: renamed from: e0 */
    public final AbstractC2747L mo5333e0() {
        AbstractC2760Z abstractC2760Z = this.f9432s.f9492t;
        if (abstractC2760Z != null) {
            return abstractC2760Z.mo5367E0();
        }
        return null;
    }

    @Override // p177o0.AbstractC2624G, p177o0.InterfaceC2657w
    /* JADX INFO: renamed from: f */
    public final Object mo5088f() {
        return this.f9432s.mo5088f();
    }

    @Override // p186q0.AbstractC2747L
    /* JADX INFO: renamed from: f0 */
    public final InterfaceC2644j mo5334f0() {
        return this.f9435v;
    }

    @Override // p186q0.AbstractC2747L
    /* JADX INFO: renamed from: g0 */
    public final boolean mo5335g0() {
        return this.f9436w != null;
    }

    @Override // p177o0.InterfaceC2660z
    public final EnumC0914j getLayoutDirection() {
        return this.f9432s.f9491s.f9336y;
    }

    @Override // p186q0.AbstractC2747L
    /* JADX INFO: renamed from: i0 */
    public final C2736A mo5336i0() {
        return this.f9432s.f9491s;
    }

    @Override // p186q0.AbstractC2747L
    /* JADX INFO: renamed from: j0 */
    public final InterfaceC2659y mo5337j0() {
        InterfaceC2659y interfaceC2659y = this.f9436w;
        if (interfaceC2659y != null) {
            return interfaceC2659y;
        }
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // p045J0.InterfaceC0906b
    /* JADX INFO: renamed from: k */
    public final float mo1707k() {
        return this.f9432s.mo1707k();
    }

    @Override // p186q0.AbstractC2747L, p177o0.InterfaceC2660z
    /* JADX INFO: renamed from: o */
    public final boolean mo5109o() {
        return true;
    }

    @Override // p186q0.AbstractC2747L
    /* JADX INFO: renamed from: q0 */
    public final AbstractC2747L mo5338q0() {
        AbstractC2760Z abstractC2760Z = this.f9432s.f9493u;
        if (abstractC2760Z != null) {
            return abstractC2760Z.mo5367E0();
        }
        return null;
    }

    @Override // p186q0.AbstractC2747L
    /* JADX INFO: renamed from: r0 */
    public final long mo5339r0() {
        return this.f9433t;
    }

    @Override // p186q0.AbstractC2747L
    /* JADX INFO: renamed from: t0 */
    public final void mo5340t0() {
        mo5085T(this.f9433t, 0.0f, null);
    }

    /* JADX INFO: renamed from: v0 */
    public void mo5342v0() {
        mo5337j0().mo5113c();
    }

    /* JADX INFO: renamed from: w0 */
    public final void m5343w0(long j4) {
        if (!C0911g.m1714a(this.f9433t, j4)) {
            this.f9433t = j4;
            AbstractC2760Z abstractC2760Z = this.f9432s;
            C2742G c2742g = abstractC2760Z.f9491s.f9310D.f9418s;
            if (c2742g != null) {
                c2742g.m5305c0();
            }
            AbstractC2747L.m5329s0(abstractC2760Z);
        }
        if (this.f9428o) {
            return;
        }
        m5331b0(new C2780j0(mo5337j0(), this));
    }

    /* JADX INFO: renamed from: x0 */
    public final long m5344x0(AbstractC2748M abstractC2748M, boolean z4) {
        long jM1716c = 0;
        AbstractC2748M abstractC2748MMo5367E0 = this;
        while (!abstractC2748MMo5367E0.equals(abstractC2748M)) {
            jM1716c = C0911g.m1716c(jM1716c, abstractC2748MMo5367E0.f9433t);
            AbstractC2760Z abstractC2760Z = abstractC2748MMo5367E0.f9432s.f9493u;
            AbstractC3284h.m5895b(abstractC2760Z);
            abstractC2748MMo5367E0 = abstractC2760Z.mo5367E0();
            AbstractC3284h.m5895b(abstractC2748MMo5367E0);
        }
        return jM1716c;
    }
}
