package p190r;

import p106Y2.AbstractC1489d;
import p158k0.C2396o;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: r.P */
/* JADX INFO: loaded from: classes.dex */
public final class C2838P implements InterfaceC2890z {

    /* JADX INFO: renamed from: a */
    public final float f9678a;

    /* JADX INFO: renamed from: b */
    public final Object f9679b;

    public C2838P(float f, Object obj) {
        this.f9678a = f;
        this.f9679b = obj;
    }

    @Override // p190r.InterfaceC2870l
    /* JADX INFO: renamed from: a */
    public final InterfaceC2875n0 mo5451a(C2871l0 c2871l0) {
        Object obj = this.f9679b;
        return new C2396o(this.f9678a, obj == null ? null : (AbstractC2882r) c2871l0.f9829a.mo64h(obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2838P)) {
            return false;
        }
        C2838P c2838p = (C2838P) obj;
        c2838p.getClass();
        return c2838p.f9678a == this.f9678a && AbstractC3284h.m5894a(c2838p.f9679b, this.f9679b);
    }

    public final int hashCode() {
        Object obj = this.f9679b;
        return Float.hashCode(this.f9678a) + AbstractC1489d.m2658h(1.0f, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }
}
