package p223y0;

import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: y0.B */
/* JADX INFO: loaded from: classes.dex */
public final class C3383B {

    /* JADX INFO: renamed from: a */
    public final String f11446a;

    public C3383B(String str) {
        this.f11446a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3383B) {
            return AbstractC3284h.m5894a(this.f11446a, ((C3383B) obj).f11446a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f11446a.hashCode();
    }

    public final String toString() {
        return "UrlAnnotation(url=" + this.f11446a + ')';
    }
}
