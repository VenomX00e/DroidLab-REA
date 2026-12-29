package p176o;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p155j2.C2316a;
import p158k0.C2396o;
import p180p.AbstractC2673a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: o.o */
/* JADX INFO: loaded from: classes.dex */
public class C2606o {

    /* JADX INFO: renamed from: a */
    public final int f8922a;

    /* JADX INFO: renamed from: b */
    public final C2396o f8923b;

    /* JADX INFO: renamed from: c */
    public final C2316a f8924c;

    /* JADX INFO: renamed from: d */
    public int f8925d;

    /* JADX INFO: renamed from: e */
    public int f8926e;

    /* JADX INFO: renamed from: f */
    public int f8927f;

    public C2606o(int i4) {
        this.f8922a = i4;
        if (i4 <= 0) {
            AbstractC2673a.m5134c("maxSize <= 0");
            throw null;
        }
        this.f8923b = new C2396o(9);
        this.f8924c = new C2316a(7);
    }

    /* JADX INFO: renamed from: a */
    public final Object m5027a(Object obj) {
        AbstractC3284h.m5898e(obj, "key");
        synchronized (this.f8924c) {
            C2396o c2396o = this.f8923b;
            c2396o.getClass();
            Object obj2 = ((LinkedHashMap) c2396o.f8324j).get(obj);
            if (obj2 != null) {
                this.f8926e++;
                return obj2;
            }
            this.f8927f++;
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m5028b(Object obj, Object obj2) {
        Object objPut;
        AbstractC3284h.m5898e(obj, "key");
        synchronized (this.f8924c) {
            this.f8925d++;
            C2396o c2396o = this.f8923b;
            c2396o.getClass();
            objPut = ((LinkedHashMap) c2396o.f8324j).put(obj, obj2);
            if (objPut != null) {
                this.f8925d--;
            }
        }
        int i4 = this.f8922a;
        while (true) {
            synchronized (this.f8924c) {
                try {
                    if (this.f8925d < 0 || (((LinkedHashMap) this.f8923b.f8324j).isEmpty() && this.f8925d != 0)) {
                        break;
                    }
                    if (this.f8925d > i4 && !((LinkedHashMap) this.f8923b.f8324j).isEmpty()) {
                        Set setEntrySet = ((LinkedHashMap) this.f8923b.f8324j).entrySet();
                        AbstractC3284h.m5897d(setEntrySet, "map.entries");
                        Set set = setEntrySet;
                        Object next = null;
                        if (set instanceof List) {
                            List list = (List) set;
                            if (!list.isEmpty()) {
                                next = list.get(0);
                            }
                        } else {
                            Iterator it = set.iterator();
                            if (it.hasNext()) {
                                next = it.next();
                            }
                        }
                        Map.Entry entry = (Map.Entry) next;
                        if (entry == null) {
                            return objPut;
                        }
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        C2396o c2396o2 = this.f8923b;
                        c2396o2.getClass();
                        AbstractC3284h.m5898e(key, "key");
                        ((LinkedHashMap) c2396o2.f8324j).remove(key);
                        int i5 = this.f8925d;
                        AbstractC3284h.m5898e(value, "value");
                        this.f8925d = i5 - 1;
                    }
                    return objPut;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
    }

    public final String toString() {
        String str;
        synchronized (this.f8924c) {
            try {
                int i4 = this.f8926e;
                int i5 = this.f8927f + i4;
                str = "LruCache[maxSize=" + this.f8922a + ",hits=" + this.f8926e + ",misses=" + this.f8927f + ",hitRate=" + (i5 != 0 ? (i4 * 100) / i5 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
