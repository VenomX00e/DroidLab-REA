package p079R;

import p035H.C0716e;

/* JADX INFO: renamed from: R.z */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1308z implements InterfaceC1307y {

    /* JADX INFO: renamed from: i */
    public final C0716e f4749i = new C0716e(0);

    /* JADX INFO: renamed from: e */
    public final boolean m2351e(int i4) {
        return (i4 & this.f4749i.get()) != 0;
    }

    /* JADX INFO: renamed from: f */
    public final void m2352f(int i4) {
        C0716e c0716e;
        int i5;
        do {
            c0716e = this.f4749i;
            i5 = c0716e.get();
            if ((i5 & i4) != 0) {
                return;
            }
        } while (!c0716e.compareAndSet(i5, i5 | i4));
    }
}
