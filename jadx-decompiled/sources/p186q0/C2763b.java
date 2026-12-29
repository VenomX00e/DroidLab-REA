package p186q0;

import androidx.compose.p116ui.semantics.AppendedSemanticsElement;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import p010C.C0051g;
import p011C0.C0058e;
import p035H.C0721g;
import p045J0.C0913i;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p087T.AbstractC1363k;
import p087T.InterfaceC1362j;
import p101X.InterfaceC1445a;
import p101X.InterfaceC1449e;
import p103Y.EnumC1474p;
import p103Y.InterfaceC1460b;
import p103Y.InterfaceC1467i;
import p103Y.InterfaceC1470l;
import p103Y.InterfaceC1473o;
import p152i3.C2246m;
import p152i3.InterfaceC2236c;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2362y;
import p156j3.C2358u;
import p158k0.C2388g;
import p158k0.EnumC2389h;
import p171m3.C2549j;
import p177o0.AbstractC2624G;
import p177o0.AbstractC2639e;
import p177o0.InterfaceC2644j;
import p177o0.InterfaceC2657w;
import p177o0.InterfaceC2659y;
import p181p0.C2674a;
import p181p0.C2675b;
import p181p0.C2676c;
import p181p0.C2678e;
import p181p0.InterfaceC2677d;
import p185q.C2692D;
import p185q.C2722m;
import p185q.C2723n;
import p185q.C2724o;
import p190r.C2847Z;
import p191r0.C2974r;
import p213w0.C3240a;
import p213w0.C3248i;
import p213w0.C3259t;
import p216w3.AbstractC3284h;
import p217x.C3311d;
import p217x.C3319l;
import p222y.C3345A;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: q0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2763b extends AbstractC1363k implements InterfaceC2797t, InterfaceC2783l, InterfaceC2786m0, InterfaceC2782k0, InterfaceC2677d, InterfaceC2778i0, InterfaceC2796s, InterfaceC2785m, InterfaceC1460b, InterfaceC1470l, InterfaceC1473o, InterfaceC2774g0, InterfaceC1445a {

    /* JADX INFO: renamed from: v */
    public InterfaceC1362j f9500v;

    /* JADX INFO: renamed from: w */
    public C2674a f9501w;

    /* JADX INFO: renamed from: x */
    public HashSet f9502x;

    @Override // p186q0.InterfaceC2786m0
    /* JADX INFO: renamed from: C */
    public final void mo136C(C3248i c3248i) {
        InterfaceC1362j interfaceC1362j = this.f9500v;
        AbstractC3284h.m5896c(interfaceC1362j, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) interfaceC1362j;
        C3248i c3248i2 = new C3248i();
        c3248i2.f11032j = appendedSemanticsElement.f5838a;
        appendedSemanticsElement.f5839b.mo64h(c3248i2);
        AbstractC3284h.m5896c(c3248i, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        LinkedHashMap linkedHashMap = c3248i.f11031i;
        if (c3248i2.f11032j) {
            c3248i.f11032j = true;
        }
        if (c3248i2.f11033k) {
            c3248i.f11033k = true;
        }
        for (Map.Entry entry : c3248i2.f11031i.entrySet()) {
            C3259t c3259t = (C3259t) entry.getKey();
            Object value = entry.getValue();
            if (!linkedHashMap.containsKey(c3259t)) {
                linkedHashMap.put(c3259t, value);
            } else if (value instanceof C3240a) {
                Object obj = linkedHashMap.get(c3259t);
                AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                C3240a c3240a = (C3240a) obj;
                String str = c3240a.f10994a;
                if (str == null) {
                    str = ((C3240a) value).f10994a;
                }
                InterfaceC2236c interfaceC2236c = c3240a.f10995b;
                if (interfaceC2236c == null) {
                    interfaceC2236c = ((C3240a) value).f10995b;
                }
                linkedHashMap.put(c3259t, new C3240a(str, interfaceC2236c));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX INFO: renamed from: C0 */
    public final void m5404C0(boolean z4) {
        C2678e c2678e = AbstractC2639e.f9010a;
        if (!this.f4914u) {
            AbstractC2350m.m4566D("initializeModifier called on unattached node");
            throw null;
        }
        InterfaceC1362j interfaceC1362j = this.f9500v;
        if ((this.f4904k & 32) != 0 && (interfaceC1362j instanceof C3319l)) {
            C3319l c3319l = (C3319l) interfaceC1362j;
            C2674a c2674a = this.f9501w;
            if (c2674a != null) {
                c3319l.getClass();
                if (c2674a.mo4640g(c2678e)) {
                    c2674a.f9078a = c3319l;
                    C2676c modifierLocalManager = ((C2974r) AbstractC2739D.m5297u(this)).getModifierLocalManager();
                    modifierLocalManager.f9081b.m1675c(this);
                    modifierLocalManager.f9082c.m1675c(c2678e);
                    modifierLocalManager.m5136a();
                } else {
                    C2674a c2674a2 = new C2674a();
                    c2674a2.f9078a = c3319l;
                    this.f9501w = c2674a2;
                    if (AbstractC2739D.m5280d(this)) {
                        C2676c modifierLocalManager2 = ((C2974r) AbstractC2739D.m5297u(this)).getModifierLocalManager();
                        c3319l.getClass();
                        modifierLocalManager2.f9081b.m1675c(this);
                        modifierLocalManager2.f9082c.m1675c(c2678e);
                        modifierLocalManager2.m5136a();
                    }
                }
            } else {
                C2674a c2674a3 = new C2674a();
                c2674a3.f9078a = c3319l;
                this.f9501w = c2674a3;
                if (AbstractC2739D.m5280d(this)) {
                    C2676c modifierLocalManager3 = ((C2974r) AbstractC2739D.m5297u(this)).getModifierLocalManager();
                    c3319l.getClass();
                    modifierLocalManager3.f9081b.m1675c(this);
                    modifierLocalManager3.f9082c.m1675c(c2678e);
                    modifierLocalManager3.m5136a();
                }
            }
        }
        if ((this.f4904k & 4) != 0 && !z4) {
            AbstractC2739D.m5294r(this, 2).m5375M0();
        }
        if ((this.f4904k & 2) != 0) {
            if (AbstractC2739D.m5280d(this)) {
                AbstractC2760Z abstractC2760Z = this.f4909p;
                AbstractC3284h.m5895b(abstractC2760Z);
                ((C2799v) abstractC2760Z).m5429b1(this);
                InterfaceC2770e0 interfaceC2770e0 = abstractC2760Z.f9490K;
                if (interfaceC2770e0 != null) {
                    interfaceC2770e0.invalidate();
                }
            }
            if (!z4) {
                AbstractC2739D.m5294r(this, 2).m5375M0();
                AbstractC2739D.m5296t(this).m5266z();
            }
        }
        if (interfaceC1362j instanceof C3345A) {
            ((C3345A) interfaceC1362j).f11272a.f11310w.setValue(AbstractC2739D.m5296t(this));
        }
        if ((this.f4904k & 256) != 0 && (interfaceC1362j instanceof C3311d) && AbstractC2739D.m5280d(this)) {
            AbstractC2739D.m5296t(this).m5266z();
        }
        if ((this.f4904k & 8) != 0) {
            ((C2974r) AbstractC2739D.m5297u(this)).m5659A();
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m5405D0() {
        if (!this.f4914u) {
            AbstractC2350m.m4566D("unInitializeModifier called on unattached node");
            throw null;
        }
        InterfaceC1362j interfaceC1362j = this.f9500v;
        if ((this.f4904k & 32) != 0 && (interfaceC1362j instanceof C3319l)) {
            C2676c modifierLocalManager = ((C2974r) AbstractC2739D.m5297u(this)).getModifierLocalManager();
            ((C3319l) interfaceC1362j).getClass();
            C2678e c2678e = AbstractC2639e.f9010a;
            modifierLocalManager.f9083d.m1675c(AbstractC2739D.m5296t(this));
            modifierLocalManager.f9084e.m1675c(c2678e);
            modifierLocalManager.m5136a();
        }
        if ((this.f4904k & 8) != 0) {
            ((C2974r) AbstractC2739D.m5297u(this)).m5659A();
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final void m5406E0() {
        if (this.f4914u) {
            this.f9502x.clear();
            ((C2974r) AbstractC2739D.m5297u(this)).getSnapshotObserver().m5420a(this, C2765c.f9503k, new C0051g(20, this));
        }
    }

    @Override // p103Y.InterfaceC1470l
    /* JADX INFO: renamed from: G */
    public final void mo2596G(InterfaceC1467i interfaceC1467i) {
        AbstractC2350m.m4566D("applyFocusProperties called on wrong node");
        throw null;
    }

    @Override // p186q0.InterfaceC2782k0
    /* JADX INFO: renamed from: P */
    public final boolean mo5407P() {
        AbstractC3284h.m5896c(this.f9500v, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        throw new ClassCastException();
    }

    @Override // p186q0.InterfaceC2796s
    /* JADX INFO: renamed from: Q */
    public final void mo5408Q(InterfaceC2644j interfaceC2644j) {
    }

    @Override // p101X.InterfaceC1445a
    /* JADX INFO: renamed from: a */
    public final InterfaceC0906b mo2543a() {
        return AbstractC2739D.m5296t(this).f9335x;
    }

    @Override // p186q0.InterfaceC2782k0
    /* JADX INFO: renamed from: a0 */
    public final void mo4728a0() {
        AbstractC3284h.m5896c(this.f9500v, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        throw new ClassCastException();
    }

    @Override // p186q0.InterfaceC2783l
    /* JADX INFO: renamed from: b */
    public final void mo138b(C2738C c2738c) {
        InterfaceC1362j interfaceC1362j = this.f9500v;
        AbstractC3284h.m5896c(interfaceC1362j, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        ((InterfaceC1449e) interfaceC1362j).mo2549b(c2738c);
    }

    @Override // p101X.InterfaceC1445a
    /* JADX INFO: renamed from: c */
    public final long mo2544c() {
        return AbstractC3457a.m6027V(AbstractC2739D.m5294r(this, 128).f8987k);
    }

    @Override // p186q0.InterfaceC2782k0
    /* JADX INFO: renamed from: e0 */
    public final void mo4729e0(C2388g c2388g, EnumC2389h enumC2389h, long j4) {
        AbstractC3284h.m5896c(this.f9500v, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        throw new ClassCastException();
    }

    @Override // p181p0.InterfaceC2677d
    /* JADX INFO: renamed from: f */
    public final AbstractC2362y mo5137f() {
        C2674a c2674a = this.f9501w;
        return c2674a != null ? c2674a : C2675b.f9079a;
    }

    @Override // p186q0.InterfaceC2778i0
    /* JADX INFO: renamed from: f0 */
    public final Object mo5409f0(Object obj) {
        InterfaceC1362j interfaceC1362j = this.f9500v;
        AbstractC3284h.m5896c(interfaceC1362j, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        return (C2722m) interfaceC1362j;
    }

    @Override // p186q0.InterfaceC2783l
    /* JADX INFO: renamed from: g0 */
    public final void mo2547g0() {
        AbstractC2739D.m5289m(this);
    }

    @Override // p101X.InterfaceC1445a
    public final EnumC0914j getLayoutDirection() {
        return AbstractC2739D.m5296t(this).f9336y;
    }

    @Override // p103Y.InterfaceC1460b
    /* JADX INFO: renamed from: i0 */
    public final void mo2555i0(EnumC1474p enumC1474p) {
        AbstractC2350m.m4566D("onFocusEvent called on wrong node");
        throw null;
    }

    @Override // p186q0.InterfaceC2782k0
    /* JADX INFO: renamed from: j0 */
    public final boolean mo5410j0() {
        AbstractC3284h.m5896c(this.f9500v, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        throw new ClassCastException();
    }

    @Override // p186q0.InterfaceC2796s
    /* JADX INFO: renamed from: n */
    public final void mo5074n(long j4) {
    }

    @Override // p186q0.InterfaceC2774g0
    /* JADX INFO: renamed from: s */
    public final boolean mo5259s() {
        return this.f4914u;
    }

    public final String toString() {
        return this.f9500v.toString();
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: u0 */
    public final void mo2422u0() {
        m5404C0(true);
    }

    @Override // p186q0.InterfaceC2797t
    /* JADX INFO: renamed from: v */
    public final InterfaceC2659y mo139v(AbstractC2747L abstractC2747L, InterfaceC2657w interfaceC2657w, long j4) {
        InterfaceC1362j interfaceC1362j = this.f9500v;
        AbstractC3284h.m5896c(interfaceC1362j, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        C2723n c2723n = (C2723n) interfaceC1362j;
        AbstractC2624G abstractC2624GMo5123d = interfaceC2657w.mo5123d(j4);
        C2847Z c2847z = c2723n.f9259a;
        C2724o c2724o = c2723n.f9261c;
        long jM6040e = abstractC2747L.mo5109o() ? AbstractC3457a.m6040e(abstractC2624GMo5123d.f8985i, abstractC2624GMo5123d.f8986j) : ((C0913i) c2847z.m5465a(new C0721g(c2724o, 9, c2723n), new C0058e(14, c2724o)).getValue()).f3545a;
        return abstractC2747L.mo5110p0((int) (jM6040e >> 32), (int) (4294967295L & jM6040e), C2358u.f8137i, new C2692D(c2724o, abstractC2624GMo5123d, jM6040e));
    }

    @Override // p087T.AbstractC1363k
    /* JADX INFO: renamed from: v0 */
    public final void mo2423v0() {
        m5405D0();
    }

    @Override // p186q0.InterfaceC2785m
    /* JADX INFO: renamed from: x */
    public final void mo5073x(AbstractC2760Z abstractC2760Z) {
        InterfaceC1362j interfaceC1362j = this.f9500v;
        AbstractC3284h.m5896c(interfaceC1362j, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        C3311d c3311d = (C3311d) interfaceC1362j;
        if (c3311d.f11205a) {
            return;
        }
        c3311d.f11205a = true;
        C2549j c2549j = c3311d.f11206b;
        if (c2549j != null) {
            c2549j.resumeWith(C2246m.f7694a);
        }
        c3311d.f11206b = null;
    }
}
