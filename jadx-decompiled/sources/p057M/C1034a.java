package p057M;

import java.util.Map;
import p216w3.AbstractC3284h;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: M.a */
/* JADX INFO: loaded from: classes.dex */
public class C1034a implements Map.Entry, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public final Object f3882i;

    /* JADX INFO: renamed from: j */
    public final Object f3883j;

    public C1034a(Object obj, Object obj2) {
        this.f3882i = obj;
        this.f3883j = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
        return entry != null && AbstractC3284h.m5894a(entry.getKey(), this.f3882i) && AbstractC3284h.m5894a(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f3882i;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f3883j;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f3882i;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        Object value = getValue();
        return (value != null ? value.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3882i);
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
