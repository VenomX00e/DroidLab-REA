package p172n;

import java.util.Iterator;

/* JADX INFO: renamed from: n.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2553d extends AbstractC2554e implements Iterator {

    /* JADX INFO: renamed from: i */
    public C2552c f8792i;

    /* JADX INFO: renamed from: j */
    public boolean f8793j = true;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C2555f f8794k;

    public C2553d(C2555f c2555f) {
        this.f8794k = c2555f;
    }

    @Override // p172n.AbstractC2554e
    /* JADX INFO: renamed from: a */
    public final void mo4960a(C2552c c2552c) {
        C2552c c2552c2 = this.f8792i;
        if (c2552c == c2552c2) {
            C2552c c2552c3 = c2552c2.f8791l;
            this.f8792i = c2552c3;
            this.f8793j = c2552c3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f8793j) {
            return this.f8794k.f8795i != null;
        }
        C2552c c2552c = this.f8792i;
        return (c2552c == null || c2552c.f8790k == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f8793j) {
            this.f8793j = false;
            this.f8792i = this.f8794k.f8795i;
        } else {
            C2552c c2552c = this.f8792i;
            this.f8792i = c2552c != null ? c2552c.f8790k : null;
        }
        return this.f8792i;
    }
}
