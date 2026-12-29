package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1694b0 implements Iterator {

    /* JADX INFO: renamed from: i */
    public int f5958i = -1;

    /* JADX INFO: renamed from: j */
    public boolean f5959j;

    /* JADX INFO: renamed from: k */
    public Iterator f5960k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C1690Z f5961l;

    public C1694b0(C1690Z c1690z) {
        this.f5961l = c1690z;
    }

    /* JADX INFO: renamed from: a */
    public final Iterator m3418a() {
        if (this.f5960k == null) {
            this.f5960k = this.f5961l.f5950j.entrySet().iterator();
        }
        return this.f5960k;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i4 = this.f5958i + 1;
        C1690Z c1690z = this.f5961l;
        return i4 < c1690z.f5949i.size() || (!c1690z.f5950j.isEmpty() && m3418a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.f5959j = true;
        int i4 = this.f5958i + 1;
        this.f5958i = i4;
        C1690Z c1690z = this.f5961l;
        return i4 < c1690z.f5949i.size() ? (Map.Entry) c1690z.f5949i.get(this.f5958i) : (Map.Entry) m3418a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f5959j) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f5959j = false;
        int i4 = C1690Z.f5948n;
        C1690Z c1690z = this.f5961l;
        c1690z.m3409b();
        if (this.f5958i >= c1690z.f5949i.size()) {
            m3418a().remove();
            return;
        }
        int i5 = this.f5958i;
        this.f5958i = i5 - 1;
        c1690z.m3414h(i5);
    }
}
