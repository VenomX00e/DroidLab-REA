package p190r;

import p162l.C2501q;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: r.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2869k0 implements InterfaceC2890z {

    /* JADX INFO: renamed from: a */
    public final int f9826a;

    /* JADX INFO: renamed from: b */
    public final int f9827b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2888x f9828c;

    public C2869k0(int i4, int i5, InterfaceC2888x interfaceC2888x) {
        this.f9826a = i4;
        this.f9827b = i5;
        this.f9828c = interfaceC2888x;
    }

    @Override // p190r.InterfaceC2870l
    /* JADX INFO: renamed from: a */
    public final InterfaceC2875n0 mo5451a(C2871l0 c2871l0) {
        return new C2501q(this.f9826a, this.f9827b, this.f9828c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2869k0)) {
            return false;
        }
        C2869k0 c2869k0 = (C2869k0) obj;
        return c2869k0.f9826a == this.f9826a && c2869k0.f9827b == this.f9827b && AbstractC3284h.m5894a(c2869k0.f9828c, this.f9828c);
    }

    public final int hashCode() {
        return ((this.f9828c.hashCode() + (this.f9826a * 31)) * 31) + this.f9827b;
    }
}
