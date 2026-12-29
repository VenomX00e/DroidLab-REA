package androidx.datastore.preferences.protobuf;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import p176o.C2594c;
import p176o.C2596e;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.c0 */
/* JADX INFO: loaded from: classes.dex */
public class C1696c0 extends AbstractSet {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f5964i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Map f5965j;

    public /* synthetic */ C1696c0(Map map, int i4) {
        this.f5964i = i4;
        this.f5965j = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        switch (this.f5964i) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                if (contains(entry)) {
                    return false;
                }
                ((C1690Z) this.f5965j).put((Comparable) entry.getKey(), entry.getValue());
                return true;
            default:
                return super.add(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.f5964i) {
            case 0:
                ((C1690Z) this.f5965j).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f5964i) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = ((C1690Z) this.f5965j).get(entry.getKey());
                Object value = entry.getValue();
                return obj2 == value || (obj2 != null && obj2.equals(value));
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        switch (this.f5964i) {
            case 0:
                return new C1694b0((C1690Z) this.f5965j);
            default:
                return new C2594c((C2596e) this.f5965j);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.f5964i) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                if (!contains(entry)) {
                    return false;
                }
                ((C1690Z) this.f5965j).remove(entry.getKey());
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f5964i) {
            case 0:
                return ((C1690Z) this.f5965j).size();
            default:
                return ((C2596e) this.f5965j).f8888k;
        }
    }
}
