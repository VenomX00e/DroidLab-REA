package p176o;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: o.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2594c implements Iterator, Map.Entry {

    /* JADX INFO: renamed from: i */
    public int f8898i;

    /* JADX INFO: renamed from: j */
    public int f8899j = -1;

    /* JADX INFO: renamed from: k */
    public boolean f8900k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C2596e f8901l;

    public C2594c(C2596e c2596e) {
        this.f8901l = c2596e;
        this.f8898i = c2596e.f8888k - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f8900k) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i4 = this.f8899j;
        C2596e c2596e = this.f8901l;
        return AbstractC3284h.m5894a(key, c2596e.m5006e(i4)) && AbstractC3284h.m5894a(entry.getValue(), c2596e.m5009h(this.f8899j));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f8900k) {
            return this.f8901l.m5006e(this.f8899j);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f8900k) {
            return this.f8901l.m5009h(this.f8899j);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8899j < this.f8898i;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f8900k) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i4 = this.f8899j;
        C2596e c2596e = this.f8901l;
        Object objM5006e = c2596e.m5006e(i4);
        Object objM5009h = c2596e.m5009h(this.f8899j);
        return (objM5006e == null ? 0 : objM5006e.hashCode()) ^ (objM5009h != null ? objM5009h.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f8899j++;
        this.f8900k = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f8900k) {
            throw new IllegalStateException();
        }
        this.f8901l.m5007f(this.f8899j);
        this.f8899j--;
        this.f8898i--;
        this.f8900k = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f8900k) {
            return this.f8901l.m5008g(this.f8899j, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
