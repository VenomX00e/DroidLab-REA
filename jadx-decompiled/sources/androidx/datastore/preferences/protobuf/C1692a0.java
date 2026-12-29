package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1692a0 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: i */
    public final Comparable f5954i;

    /* JADX INFO: renamed from: j */
    public Object f5955j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C1690Z f5956k;

    public C1692a0(C1690Z c1690z, Comparable comparable, Object obj) {
        this.f5956k = c1690z;
        this.f5954i = comparable;
        this.f5955j = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f5954i.compareTo(((C1692a0) obj).f5954i);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f5954i;
                if (comparable == null) {
                    zEquals = key == null;
                } else {
                    zEquals = comparable.equals(key);
                }
                if (zEquals) {
                    Object obj2 = this.f5955j;
                    Object value = entry.getValue();
                    if (obj2 == null) {
                        zEquals2 = value == null;
                    } else {
                        zEquals2 = obj2.equals(value);
                    }
                    if (zEquals2) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f5954i;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f5955j;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f5954i;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f5955j;
        return (obj != null ? obj.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f5956k.m3409b();
        Object obj2 = this.f5955j;
        this.f5955j = obj;
        return obj2;
    }

    public final String toString() {
        return this.f5954i + "=" + this.f5955j;
    }
}
