package p172n;

import java.util.Iterator;

/* JADX INFO: renamed from: n.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2551b extends AbstractC2554e implements Iterator {

    /* JADX INFO: renamed from: i */
    public C2552c f8785i;

    /* JADX INFO: renamed from: j */
    public C2552c f8786j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f8787k;

    public C2551b(C2552c c2552c, C2552c c2552c2, int i4) {
        this.f8787k = i4;
        this.f8785i = c2552c2;
        this.f8786j = c2552c;
    }

    @Override // p172n.AbstractC2554e
    /* JADX INFO: renamed from: a */
    public final void mo4960a(C2552c c2552c) {
        C2552c c2552c2;
        C2552c c2552cM4961b = null;
        if (this.f8785i == c2552c && c2552c == this.f8786j) {
            this.f8786j = null;
            this.f8785i = null;
        }
        C2552c c2552c3 = this.f8785i;
        if (c2552c3 == c2552c) {
            switch (this.f8787k) {
                case 0:
                    c2552c2 = c2552c3.f8791l;
                    break;
                default:
                    c2552c2 = c2552c3.f8790k;
                    break;
            }
            this.f8785i = c2552c2;
        }
        C2552c c2552c4 = this.f8786j;
        if (c2552c4 == c2552c) {
            C2552c c2552c5 = this.f8785i;
            if (c2552c4 != c2552c5 && c2552c5 != null) {
                c2552cM4961b = m4961b(c2552c4);
            }
            this.f8786j = c2552cM4961b;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C2552c m4961b(C2552c c2552c) {
        switch (this.f8787k) {
            case 0:
                return c2552c.f8790k;
            default:
                return c2552c.f8791l;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8786j != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C2552c c2552c = this.f8786j;
        C2552c c2552c2 = this.f8785i;
        this.f8786j = (c2552c == c2552c2 || c2552c2 == null) ? null : m4961b(c2552c);
        return c2552c;
    }
}
