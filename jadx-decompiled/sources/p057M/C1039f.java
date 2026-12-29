package p057M;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p071P.C1194d;
import p221x3.InterfaceC3344e;

/* JADX INFO: renamed from: M.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1039f extends AbstractSet implements Set, InterfaceC3344e {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f3896i;

    /* JADX INFO: renamed from: j */
    public final C1194d f3897j;

    public /* synthetic */ C1039f(int i4, C1194d c1194d) {
        this.f3896i = i4;
        this.f3897j = c1194d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f3896i) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f3896i) {
            case 0:
                this.f3897j.clear();
                break;
            default:
                this.f3897j.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f3896i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if ((entry != null ? entry : null) == null) {
                    return false;
                }
                Object key = entry.getKey();
                C1194d c1194d = this.f3897j;
                Object obj2 = c1194d.get(key);
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                return entry.getValue() == null && c1194d.containsKey(entry.getKey());
            default:
                return this.f3897j.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f3896i) {
            case 0:
                return new C1040g(this.f3897j);
            default:
                AbstractC1047n[] abstractC1047nArr = new AbstractC1047n[8];
                for (int i4 = 0; i4 < 8; i4++) {
                    abstractC1047nArr[i4] = new C1048o(1);
                }
                return new C1041h(this.f3897j, abstractC1047nArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f3896i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if ((entry != null ? entry : null) == null) {
                    return false;
                }
                return this.f3897j.remove(entry.getKey(), entry.getValue());
            default:
                C1194d c1194d = this.f3897j;
                if (!c1194d.containsKey(obj)) {
                    return false;
                }
                c1194d.remove(obj);
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f3896i) {
            case 0:
                C1194d c1194d = this.f3897j;
                c1194d.getClass();
                return c1194d.f4447m;
            default:
                C1194d c1194d2 = this.f3897j;
                c1194d2.getClass();
                return c1194d2.f4447m;
        }
    }
}
