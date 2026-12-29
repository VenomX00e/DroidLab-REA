package androidx.compose.foundation;

import p045J0.C0909e;
import p087T.AbstractC1363k;
import p101X.C1446b;
import p112a0.C1554M;
import p112a0.InterfaceC1552K;
import p186q0.AbstractC2751P;
import p195s.C3053t;
import p216w3.AbstractC3284h;

/* JADX INFO: loaded from: classes.dex */
public final class BorderModifierNodeElement extends AbstractC2751P {

    /* JADX INFO: renamed from: a */
    public final float f5751a;

    /* JADX INFO: renamed from: b */
    public final C1554M f5752b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1552K f5753c;

    public BorderModifierNodeElement(float f, C1554M c1554m, InterfaceC1552K interfaceC1552K) {
        this.f5751a = f;
        this.f5752b = c1554m;
        this.f5753c = interfaceC1552K;
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: e */
    public final AbstractC1363k mo3268e() {
        return new C3053t(this.f5751a, this.f5752b, this.f5753c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderModifierNodeElement)) {
            return false;
        }
        BorderModifierNodeElement borderModifierNodeElement = (BorderModifierNodeElement) obj;
        return C0909e.m1712a(this.f5751a, borderModifierNodeElement.f5751a) && this.f5752b.equals(borderModifierNodeElement.f5752b) && AbstractC3284h.m5894a(this.f5753c, borderModifierNodeElement.f5753c);
    }

    @Override // p186q0.AbstractC2751P
    /* JADX INFO: renamed from: f */
    public final void mo3269f(AbstractC1363k abstractC1363k) {
        C3053t c3053t = (C3053t) abstractC1363k;
        float f = c3053t.f10478y;
        C1446b c1446b = c3053t.f10476B;
        float f4 = this.f5751a;
        if (!C0909e.m1712a(f, f4)) {
            c3053t.f10478y = f4;
            c1446b.m2545C0();
        }
        C1554M c1554m = c3053t.f10479z;
        C1554M c1554m2 = this.f5752b;
        if (!AbstractC3284h.m5894a(c1554m, c1554m2)) {
            c3053t.f10479z = c1554m2;
            c1446b.m2545C0();
        }
        InterfaceC1552K interfaceC1552K = c3053t.f10475A;
        InterfaceC1552K interfaceC1552K2 = this.f5753c;
        if (AbstractC3284h.m5894a(interfaceC1552K, interfaceC1552K2)) {
            return;
        }
        c3053t.f10475A = interfaceC1552K2;
        c1446b.m2545C0();
    }

    public final int hashCode() {
        return this.f5753c.hashCode() + ((this.f5752b.hashCode() + (Float.hashCode(this.f5751a) * 31)) * 31);
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) C0909e.m1713b(this.f5751a)) + ", brush=" + this.f5752b + ", shape=" + this.f5753c + ')';
    }
}
