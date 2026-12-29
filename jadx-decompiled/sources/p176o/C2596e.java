package p176o;

import androidx.datastore.preferences.protobuf.C1696c0;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: o.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2596e extends C2590I implements Map {

    /* JADX INFO: renamed from: l */
    public C1696c0 f8903l;

    /* JADX INFO: renamed from: m */
    public C2593b f8904m;

    /* JADX INFO: renamed from: n */
    public C2595d f8905n;

    @Override // java.util.Map
    public final Set entrySet() {
        C1696c0 c1696c0 = this.f8903l;
        if (c1696c0 != null) {
            return c1696c0;
        }
        C1696c0 c1696c1 = new C1696c0(this, 1);
        this.f8903l = c1696c1;
        return c1696c1;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m5014i(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m5015j(Collection collection) {
        int i4 = this.f8888k;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i4 != this.f8888k;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C2593b c2593b = this.f8904m;
        if (c2593b != null) {
            return c2593b;
        }
        C2593b c2593b2 = new C2593b(this);
        this.f8904m = c2593b2;
        return c2593b2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.f8888k;
        int i4 = this.f8888k;
        int[] iArr = this.f8886i;
        if (iArr.length < size) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, size);
            AbstractC3284h.m5897d(iArrCopyOf, "copyOf(this, newSize)");
            this.f8886i = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f8887j, size * 2);
            AbstractC3284h.m5897d(objArrCopyOf, "copyOf(this, newSize)");
            this.f8887j = objArrCopyOf;
        }
        if (this.f8888k != i4) {
            throw new ConcurrentModificationException();
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        C2595d c2595d = this.f8905n;
        if (c2595d != null) {
            return c2595d;
        }
        C2595d c2595d2 = new C2595d(this);
        this.f8905n = c2595d2;
        return c2595d2;
    }
}
