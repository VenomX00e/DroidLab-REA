package p057M;

import java.util.Iterator;
import java.util.Map;
import p071P.C1194d;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: M.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1040g implements Iterator, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public final C1038e f3898i;

    public C1040g(C1194d c1194d) {
        AbstractC1047n[] abstractC1047nArr = new AbstractC1047n[8];
        for (int i4 = 0; i4 < 8; i4++) {
            abstractC1047nArr[i4] = new C1049p(this);
        }
        this.f3898i = new C1038e(c1194d, abstractC1047nArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3898i.f3891k;
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (Map.Entry) this.f3898i.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f3898i.remove();
    }
}
