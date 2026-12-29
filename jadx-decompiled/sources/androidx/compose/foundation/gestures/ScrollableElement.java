package androidx.compose.foundation.gestures;

import p008B2.C0039g;
import p087T.AbstractC1363k;
import p106Y2.AbstractC1489d;
import p158k0.C2403v;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2751P;
import p195s.InterfaceC3035b0;
import p199t.C3102e;
import p199t.C3107g0;
import p199t.C3114k;
import p199t.C3121n0;
import p199t.EnumC3080L;
import p199t.InterfaceC3077I;
import p199t.InterfaceC3100d;
import p207v.C3182g;
import p216w3.AbstractC3284h;
import p222y.C3359d;

/* JADX INFO: loaded from: classes.dex */
final class ScrollableElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final C3359d f5762a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC3035b0 f5763b;

    /* JADX INFO: renamed from: c */
    public final boolean f5764c;

    /* JADX INFO: renamed from: d */
    public final boolean f5765d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC3077I f5766e;

    /* JADX INFO: renamed from: f */
    public final C3182g f5767f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC3100d f5768g;

    public ScrollableElement(InterfaceC3035b0 interfaceC3035b0, InterfaceC3100d interfaceC3100d, InterfaceC3077I interfaceC3077I, C3182g c3182g, C3359d c3359d, boolean z4, boolean z5) {
        this.f5762a = c3359d;
        this.f5763b = interfaceC3035b0;
        this.f5764c = z4;
        this.f5765d = z5;
        this.f5766e = interfaceC3077I;
        this.f5767f = c3182g;
        this.f5768g = interfaceC3100d;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        C3182g c3182g = this.f5767f;
        return new C3107g0(this.f5763b, this.f5768g, this.f5766e, c3182g, this.f5762a, this.f5764c, this.f5765d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) obj;
        return this.f5762a.equals(scrollableElement.f5762a) && this.f5763b.equals(scrollableElement.f5763b) && this.f5764c == scrollableElement.f5764c && this.f5765d == scrollableElement.f5765d && AbstractC3284h.m5894a(this.f5766e, scrollableElement.f5766e) && AbstractC3284h.m5894a(this.f5767f, scrollableElement.f5767f) && AbstractC3284h.m5894a(this.f5768g, scrollableElement.f5768g);
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        boolean z4;
        C2403v c2403v;
        C3107g0 c3107g0 = (C3107g0) abstractC1363k;
        C3121n0 c3121n0 = c3107g0.f10648K;
        boolean z5 = c3107g0.f10656z;
        boolean z6 = this.f5764c;
        boolean z7 = true;
        boolean z8 = false;
        if (z5 != z6) {
            c3107g0.f10649L.f2671i = z6;
            c3107g0.f10646I.f10587v = z6;
            z4 = true;
        } else {
            z4 = false;
        }
        InterfaceC3077I interfaceC3077I = this.f5766e;
        InterfaceC3077I interfaceC3077I2 = interfaceC3077I == null ? c3107g0.f10647J : interfaceC3077I;
        C0039g c0039g = c3107g0.f10645H;
        C3359d c3359d = c3121n0.f10716a;
        C3359d c3359d2 = this.f5762a;
        if (!c3359d.equals(c3359d2)) {
            c3121n0.f10716a = c3359d2;
            z8 = true;
        }
        InterfaceC3035b0 interfaceC3035b0 = this.f5763b;
        c3121n0.f10717b = interfaceC3035b0;
        boolean z9 = c3121n0.f10719d;
        boolean z10 = this.f5765d;
        if (z9 != z10) {
            c3121n0.f10719d = z10;
            z8 = true;
        }
        c3121n0.f10718c = interfaceC3077I2;
        c3121n0.f10720e = c0039g;
        C3114k c3114k = c3107g0.f10650M;
        c3114k.getClass();
        c3114k.f10689w = z10;
        c3114k.f10690x = this.f5768g;
        c3107g0.f10643F = interfaceC3035b0;
        c3107g0.f10644G = interfaceC3077I;
        c3107g0.f10655y = C3102e.f10625m;
        if (c3107g0.f10656z != z6) {
            c3107g0.f10656z = z6;
            if (!z6) {
                c3107g0.m5757I0();
                C2403v c2403v2 = c3107g0.f10642E;
                if (c2403v2 != null) {
                    c3107g0.m5422D0(c2403v2);
                }
                c3107g0.f10642E = null;
            }
            z8 = true;
        }
        C3182g c3182g = c3107g0.f10638A;
        C3182g c3182g2 = this.f5767f;
        if (!AbstractC3284h.m5894a(c3182g, c3182g2)) {
            c3107g0.m5757I0();
            c3107g0.f10638A = c3182g2;
        }
        EnumC3080L enumC3080L = c3107g0.f10654x;
        EnumC3080L enumC3080L2 = EnumC3080L.f10572j;
        if (enumC3080L != enumC3080L2) {
            c3107g0.f10654x = enumC3080L2;
        } else {
            z7 = z8;
        }
        if (z7 && (c2403v = c3107g0.f10642E) != null) {
            c2403v.m4726E0();
        }
        if (z4) {
            c3107g0.f10652O = null;
            c3107g0.f10653P = null;
            AbstractC2739D.m5291o(c3107g0);
        }
    }

    public final int hashCode() {
        int iM2662l = AbstractC1489d.m2662l(AbstractC1489d.m2662l((this.f5763b.hashCode() + ((EnumC3080L.f10572j.hashCode() + (this.f5762a.hashCode() * 31)) * 31)) * 31, 31, this.f5764c), 31, this.f5765d);
        InterfaceC3077I interfaceC3077I = this.f5766e;
        int iHashCode = (iM2662l + (interfaceC3077I != null ? interfaceC3077I.hashCode() : 0)) * 31;
        C3182g c3182g = this.f5767f;
        int iHashCode2 = (iHashCode + (c3182g != null ? c3182g.hashCode() : 0)) * 31;
        InterfaceC3100d interfaceC3100d = this.f5768g;
        return iHashCode2 + (interfaceC3100d != null ? interfaceC3100d.hashCode() : 0);
    }
}
