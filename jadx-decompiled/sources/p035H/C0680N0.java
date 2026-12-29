package p035H;

import p079R.AbstractC1278A;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H.N0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0680N0 extends AbstractC1278A {

    /* JADX INFO: renamed from: c */
    public float f2853c;

    public C0680N0(float f) {
        this.f2853c = f;
    }

    @Override // p079R.AbstractC1278A
    /* JADX INFO: renamed from: a */
    public final void mo1286a(AbstractC1278A abstractC1278A) {
        AbstractC3284h.m5896c(abstractC1278A, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f2853c = ((C0680N0) abstractC1278A).f2853c;
    }

    @Override // p079R.AbstractC1278A
    /* JADX INFO: renamed from: b */
    public final AbstractC1278A mo1287b() {
        return new C0680N0(this.f2853c);
    }
}
