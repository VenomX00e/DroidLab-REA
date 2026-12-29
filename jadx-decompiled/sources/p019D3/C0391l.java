package p019D3;

import java.util.Iterator;
import p216w3.AbstractC3285i;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: D3.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0391l implements Iterator, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public final Iterator f1913i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0383d f1914j;

    public C0391l(C0383d c0383d) {
        this.f1914j = c0383d;
        this.f1913i = ((InterfaceC0385f) c0383d.f1902b).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1913i.hasNext();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [v3.c, w3.i] */
    @Override // java.util.Iterator
    public final Object next() {
        return ((AbstractC3285i) this.f1914j.f1903c).mo64h(this.f1913i.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
