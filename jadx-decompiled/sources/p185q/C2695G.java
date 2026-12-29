package p185q;

import java.util.LinkedHashMap;
import java.util.Map;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2360w;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: q.G */
/* JADX INFO: loaded from: classes.dex */
public final class C2695G {

    /* JADX INFO: renamed from: b */
    public static final C2695G f9180b = new C2695G(new C2709V((C2697I) null, (C2707T) null, (AbstractC2350m) null, (AbstractC2360w) null, (LinkedHashMap) null, 63));

    /* JADX INFO: renamed from: a */
    public final C2709V f9181a;

    public C2695G(C2709V c2709v) {
        this.f9181a = c2709v;
    }

    /* JADX INFO: renamed from: a */
    public final C2695G m5216a(C2695G c2695g) {
        C2709V c2709v = c2695g.f9181a;
        C2697I c2697i = c2709v.f9210a;
        C2709V c2709v2 = this.f9181a;
        if (c2697i == null) {
            c2697i = c2709v2.f9210a;
        }
        C2707T c2707t = c2709v.f9211b;
        if (c2707t == null) {
            c2707t = c2709v2.f9211b;
        }
        Map map = c2709v2.f9213d;
        Map map2 = c2709v.f9213d;
        AbstractC3284h.m5898e(map, "<this>");
        AbstractC3284h.m5898e(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return new C2695G(new C2709V(c2697i, c2707t, (AbstractC2350m) null, (AbstractC2360w) null, linkedHashMap, 16));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C2695G) && AbstractC3284h.m5894a(((C2695G) obj).f9181a, this.f9181a);
    }

    public final int hashCode() {
        return this.f9181a.hashCode();
    }

    public final String toString() {
        if (equals(f9180b)) {
            return "EnterTransition.None";
        }
        StringBuilder sb = new StringBuilder("EnterTransition: \nFade - ");
        C2709V c2709v = this.f9181a;
        C2697I c2697i = c2709v.f9210a;
        sb.append(c2697i != null ? c2697i.toString() : null);
        sb.append(",\nSlide - ");
        C2707T c2707t = c2709v.f9211b;
        sb.append(c2707t != null ? c2707t.toString() : null);
        sb.append(",\nShrink - ");
        sb.append((String) null);
        sb.append(",\nScale - ");
        sb.append((String) null);
        return sb.toString();
    }
}
