package p041I1;

import p027F1.C0459b;
import p113a1.C1603V;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: I1.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0844l {

    /* JADX INFO: renamed from: a */
    public final C0459b f3285a;

    /* JADX INFO: renamed from: b */
    public final C1603V f3286b;

    public C0844l(C0459b c0459b, C1603V c1603v) {
        AbstractC3284h.m5898e(c1603v, "_windowInsetsCompat");
        this.f3285a = c0459b;
        this.f3286b = c1603v;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C0844l.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type androidx.window.layout.WindowMetrics");
        C0844l c0844l = (C0844l) obj;
        return AbstractC3284h.m5894a(this.f3285a, c0844l.f3285a) && AbstractC3284h.m5894a(this.f3286b, c0844l.f3286b);
    }

    public final int hashCode() {
        return this.f3286b.hashCode() + (this.f3285a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics( bounds=" + this.f3285a + ", windowInsetsCompat=" + this.f3286b + ')';
    }
}
