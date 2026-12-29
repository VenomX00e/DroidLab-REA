package p190r;

import p162l.C2501q;

/* JADX INFO: renamed from: r.D */
/* JADX INFO: loaded from: classes.dex */
public final class C2826D implements InterfaceC2870l {

    /* JADX INFO: renamed from: a */
    public final C2869k0 f9633a;

    /* JADX INFO: renamed from: b */
    public final long f9634b;

    public C2826D(C2869k0 c2869k0, long j4) {
        this.f9633a = c2869k0;
        this.f9634b = j4;
    }

    @Override // p190r.InterfaceC2870l
    /* JADX INFO: renamed from: a */
    public final InterfaceC2875n0 mo5451a(C2871l0 c2871l0) {
        C2869k0 c2869k0 = this.f9633a;
        return new C2879p0(new C2501q(c2869k0.f9826a, c2869k0.f9827b, c2869k0.f9828c), this.f9634b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2826D)) {
            return false;
        }
        C2826D c2826d = (C2826D) obj;
        return c2826d.f9633a.equals(this.f9633a) && c2826d.f9634b == this.f9634b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f9634b) + ((AbstractC2864i.m5506d(2) + (this.f9633a.hashCode() * 31)) * 31);
    }
}
