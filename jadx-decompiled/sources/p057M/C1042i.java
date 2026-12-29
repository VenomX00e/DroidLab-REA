package p057M;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import p071P.C1194d;
import p221x3.InterfaceC3341b;

/* JADX INFO: renamed from: M.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1042i extends AbstractCollection implements Collection, InterfaceC3341b {

    /* JADX INFO: renamed from: i */
    public final C1194d f3899i;

    public C1042i(C1194d c1194d) {
        this.f3899i = c1194d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f3899i.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f3899i.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        AbstractC1047n[] abstractC1047nArr = new AbstractC1047n[8];
        for (int i4 = 0; i4 < 8; i4++) {
            abstractC1047nArr[i4] = new C1048o(2);
        }
        return new C1041h(this.f3899i, abstractC1047nArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        C1194d c1194d = this.f3899i;
        c1194d.getClass();
        return c1194d.f4447m;
    }
}
