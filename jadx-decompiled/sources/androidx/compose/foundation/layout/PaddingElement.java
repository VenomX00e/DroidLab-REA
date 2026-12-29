package androidx.compose.foundation.layout;

import p045J0.C0909e;
import p087T.AbstractC1363k;
import p106Y2.AbstractC1489d;
import p186q0.AbstractC2751P;
import p212w.C3236w;

/* JADX INFO: loaded from: classes.dex */
final class PaddingElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final float f5777a;

    /* JADX INFO: renamed from: b */
    public final float f5778b;

    /* JADX INFO: renamed from: c */
    public final float f5779c;

    /* JADX INFO: renamed from: d */
    public final float f5780d;

    public PaddingElement(float f, float f4, float f5, float f6) {
        this.f5777a = f;
        this.f5778b = f4;
        this.f5779c = f5;
        this.f5780d = f6;
        if ((f < 0.0f && !C0909e.m1712a(f, Float.NaN)) || ((f4 < 0.0f && !C0909e.m1712a(f4, Float.NaN)) || ((f5 < 0.0f && !C0909e.m1712a(f5, Float.NaN)) || (f6 < 0.0f && !C0909e.m1712a(f6, Float.NaN))))) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        C3236w c3236w = new C3236w();
        c3236w.f10983v = this.f5777a;
        c3236w.f10984w = this.f5778b;
        c3236w.f10985x = this.f5779c;
        c3236w.f10986y = this.f5780d;
        c3236w.f10987z = true;
        return c3236w;
    }

    public final boolean equals(Object obj) {
        PaddingElement paddingElement = obj instanceof PaddingElement ? (PaddingElement) obj : null;
        return paddingElement != null && C0909e.m1712a(this.f5777a, paddingElement.f5777a) && C0909e.m1712a(this.f5778b, paddingElement.f5778b) && C0909e.m1712a(this.f5779c, paddingElement.f5779c) && C0909e.m1712a(this.f5780d, paddingElement.f5780d);
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        C3236w c3236w = (C3236w) abstractC1363k;
        c3236w.f10983v = this.f5777a;
        c3236w.f10984w = this.f5778b;
        c3236w.f10985x = this.f5779c;
        c3236w.f10986y = this.f5780d;
        c3236w.f10987z = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + AbstractC1489d.m2658h(this.f5780d, AbstractC1489d.m2658h(this.f5779c, AbstractC1489d.m2658h(this.f5778b, Float.hashCode(this.f5777a) * 31, 31), 31), 31);
    }
}
