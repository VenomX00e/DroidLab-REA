package p190r;

import p023E2.C0417j;
import p162l.C2501q;

/* JADX INFO: renamed from: r.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2879p0 implements InterfaceC2875n0 {

    /* JADX INFO: renamed from: i */
    public final C2501q f9852i;

    /* JADX INFO: renamed from: j */
    public final long f9853j;

    /* JADX INFO: renamed from: k */
    public final long f9854k;

    public C2879p0(C2501q c2501q, long j4) {
        this.f9852i = c2501q;
        this.f9853j = ((long) (c2501q.f8669j + c2501q.f8668i)) * 1000000;
        this.f9854k = j4 * 1000000;
    }

    @Override // p190r.InterfaceC2875n0
    /* JADX INFO: renamed from: a */
    public final boolean mo4714a() {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final long m5516b(long j4) {
        long j5 = j4 + this.f9854k;
        if (j5 <= 0) {
            return 0L;
        }
        long j6 = this.f9853j;
        long j7 = j5 / j6;
        return j7 % ((long) 2) == 0 ? j5 - (j7 * j6) : ((j7 + 1) * j6) - j5;
    }

    @Override // p190r.InterfaceC2875n0
    /* JADX INFO: renamed from: c */
    public final AbstractC2882r mo972c(long j4, AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2, AbstractC2882r abstractC2882r3) {
        return ((C0417j) this.f9852i.f8670k).mo972c(m5516b(j4), abstractC2882r, abstractC2882r2, m5517d(j4, abstractC2882r, abstractC2882r3, abstractC2882r2));
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC2882r m5517d(long j4, AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2, AbstractC2882r abstractC2882r3) {
        long j5 = this.f9854k;
        long j6 = j4 + j5;
        long j7 = this.f9853j;
        if (j6 <= j7) {
            return abstractC2882r2;
        }
        return ((C0417j) this.f9852i.f8670k).mo974e(j7 - j5, abstractC2882r, abstractC2882r3, abstractC2882r2);
    }

    @Override // p190r.InterfaceC2875n0
    /* JADX INFO: renamed from: e */
    public final AbstractC2882r mo974e(long j4, AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2, AbstractC2882r abstractC2882r3) {
        return ((C0417j) this.f9852i.f8670k).mo974e(m5516b(j4), abstractC2882r, abstractC2882r2, m5517d(j4, abstractC2882r, abstractC2882r3, abstractC2882r2));
    }

    @Override // p190r.InterfaceC2875n0
    /* JADX INFO: renamed from: g */
    public final long mo975g(AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2, AbstractC2882r abstractC2882r3) {
        return Long.MAX_VALUE;
    }
}
