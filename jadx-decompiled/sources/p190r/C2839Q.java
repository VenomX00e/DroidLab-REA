package p190r;

import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: r.Q */
/* JADX INFO: loaded from: classes.dex */
public final class C2839Q implements InterfaceC2870l {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2870l f9680a;

    /* JADX INFO: renamed from: b */
    public final long f9681b;

    public C2839Q(InterfaceC2890z interfaceC2890z, long j4) {
        this.f9680a = interfaceC2890z;
        this.f9681b = j4;
    }

    @Override // p190r.InterfaceC2870l
    /* JADX INFO: renamed from: a */
    public final InterfaceC2875n0 mo5451a(C2871l0 c2871l0) {
        return new C2840S(this.f9680a.mo5451a(c2871l0), this.f9681b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2839Q)) {
            return false;
        }
        C2839Q c2839q = (C2839Q) obj;
        return c2839q.f9681b == this.f9681b && AbstractC3284h.m5894a(c2839q.f9680a, this.f9680a);
    }

    public final int hashCode() {
        return Long.hashCode(this.f9681b) + (this.f9680a.hashCode() * 31);
    }
}
