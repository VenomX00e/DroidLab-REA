package p035H;

import p079R.AbstractC1278A;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H.O0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0682O0 extends AbstractC1278A {

    /* JADX INFO: renamed from: c */
    public int f2859c;

    public C0682O0(int i4) {
        this.f2859c = i4;
    }

    @Override // p079R.AbstractC1278A
    /* JADX INFO: renamed from: a */
    public final void mo1286a(AbstractC1278A abstractC1278A) {
        AbstractC3284h.m5896c(abstractC1278A, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f2859c = ((C0682O0) abstractC1278A).f2859c;
    }

    @Override // p079R.AbstractC1278A
    /* JADX INFO: renamed from: b */
    public final AbstractC1278A mo1287b() {
        return new C0682O0(this.f2859c);
    }
}
