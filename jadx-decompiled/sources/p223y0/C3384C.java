package p223y0;

import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: y0.C */
/* JADX INFO: loaded from: classes.dex */
public final class C3384C {

    /* JADX INFO: renamed from: a */
    public final String f11447a;

    public C3384C(String str) {
        this.f11447a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3384C) {
            return AbstractC3284h.m5894a(this.f11447a, ((C3384C) obj).f11447a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f11447a.hashCode();
    }

    public final String toString() {
        return "VerbatimTtsAnnotation(verbatim=" + this.f11447a + ')';
    }
}
