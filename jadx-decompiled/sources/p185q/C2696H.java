package p185q;

import java.util.LinkedHashMap;
import java.util.Map;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2360w;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: q.H */
/* JADX INFO: loaded from: classes.dex */
public final class C2696H {

    /* JADX INFO: renamed from: b */
    public static final C2696H f9182b;

    /* JADX INFO: renamed from: c */
    public static final C2696H f9183c;

    /* JADX INFO: renamed from: a */
    public final C2709V f9184a;

    static {
        LinkedHashMap linkedHashMap = null;
        C2697I c2697i = null;
        C2707T c2707t = null;
        AbstractC2350m abstractC2350m = null;
        AbstractC2360w abstractC2360w = null;
        f9182b = new C2696H(new C2709V(c2697i, c2707t, abstractC2350m, abstractC2360w, linkedHashMap, 63));
        f9183c = new C2696H(new C2709V(c2697i, c2707t, abstractC2350m, abstractC2360w, linkedHashMap, 47));
    }

    public C2696H(C2709V c2709v) {
        this.f9184a = c2709v;
    }

    /* JADX INFO: renamed from: a */
    public final C2696H m5217a(C2696H c2696h) {
        C2709V c2709v = c2696h.f9184a;
        C2697I c2697i = c2709v.f9210a;
        C2709V c2709v2 = this.f9184a;
        if (c2697i == null) {
            c2697i = c2709v2.f9210a;
        }
        C2707T c2707t = c2709v.f9211b;
        if (c2707t == null) {
            c2707t = c2709v2.f9211b;
        }
        boolean z4 = c2709v.f9212c || c2709v2.f9212c;
        Map map = c2709v2.f9213d;
        Map map2 = c2709v.f9213d;
        AbstractC3284h.m5898e(map, "<this>");
        AbstractC3284h.m5898e(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return new C2696H(new C2709V(c2697i, c2707t, (AbstractC2350m) null, (AbstractC2360w) null, z4, linkedHashMap));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C2696H) && AbstractC3284h.m5894a(((C2696H) obj).f9184a, this.f9184a);
    }

    public final int hashCode() {
        return this.f9184a.hashCode();
    }

    public final String toString() {
        if (equals(f9182b)) {
            return "ExitTransition.None";
        }
        if (equals(f9183c)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        StringBuilder sb = new StringBuilder("ExitTransition: \nFade - ");
        C2709V c2709v = this.f9184a;
        C2697I c2697i = c2709v.f9210a;
        sb.append(c2697i != null ? c2697i.toString() : null);
        sb.append(",\nSlide - ");
        C2707T c2707t = c2709v.f9211b;
        sb.append(c2707t != null ? c2707t.toString() : null);
        sb.append(",\nShrink - ");
        sb.append((String) null);
        sb.append(",\nScale - ");
        sb.append((String) null);
        sb.append(",\nKeepUntilTransitionsFinished - ");
        sb.append(c2709v.f9212c);
        return sb.toString();
    }
}
