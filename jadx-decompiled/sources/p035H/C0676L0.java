package p035H;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: H.L0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0676L0 implements Iterable, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public final C0674K0 f2822i;

    /* JADX INFO: renamed from: j */
    public final int f2823j;

    /* JADX INFO: renamed from: k */
    public final int f2824k;

    public C0676L0(C0674K0 c0674k0, int i4, int i5) {
        this.f2822i = c0674k0;
        this.f2823j = i4;
        this.f2824k = i5;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i4;
        ArrayList arrayList;
        int iM1375M;
        C0674K0 c0674k0 = this.f2822i;
        if (c0674k0.f2818o != this.f2824k) {
            throw new ConcurrentModificationException();
        }
        HashMap map = c0674k0.f2820q;
        C0710c c0710c = null;
        int i5 = this.f2823j;
        if (map != null) {
            if (c0674k0.f2817n) {
                C0713d.m1401u("use active SlotWriter to crate an anchor for location instead");
                throw null;
            }
            if (i5 >= 0 && i5 < (i4 = c0674k0.f2813j) && (iM1375M = C0713d.m1375M((arrayList = c0674k0.f2819p), i5, i4)) >= 0) {
                c0710c = (C0710c) arrayList.get(iM1375M);
            }
            if (c0710c != null) {
            }
        }
        return new C0681O(c0674k0, i5 + 1, c0674k0.f2812i[(i5 * 5) + 3] + i5);
    }
}
