package androidx.compose.animation;

import p087T.AbstractC1363k;
import p185q.C2694F;
import p185q.C2695G;
import p185q.C2696H;
import p185q.C2733x;
import p186q0.AbstractC2751P;
import p190r.C2847Z;
import p190r.C2861g0;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
final class EnterExitTransitionElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final C2861g0 f5737a;

    /* JADX INFO: renamed from: b */
    public final C2847Z f5738b;

    /* JADX INFO: renamed from: c */
    public final C2847Z f5739c;

    /* JADX INFO: renamed from: d */
    public final C2847Z f5740d;

    /* JADX INFO: renamed from: e */
    public final C2695G f5741e;

    /* JADX INFO: renamed from: f */
    public final C2696H f5742f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC3202a f5743g;

    /* JADX INFO: renamed from: h */
    public final C2733x f5744h;

    public EnterExitTransitionElement(C2861g0 c2861g0, C2847Z c2847z, C2847Z c2847z2, C2847Z c2847z3, C2695G c2695g, C2696H c2696h, InterfaceC3202a interfaceC3202a, C2733x c2733x) {
        this.f5737a = c2861g0;
        this.f5738b = c2847z;
        this.f5739c = c2847z2;
        this.f5740d = c2847z3;
        this.f5741e = c2695g;
        this.f5742f = c2696h;
        this.f5743g = interfaceC3202a;
        this.f5744h = c2733x;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        return new C2694F(this.f5737a, this.f5738b, this.f5739c, this.f5740d, this.f5741e, this.f5742f, this.f5743g, this.f5744h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterExitTransitionElement)) {
            return false;
        }
        EnterExitTransitionElement enterExitTransitionElement = (EnterExitTransitionElement) obj;
        return AbstractC3284h.m5894a(this.f5737a, enterExitTransitionElement.f5737a) && AbstractC3284h.m5894a(this.f5738b, enterExitTransitionElement.f5738b) && AbstractC3284h.m5894a(this.f5739c, enterExitTransitionElement.f5739c) && AbstractC3284h.m5894a(this.f5740d, enterExitTransitionElement.f5740d) && AbstractC3284h.m5894a(this.f5741e, enterExitTransitionElement.f5741e) && AbstractC3284h.m5894a(this.f5742f, enterExitTransitionElement.f5742f) && AbstractC3284h.m5894a(this.f5743g, enterExitTransitionElement.f5743g) && AbstractC3284h.m5894a(this.f5744h, enterExitTransitionElement.f5744h);
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        C2694F c2694f = (C2694F) abstractC1363k;
        c2694f.f9175v = this.f5737a;
        c2694f.f9176w = this.f5738b;
        c2694f.f9177x = this.f5739c;
        c2694f.f9178y = this.f5740d;
        c2694f.f9179z = this.f5741e;
        c2694f.f9168A = this.f5742f;
        c2694f.f9169B = this.f5743g;
        c2694f.f9170C = this.f5744h;
    }

    public final int hashCode() {
        int iHashCode = this.f5737a.hashCode() * 31;
        C2847Z c2847z = this.f5738b;
        int iHashCode2 = (iHashCode + (c2847z == null ? 0 : c2847z.hashCode())) * 31;
        C2847Z c2847z2 = this.f5739c;
        int iHashCode3 = (iHashCode2 + (c2847z2 == null ? 0 : c2847z2.hashCode())) * 31;
        C2847Z c2847z3 = this.f5740d;
        return this.f5744h.hashCode() + ((this.f5743g.hashCode() + ((this.f5742f.f9184a.hashCode() + ((this.f5741e.f9181a.hashCode() + ((iHashCode3 + (c2847z3 != null ? c2847z3.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "EnterExitTransitionElement(transition=" + this.f5737a + ", sizeAnimation=" + this.f5738b + ", offsetAnimation=" + this.f5739c + ", slideAnimation=" + this.f5740d + ", enter=" + this.f5741e + ", exit=" + this.f5742f + ", isEnabled=" + this.f5743g + ", graphicsLayerBlock=" + this.f5744h + ')';
    }
}
