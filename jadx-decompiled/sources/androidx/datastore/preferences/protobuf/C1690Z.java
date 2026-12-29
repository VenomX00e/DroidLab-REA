package androidx.datastore.preferences.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.Z */
/* JADX INFO: loaded from: classes.dex */
public final class C1690Z extends AbstractMap {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ int f5948n = 0;

    /* JADX INFO: renamed from: i */
    public List f5949i;

    /* JADX INFO: renamed from: j */
    public Map f5950j;

    /* JADX INFO: renamed from: k */
    public boolean f5951k;

    /* JADX INFO: renamed from: l */
    public volatile C1696c0 f5952l;

    /* JADX INFO: renamed from: m */
    public Map f5953m;

    /* JADX INFO: renamed from: f */
    public static C1690Z m3407f() {
        C1690Z c1690z = new C1690Z();
        c1690z.f5949i = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        c1690z.f5950j = map;
        c1690z.f5953m = map;
        return c1690z;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final int m3408a(Comparable comparable) {
        int i4;
        int i5;
        int i6;
        int iCompareTo;
        int size = this.f5949i.size();
        int i7 = size - 1;
        if (i7 < 0) {
            i4 = 0;
            while (i4 <= i7) {
                i6 = (i4 + i7) / 2;
                iCompareTo = comparable.compareTo(((C1692a0) this.f5949i.get(i6)).f5954i);
                if (iCompareTo < 0) {
                    i7 = i6 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i6;
                    }
                    i4 = i6 + 1;
                }
            }
            i5 = i4 + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((C1692a0) this.f5949i.get(i7)).f5954i);
            if (iCompareTo2 > 0) {
                i5 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i7;
                }
                i4 = 0;
                while (i4 <= i7) {
                    i6 = (i4 + i7) / 2;
                    iCompareTo = comparable.compareTo(((C1692a0) this.f5949i.get(i6)).f5954i);
                    if (iCompareTo < 0) {
                        i7 = i6 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i6;
                        }
                        i4 = i6 + 1;
                    }
                }
                i5 = i4 + 1;
            }
        }
        return -i5;
    }

    /* JADX INFO: renamed from: b */
    public final void m3409b() {
        if (this.f5951k) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public final Map.Entry m3410c(int i4) {
        return (Map.Entry) this.f5949i.get(i4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m3409b();
        if (!this.f5949i.isEmpty()) {
            this.f5949i.clear();
        }
        if (this.f5950j.isEmpty()) {
            return;
        }
        this.f5950j.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m3408a(comparable) >= 0 || this.f5950j.containsKey(comparable);
    }

    /* JADX INFO: renamed from: d */
    public final Set m3411d() {
        return this.f5950j.isEmpty() ? Collections.EMPTY_SET : this.f5950j.entrySet();
    }

    /* JADX INFO: renamed from: e */
    public final SortedMap m3412e() {
        m3409b();
        if (this.f5950j.isEmpty() && !(this.f5950j instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f5950j = treeMap;
            this.f5953m = treeMap.descendingMap();
        }
        return (SortedMap) this.f5950j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f5952l == null) {
            this.f5952l = new C1696c0(this, 0);
        }
        return this.f5952l;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1690Z)) {
            return super.equals(obj);
        }
        C1690Z c1690z = (C1690Z) obj;
        int size = size();
        if (size == c1690z.size()) {
            int size2 = this.f5949i.size();
            if (size2 != c1690z.f5949i.size()) {
                return ((AbstractSet) entrySet()).equals(c1690z.entrySet());
            }
            for (int i4 = 0; i4 < size2; i4++) {
                if (m3410c(i4).equals(c1690z.m3410c(i4))) {
                }
            }
            if (size2 != size) {
                return this.f5950j.equals(c1690z.f5950j);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m3409b();
        int iM3408a = m3408a(comparable);
        if (iM3408a >= 0) {
            return ((C1692a0) this.f5949i.get(iM3408a)).setValue(obj);
        }
        m3409b();
        if (this.f5949i.isEmpty() && !(this.f5949i instanceof ArrayList)) {
            this.f5949i = new ArrayList(16);
        }
        int i4 = -(iM3408a + 1);
        if (i4 >= 16) {
            return m3412e().put(comparable, obj);
        }
        if (this.f5949i.size() == 16) {
            C1692a0 c1692a0 = (C1692a0) this.f5949i.remove(15);
            m3412e().put(c1692a0.f5954i, c1692a0.f5955j);
        }
        this.f5949i.add(i4, new C1692a0(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM3408a = m3408a(comparable);
        return iM3408a >= 0 ? ((C1692a0) this.f5949i.get(iM3408a)).f5955j : this.f5950j.get(comparable);
    }

    /* JADX INFO: renamed from: h */
    public final Object m3414h(int i4) {
        m3409b();
        Object obj = ((C1692a0) this.f5949i.remove(i4)).f5955j;
        if (!this.f5950j.isEmpty()) {
            Iterator it = m3412e().entrySet().iterator();
            List list = this.f5949i;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new C1692a0(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f5949i.size();
        int iHashCode = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iHashCode += ((C1692a0) this.f5949i.get(i4)).hashCode();
        }
        return this.f5950j.size() > 0 ? this.f5950j.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m3409b();
        Comparable comparable = (Comparable) obj;
        int iM3408a = m3408a(comparable);
        if (iM3408a >= 0) {
            return m3414h(iM3408a);
        }
        if (this.f5950j.isEmpty()) {
            return null;
        }
        return this.f5950j.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f5950j.size() + this.f5949i.size();
    }
}
