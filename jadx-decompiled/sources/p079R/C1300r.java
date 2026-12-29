package p079R;

import p054L.AbstractC1006c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: R.r */
/* JADX INFO: loaded from: classes.dex */
public final class C1300r extends AbstractC1278A {

    /* JADX INFO: renamed from: c */
    public AbstractC1006c f4715c;

    /* JADX INFO: renamed from: d */
    public int f4716d;

    /* JADX INFO: renamed from: e */
    public int f4717e;

    public C1300r(AbstractC1006c abstractC1006c) {
        this.f4715c = abstractC1006c;
    }

    @Override // p079R.AbstractC1278A
    /* JADX INFO: renamed from: a */
    public final void mo1286a(AbstractC1278A abstractC1278A) {
        synchronized (AbstractC1302t.f4719a) {
            AbstractC3284h.m5896c(abstractC1278A, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord.assign$lambda$0>");
            this.f4715c = ((C1300r) abstractC1278A).f4715c;
            this.f4716d = ((C1300r) abstractC1278A).f4716d;
            this.f4717e = ((C1300r) abstractC1278A).f4717e;
        }
    }

    @Override // p079R.AbstractC1278A
    /* JADX INFO: renamed from: b */
    public final AbstractC1278A mo1287b() {
        return new C1300r(this.f4715c);
    }
}
