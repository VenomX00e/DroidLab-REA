package androidx.compose.foundation;

import p087T.AbstractC1363k;
import p106Y2.AbstractC1489d;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2751P;
import p195s.C3007A;
import p195s.C3011E;
import p195s.C3015I;
import p195s.C3055v;
import p195s.C3059z;
import p207v.C3182g;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
final class ClickableElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final C3182g f5754a;

    /* JADX INFO: renamed from: b */
    public final C3007A f5755b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC3202a f5756c;

    public ClickableElement(C3182g c3182g, C3007A c3007a, InterfaceC3202a interfaceC3202a) {
        this.f5754a = c3182g;
        this.f5755b = c3007a;
        this.f5756c = interfaceC3202a;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        return new C3055v(this.f5754a, this.f5755b, this.f5756c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClickableElement.class != obj.getClass()) {
            return false;
        }
        ClickableElement clickableElement = (ClickableElement) obj;
        return AbstractC3284h.m5894a(this.f5754a, clickableElement.f5754a) && AbstractC3284h.m5894a(this.f5755b, clickableElement.f5755b) && this.f5756c == clickableElement.f5756c;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005b  */
    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        boolean z4;
        boolean z5;
        C3059z c3059z;
        C3055v c3055v = (C3055v) abstractC1363k;
        C3011E c3011e = c3055v.f10486B;
        C3015I c3015i = c3055v.f10487C;
        C3182g c3182g = c3055v.f10493I;
        C3182g c3182g2 = this.f5754a;
        boolean z6 = false;
        if (AbstractC3284h.m5894a(c3182g, c3182g2)) {
            z4 = false;
        } else {
            c3055v.m5744F0();
            c3055v.f10493I = c3182g2;
            c3055v.f10496x = c3182g2;
            z4 = true;
        }
        C3007A c3007a = c3055v.f10497y;
        C3007A c3007a2 = this.f5755b;
        if (!AbstractC3284h.m5894a(c3007a, c3007a2)) {
            c3055v.f10497y = c3007a2;
            z4 = true;
        }
        if (!c3055v.f10498z) {
            c3055v.m5421C0(c3011e);
            c3055v.m5421C0(c3015i);
            AbstractC2739D.m5291o(c3055v);
            c3055v.f10498z = true;
        }
        c3055v.f10485A = this.f5756c;
        boolean z7 = c3055v.f10494J;
        C3182g c3182g3 = c3055v.f10493I;
        if (z7 != (c3182g3 == null && c3055v.f10497y != null)) {
            if (c3182g3 == null && c3055v.f10497y != null) {
                z6 = true;
            }
            c3055v.f10494J = z6;
            z5 = (z6 || c3055v.f10489E != null) ? z4 : true;
        }
        if (z5 && ((c3059z = c3055v.f10489E) != null || !c3055v.f10494J)) {
            if (c3059z != null) {
                c3055v.m5422D0(c3059z);
            }
            c3055v.f10489E = null;
            c3055v.m5745G0();
        }
        c3015i.m5723F0(c3055v.f10496x);
    }

    public final int hashCode() {
        C3182g c3182g = this.f5754a;
        return this.f5756c.hashCode() + AbstractC1489d.m2662l((((c3182g != null ? c3182g.hashCode() : 0) * 31) + (this.f5755b != null ? -1 : 0)) * 31, 29791, true);
    }
}
