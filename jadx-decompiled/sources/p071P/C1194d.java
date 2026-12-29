package p071P;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import p035H.AbstractC0746s0;
import p035H.InterfaceC0715d1;
import p057M.C1036c;
import p057M.C1039f;
import p057M.C1042i;
import p057M.C1046m;
import p066O.C1119a;
import p066O.C1120b;
import p216w3.AbstractC3284h;
import p221x3.InterfaceC3343d;

/* JADX INFO: renamed from: P.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1194d extends AbstractMap implements Map, InterfaceC3343d {

    /* JADX INFO: renamed from: i */
    public C1120b f4443i = new C1120b();

    /* JADX INFO: renamed from: j */
    public C1046m f4444j;

    /* JADX INFO: renamed from: k */
    public Object f4445k;

    /* JADX INFO: renamed from: l */
    public int f4446l;

    /* JADX INFO: renamed from: m */
    public int f4447m;

    /* JADX INFO: renamed from: n */
    public C1195e f4448n;

    public C1194d(C1195e c1195e) {
        this.f4444j = c1195e.f3887i;
        this.f4447m = c1195e.f3888j;
        this.f4448n = c1195e;
    }

    /* JADX INFO: renamed from: a */
    public final C1195e m2135a() {
        C1046m c1046m = this.f4444j;
        C1195e c1195e = this.f4448n;
        if (c1046m != c1195e.f3887i) {
            this.f4443i = new C1120b();
            c1195e = new C1195e(this.f4444j, this.f4447m);
        }
        this.f4448n = c1195e;
        return c1195e;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m2136b(Object obj) {
        return this.f4444j.m1911d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    /* JADX INFO: renamed from: c */
    public final Object m2137c(Object obj) {
        return this.f4444j.m1914g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f4444j = C1046m.f3903e;
        m2139e(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC0746s0) {
            return m2136b((AbstractC0746s0) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof InterfaceC0715d1) {
            return super.containsValue((InterfaceC0715d1) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final Object m2138d(Object obj) {
        this.f4445k = null;
        C1046m c1046mM1920n = this.f4444j.m1920n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (c1046mM1920n == null) {
            c1046mM1920n = C1046m.f3903e;
        }
        this.f4444j = c1046mM1920n;
        return this.f4445k;
    }

    /* JADX INFO: renamed from: e */
    public final void m2139e(int i4) {
        this.f4447m = i4;
        this.f4446l++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new C1039f(0, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof AbstractC0746s0) {
            return (InterfaceC0715d1) m2137c((AbstractC0746s0) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC0746s0) ? obj2 : (InterfaceC0715d1) super.getOrDefault((AbstractC0746s0) obj, (InterfaceC0715d1) obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new C1039f(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f4445k = null;
        this.f4444j = this.f4444j.m1918l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f4445k;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        C1036c c1036cM2135a = null;
        C1036c c1036c = map instanceof C1036c ? (C1036c) map : null;
        if (c1036c == null) {
            C1194d c1194d = map instanceof C1194d ? (C1194d) map : null;
            if (c1194d != null) {
                c1036cM2135a = c1194d.m2135a();
            }
        } else {
            c1036cM2135a = c1036c;
        }
        if (c1036cM2135a == null) {
            super.putAll(map);
            return;
        }
        C1119a c1119a = new C1119a();
        c1119a.f4134a = 0;
        int i4 = this.f4447m;
        C1046m c1046m = this.f4444j;
        C1046m c1046m2 = c1036cM2135a.f3887i;
        AbstractC3284h.m5896c(c1046m2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f4444j = c1046m.m1919m(c1046m2, 0, c1119a, this);
        int i5 = (c1036cM2135a.f3888j + i4) - c1119a.f4134a;
        if (i4 != i5) {
            m2139e(i5);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i4 = this.f4447m;
        C1046m c1046mM1921o = this.f4444j.m1921o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (c1046mM1921o == null) {
            c1046mM1921o = C1046m.f3903e;
        }
        this.f4444j = c1046mM1921o;
        return i4 != this.f4447m;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f4447m;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new C1042i(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof AbstractC0746s0) {
            return (InterfaceC0715d1) m2138d((AbstractC0746s0) obj);
        }
        return null;
    }
}
