package p156j3;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p013C2.C0128o;
import p057M.C1036c;
import p057M.C1043j;
import p057M.C1045l;
import p216w3.AbstractC3284h;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: j3.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2343f implements Map, InterfaceC3340a {
    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        Set setEntrySet = entrySet();
        if (setEntrySet.isEmpty()) {
            return false;
        }
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            if (AbstractC3284h.m5894a(((Map.Entry) it.next()).getValue(), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return new C1043j((C1036c) this, 0);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (((C1036c) this).f3888j != map.size()) {
            return false;
        }
        Set<Map.Entry> setEntrySet = map.entrySet();
        if ((setEntrySet instanceof Collection) && setEntrySet.isEmpty()) {
            return true;
        }
        for (Map.Entry entry : setEntrySet) {
            if (entry != null) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = get(key);
                if (AbstractC3284h.m5894a(value, obj2) && (obj2 != null || containsKey(key))) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((C1036c) this).f3888j == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        return new C1043j((C1036c) this, 1);
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return ((C1036c) this).f3888j;
    }

    public final String toString() {
        return AbstractC2349l.m4551W(entrySet(), ", ", "{", "}", new C0128o(11, this), 24);
    }

    @Override // java.util.Map
    public final Collection values() {
        return new C1045l((C1036c) this);
    }
}
