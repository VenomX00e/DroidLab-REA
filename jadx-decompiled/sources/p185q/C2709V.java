package p185q;

import java.util.LinkedHashMap;
import java.util.Map;
import p106Y2.AbstractC1489d;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2360w;
import p156j3.C2358u;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: q.V */
/* JADX INFO: loaded from: classes.dex */
public final class C2709V {

    /* JADX INFO: renamed from: a */
    public final C2697I f9210a;

    /* JADX INFO: renamed from: b */
    public final C2707T f9211b;

    /* JADX INFO: renamed from: c */
    public final boolean f9212c;

    /* JADX INFO: renamed from: d */
    public final Map f9213d;

    public C2709V(C2697I c2697i, C2707T c2707t, AbstractC2350m abstractC2350m, AbstractC2360w abstractC2360w, boolean z4, Map map) {
        this.f9210a = c2697i;
        this.f9211b = c2707t;
        this.f9212c = z4;
        this.f9213d = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2709V)) {
            return false;
        }
        C2709V c2709v = (C2709V) obj;
        return AbstractC3284h.m5894a(this.f9210a, c2709v.f9210a) && AbstractC3284h.m5894a(this.f9211b, c2709v.f9211b) && AbstractC3284h.m5894a(null, null) && AbstractC3284h.m5894a(null, null) && this.f9212c == c2709v.f9212c && AbstractC3284h.m5894a(this.f9213d, c2709v.f9213d);
    }

    public final int hashCode() {
        C2697I c2697i = this.f9210a;
        int iHashCode = (c2697i == null ? 0 : c2697i.hashCode()) * 31;
        C2707T c2707t = this.f9211b;
        return this.f9213d.hashCode() + AbstractC1489d.m2662l((((((iHashCode + (c2707t == null ? 0 : c2707t.hashCode())) * 31) + 0) * 31) + 0) * 31, 31, this.f9212c);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.f9210a + ", slide=" + this.f9211b + ", changeSize=" + ((Object) null) + ", scale=" + ((Object) null) + ", hold=" + this.f9212c + ", effectsMap=" + this.f9213d + ')';
    }

    public /* synthetic */ C2709V(C2697I c2697i, C2707T c2707t, AbstractC2350m abstractC2350m, AbstractC2360w abstractC2360w, LinkedHashMap linkedHashMap, int i4) {
        this((i4 & 1) != 0 ? null : c2697i, (i4 & 2) != 0 ? null : c2707t, (i4 & 4) != 0 ? null : abstractC2350m, (i4 & 8) != 0 ? null : abstractC2360w, (i4 & 16) == 0, (i4 & 32) != 0 ? C2358u.f8137i : linkedHashMap);
    }
}
