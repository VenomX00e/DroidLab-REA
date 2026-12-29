package p213w0;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p106Y2.AbstractC1489d;
import p152i3.InterfaceC2236c;
import p191r0.AbstractC2905H;
import p216w3.AbstractC3284h;
import p221x3.InterfaceC3340a;

/* JADX INFO: renamed from: w0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C3248i implements Iterable, InterfaceC3340a {

    /* JADX INFO: renamed from: i */
    public final LinkedHashMap f11031i = new LinkedHashMap();

    /* JADX INFO: renamed from: j */
    public boolean f11032j;

    /* JADX INFO: renamed from: k */
    public boolean f11033k;

    /* JADX INFO: renamed from: b */
    public final boolean m5834b(C3259t c3259t) {
        return this.f11031i.containsKey(c3259t);
    }

    /* JADX INFO: renamed from: c */
    public final Object m5835c(C3259t c3259t) {
        Object obj = this.f11031i.get(c3259t);
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Key not present: " + c3259t + " - consider getOrElse or getOrNull");
    }

    /* JADX INFO: renamed from: d */
    public final void m5836d(C3259t c3259t, Object obj) {
        boolean z4 = obj instanceof C3240a;
        LinkedHashMap linkedHashMap = this.f11031i;
        if (!z4 || !linkedHashMap.containsKey(c3259t)) {
            linkedHashMap.put(c3259t, obj);
            return;
        }
        Object obj2 = linkedHashMap.get(c3259t);
        AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
        C3240a c3240a = (C3240a) obj2;
        C3240a c3240a2 = (C3240a) obj;
        String str = c3240a2.f10994a;
        if (str == null) {
            str = c3240a.f10994a;
        }
        InterfaceC2236c interfaceC2236c = c3240a2.f10995b;
        if (interfaceC2236c == null) {
            interfaceC2236c = c3240a.f10995b;
        }
        linkedHashMap.put(c3259t, new C3240a(str, interfaceC2236c));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3248i)) {
            return false;
        }
        C3248i c3248i = (C3248i) obj;
        return AbstractC3284h.m5894a(this.f11031i, c3248i.f11031i) && this.f11032j == c3248i.f11032j && this.f11033k == c3248i.f11033k;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f11033k) + AbstractC1489d.m2662l(this.f11031i.hashCode() * 31, 31, this.f11032j);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f11031i.entrySet().iterator();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.f11032j) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.f11033k) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry entry : this.f11031i.entrySet()) {
            C3259t c3259t = (C3259t) entry.getKey();
            Object value = entry.getValue();
            sb.append(str);
            sb.append(c3259t.f11092a);
            sb.append(" : ");
            sb.append(value);
            str = ", ";
        }
        return AbstractC2905H.m5577s(this) + "{ " + ((Object) sb) + " }";
    }
}
