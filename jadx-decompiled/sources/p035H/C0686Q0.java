package p035H;

import p079R.AbstractC1278A;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: H.Q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0686Q0 extends AbstractC1278A {

    /* JADX INFO: renamed from: c */
    public Object f2864c;

    public C0686Q0(Object obj) {
        this.f2864c = obj;
    }

    @Override // p079R.AbstractC1278A
    /* JADX INFO: renamed from: a */
    public final void mo1286a(AbstractC1278A abstractC1278A) {
        AbstractC3284h.m5896c(abstractC1278A, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
        this.f2864c = ((C0686Q0) abstractC1278A).f2864c;
    }

    @Override // p079R.AbstractC1278A
    /* JADX INFO: renamed from: b */
    public final AbstractC1278A mo1287b() {
        return new C0686Q0(this.f2864c);
    }
}
