package p164l1;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import p152i3.C2239f;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2351n;
import p156j3.AbstractC2360w;
import p158k0.C2396o;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: l1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2519b {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f8731a;

    /* JADX INFO: renamed from: b */
    public final C2396o f8732b;

    public C2519b(LinkedHashMap linkedHashMap, boolean z4) {
        this.f8731a = linkedHashMap;
        this.f8732b = new C2396o(z4);
    }

    /* JADX INFO: renamed from: a */
    public final Map m4926a() {
        C2239f c2239f;
        Set<Map.Entry> setEntrySet = this.f8731a.entrySet();
        int iM4612k = AbstractC2360w.m4612k(AbstractC2351n.m4598J(setEntrySet));
        if (iM4612k < 16) {
            iM4612k = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM4612k);
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                AbstractC3284h.m5897d(bArrCopyOf, "copyOf(this, size)");
                c2239f = new C2239f(key, bArrCopyOf);
            } else {
                c2239f = new C2239f(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(c2239f.f7683i, c2239f.f7684j);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        AbstractC3284h.m5897d(mapUnmodifiableMap, "unmodifiableMap(map)");
        return mapUnmodifiableMap;
    }

    /* JADX INFO: renamed from: b */
    public final void m4927b() {
        if (((AtomicBoolean) this.f8732b.f8324j).get()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    /* JADX INFO: renamed from: c */
    public final Object m4928c(C2521d c2521d) {
        AbstractC3284h.m5898e(c2521d, "key");
        Object obj = this.f8731a.get(c2521d);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        AbstractC3284h.m5897d(bArrCopyOf, "copyOf(this, size)");
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: d */
    public final void m4929d(C2521d c2521d, Object obj) {
        m4927b();
        LinkedHashMap linkedHashMap = this.f8731a;
        if (obj == null) {
            m4927b();
            linkedHashMap.remove(c2521d);
            return;
        }
        if (obj instanceof Set) {
            Set setUnmodifiableSet = Collections.unmodifiableSet(AbstractC2349l.m4562h0((Set) obj));
            AbstractC3284h.m5897d(setUnmodifiableSet, "unmodifiableSet(set.toSet())");
            linkedHashMap.put(c2521d, setUnmodifiableSet);
        } else {
            if (!(obj instanceof byte[])) {
                linkedHashMap.put(c2521d, obj);
                return;
            }
            byte[] bArr = (byte[]) obj;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            AbstractC3284h.m5897d(bArrCopyOf, "copyOf(this, size)");
            linkedHashMap.put(c2521d, bArrCopyOf);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    public final boolean equals(Object obj) {
        boolean zM5894a;
        if (obj instanceof C2519b) {
            C2519b c2519b = (C2519b) obj;
            LinkedHashMap linkedHashMap = c2519b.f8731a;
            LinkedHashMap linkedHashMap2 = this.f8731a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    LinkedHashMap linkedHashMap3 = c2519b.f8731a;
                    if (!linkedHashMap3.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap3.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    zM5894a = AbstractC3284h.m5894a(value, obj2);
                                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                                    zM5894a = true;
                                } else {
                                    zM5894a = false;
                                }
                            } else {
                                zM5894a = false;
                            }
                            if (!zM5894a) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Iterator it = this.f8731a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        return AbstractC2349l.m4551W(this.f8731a.entrySet(), ",\n", "{\n", "\n}", C2518a.f8730j, 24);
    }

    public /* synthetic */ C2519b(boolean z4) {
        this(new LinkedHashMap(), z4);
    }
}
