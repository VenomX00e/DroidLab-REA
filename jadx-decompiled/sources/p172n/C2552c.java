package p172n;

import java.util.Map;

/* JADX INFO: renamed from: n.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2552c implements Map.Entry {

    /* JADX INFO: renamed from: i */
    public final Object f8788i;

    /* JADX INFO: renamed from: j */
    public final Object f8789j;

    /* JADX INFO: renamed from: k */
    public C2552c f8790k;

    /* JADX INFO: renamed from: l */
    public C2552c f8791l;

    public C2552c(Object obj, Object obj2) {
        this.f8788i = obj;
        this.f8789j = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2552c)) {
            return false;
        }
        C2552c c2552c = (C2552c) obj;
        return this.f8788i.equals(c2552c.f8788i) && this.f8789j.equals(c2552c.f8789j);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f8788i;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f8789j;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f8788i.hashCode() ^ this.f8789j.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f8788i + "=" + this.f8789j;
    }
}
