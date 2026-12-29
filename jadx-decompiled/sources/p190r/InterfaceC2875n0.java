package p190r;

/* JADX INFO: renamed from: r.n0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2875n0 {
    /* JADX INFO: renamed from: a */
    boolean mo4714a();

    /* JADX INFO: renamed from: c */
    AbstractC2882r mo972c(long j4, AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2, AbstractC2882r abstractC2882r3);

    /* JADX INFO: renamed from: e */
    AbstractC2882r mo974e(long j4, AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2, AbstractC2882r abstractC2882r3);

    /* JADX INFO: renamed from: g */
    long mo975g(AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2, AbstractC2882r abstractC2882r3);

    /* JADX INFO: renamed from: j */
    default AbstractC2882r mo978j(AbstractC2882r abstractC2882r, AbstractC2882r abstractC2882r2, AbstractC2882r abstractC2882r3) {
        return mo974e(mo975g(abstractC2882r, abstractC2882r2, abstractC2882r3), abstractC2882r, abstractC2882r2, abstractC2882r3);
    }
}
