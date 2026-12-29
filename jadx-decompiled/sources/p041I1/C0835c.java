package p041I1;

import p027F1.C0459b;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: I1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0835c {

    /* JADX INFO: renamed from: a */
    public final C0459b f3265a;

    /* JADX INFO: renamed from: b */
    public final C0834b f3266b;

    /* JADX INFO: renamed from: c */
    public final C0834b f3267c;

    public C0835c(C0459b c0459b, C0834b c0834b, C0834b c0834b2) {
        int i4 = c0459b.f2174b;
        this.f3265a = c0459b;
        this.f3266b = c0834b;
        this.f3267c = c0834b2;
        int i5 = c0459b.f2175c;
        int i6 = c0459b.f2173a;
        if (i5 - i6 == 0 && c0459b.f2176d - i4 == 0) {
            throw new IllegalArgumentException("Bounds must be non zero");
        }
        if (i6 != 0 && i4 != 0) {
            throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C0835c.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        C0835c c0835c = (C0835c) obj;
        return AbstractC3284h.m5894a(this.f3265a, c0835c.f3265a) && AbstractC3284h.m5894a(this.f3266b, c0835c.f3266b) && AbstractC3284h.m5894a(this.f3267c, c0835c.f3267c);
    }

    public final int hashCode() {
        return this.f3267c.hashCode() + ((this.f3266b.hashCode() + (this.f3265a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return C0835c.class.getSimpleName() + " { " + this.f3265a + ", type=" + this.f3266b + ", state=" + this.f3267c + " }";
    }
}
