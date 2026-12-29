package p057M;

import java.util.Iterator;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: M.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1047n implements Iterator, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public Object[] f3908i = C1046m.f3903e.f3907d;

    /* JADX INFO: renamed from: j */
    public int f3909j;

    /* JADX INFO: renamed from: k */
    public int f3910k;

    /* JADX INFO: renamed from: a */
    public final void m1931a(Object[] objArr, int i4, int i5) {
        this.f3908i = objArr;
        this.f3909j = i4;
        this.f3910k = i5;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3910k < this.f3909j;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
