package p190r;

import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: r.S */
/* JADX INFO: loaded from: classes.dex */
public final class C2840S implements InterfaceC2875n0 {

    /* JADX INFO: renamed from: i */
    public final InterfaceC2875n0 f9682i;

    /* JADX INFO: renamed from: j */
    public final long f9683j;

    public C2840S(InterfaceC2875n0 interfaceC2875n0, long j4) {
        this.f9682i = interfaceC2875n0;
        this.f9683j = j4;
    }

    @Override // p190r.InterfaceC2875n0
    /* JADX INFO: renamed from: a */
    public final boolean mo4714a() {
        return this.f9682i.mo4714a();
    }

    @Override // p190r.InterfaceC2875n0
    /* JADX INFO: renamed from: c */
    public final AbstractC2882r mo972c(long j4, AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2, AbstractC2882r abstractC2882r3) {
        long j5 = this.f9683j;
        return j4 < j5 ? abstractC2882r : this.f9682i.mo972c(j4 - j5, abstractC2882r, abstractC2882r2, abstractC2882r3);
    }

    @Override // p190r.InterfaceC2875n0
    /* JADX INFO: renamed from: e */
    public final AbstractC2882r mo974e(long j4, AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2, AbstractC2882r abstractC2882r3) {
        long j5 = this.f9683j;
        return j4 < j5 ? abstractC2882r3 : this.f9682i.mo974e(j4 - j5, abstractC2882r, abstractC2882r2, abstractC2882r3);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2840S)) {
            return false;
        }
        C2840S c2840s = (C2840S) obj;
        return c2840s.f9683j == this.f9683j && AbstractC3284h.m5894a(c2840s.f9682i, this.f9682i);
    }

    @Override // p190r.InterfaceC2875n0
    /* JADX INFO: renamed from: g */
    public final long mo975g(AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2, AbstractC2882r abstractC2882r3) {
        return this.f9682i.mo975g(abstractC2882r, abstractC2882r2, abstractC2882r3) + this.f9683j;
    }

    public final int hashCode() {
        return Long.hashCode(this.f9683j) + (this.f9682i.hashCode() * 31);
    }
}
