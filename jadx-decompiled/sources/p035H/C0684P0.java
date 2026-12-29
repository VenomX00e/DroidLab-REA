package p035H;

import p079R.AbstractC1278A;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H.P0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0684P0 extends AbstractC1278A {

    /* JADX INFO: renamed from: c */
    public long f2861c;

    public C0684P0(long j4) {
        this.f2861c = j4;
    }

    @Override // p079R.AbstractC1278A
    /* JADX INFO: renamed from: a */
    public final void mo1286a(AbstractC1278A abstractC1278A) {
        AbstractC3284h.m5896c(abstractC1278A, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.f2861c = ((C0684P0) abstractC1278A).f2861c;
    }

    @Override // p079R.AbstractC1278A
    /* JADX INFO: renamed from: b */
    public final AbstractC1278A mo1287b() {
        return new C0684P0(this.f2861c);
    }
}
